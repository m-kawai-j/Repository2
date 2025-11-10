package logic;

import java.util.EnumSet;
import java.util.Set;

import data.GameStatus;
import data.InvestmentEvent;

/**
 * 投資クラス。
 * WeightedActionBase (ジェネリクス無し) を継承し、GameActionを実装します。
 */
public class InvestmentAction extends WeightedActionBase implements GameAction{

	// 実行済みのイベントを追跡するための静的Set
    private static final Set<InvestmentEvent> COMPLETED_EVENTS = EnumSet.noneOf(InvestmentEvent.class);
	
	// 投資イベント専用の重みテーブル (イベント8の配列長を修正済み)
    private static final int[][] INVESTMENT_WEIGHTS = {
        //   1回目 2回目 3回目 4回目 5回目 6回目 7回目 8回目 9回目 10回目 11回目 12回目 13回目 14回目 15回目 16回目(固定)
        {100, 50, 10, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0}, // イベント 1
        {0, 50, 10, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0},   // イベント 2
        {0, 0, 30, 10, 20, 4, 5, 3, 1, 1, 0, 0, 0, 0, 0, 0},   // イベント 3
        {0, 0, 10, 30, 10, 2, 5, 5, 1, 5, 0, 0, 0, 0, 0, 0},   // イベント 4
        {0, 0, 0, 10, 30, 10, 20, 5, 1, 1, 1, 0, 2, 1, 0, 7},  // イベント 5
        {0, 0, 0, 0, 10, 30, 6, 10, 1, 1, 5, 0, 15, 1, 0, 7},  // イベント 6
        {0, 0, 0, 0, 5, 5, 2, 30, 10, 1, 7, 1, 0, 5, 1, 0, 7},  // イベント 7
        {0, 0, 0, 0, 10, 2, 5, 3, 10, 30, 1, 1, 2, 10, 5, 5},   // イベント 8 (16要素に修正)
        {0, 0, 0, 0, 0, 0, 20, 2, 10, 30, 15, 2, 2, 5, 1, 0},  // イベント 9
        {0, 0, 0, 0, 5, 10, 0, 10, 20, 30, 2, 6, 10, 1, 5, 7},  // イベント 10
        {0, 0, 0, 0, 5, 5, 5, 10, 10, 10, 30, 20, 10, 5, 0, 7},  // イベント 11
        {0, 0, 0, 0, 5, 2, 2, 2, 2, 2, 10, 10, 30, 30, 30, 6},  // イベント 12
        {0, 0, 0, 0, 5, 5, 5, 5, 0, 10, 5, 5, 5, 30, 30, 6},  // イベント 13
        {0, 0, 0, 0, 5, 5, 5, 5, 0, 10, 5, 5, 5, 30, 30, 6},  // イベント 14
        {0, 0, 0, 0, 1, 1, 3, 1, 1, 10, 20, 5, 10, 20, 30, 6}   // イベント 15
    };
	
	
	@Override
	protected int[][] getWeightsTable() {
		return INVESTMENT_WEIGHTS;
	}

    // ★修正2: 戻り値の型を基底クラスの EventLogic[] に合わせる
	@Override
	protected EventLogic[] getEvents() {
		return InvestmentEvent.values(); // InvestmentEvent[] は EventLogic[] として扱える
	}

	@Override
	protected int getActionCount(GameStatus status) {
		return status.getInvestmentStep();
	}

	@Override
	protected void advanceActionCount(GameStatus status) {
		status.advanceInvestmentActionCount();
	}
	
	// ----------------------------------------------------
    // 重み抽選アルゴリズムへの「二度実施しない」制約の注入
    // ----------------------------------------------------

    /**
     * 【重みの動的変更】
     * 基底クラスの要求するシグネチャ (EventLogic) に合わせる。
     */
    @Override
    protected int getWeight(EventLogic event, int actionCount) { // <- EventLogicに修正
        // キャストして固有のSetでチェック
        InvestmentEvent invEvent = (InvestmentEvent) event; 
        
        if (COMPLETED_EVENTS.contains(invEvent)) {
            return 0; 
        }
        
        // 実行済みでなければ、重みテーブルから動的な重みを取得
        int eventIndex = invEvent.ordinal();
        
        // 実行回数がテーブルの範囲外になった場合（例：16回目以降）は、
        // テーブルの最終列（固定値）を使用
        int colIndex = Math.min(actionCount, INVESTMENT_WEIGHTS[0].length - 1);
        
        return INVESTMENT_WEIGHTS[eventIndex][colIndex];
    }
    
    /**
     * 【実行ロジックの委譲】イベント固有の処理と完了追跡を行う
     * 基底クラスの要求するシグネチャ (EventLogic) に合わせる。
     */
    @Override 
    protected String executeEventLogic(GameStatus status, EventLogic event) { // <- EventLogicに修正
        // キャストして固有のメソッドを呼び出す
        InvestmentEvent invEvent = (InvestmentEvent) event;
        
        String result = invEvent.executeLogic(status);
        COMPLETED_EVENTS.add(invEvent); // 実行後、完了済みリストに追加
        return result;
    }
    
    // ----------------------------------------------------
    // GameController への情報提供ゲッター群
    // ----------------------------------------------------

    /** GameControllerが実行前に抽選を呼び出すためのメソッド */
    public void selectEvent(GameStatus status) {
        // 基底クラスの抽選メソッドを呼び出す
        super.selectNextEvent(status); 
    }

    /** 抽選されたイベントを取得する（long型資金チェック等に必要） */
    public InvestmentEvent getSelectedEvent() {
         // 基底クラスの EventLogic を InvestmentEvent にキャスト
         return (InvestmentEvent) super.getSelectedEvent();
    }
    
    public String getProposalMessage() {
        InvestmentEvent event = this.getSelectedEvent();
        return event != null ? event.getProposalMessage() : "実行可能な投資イベントは全て完了しました。";
    }
    
    public long getMoneyChange() {
        InvestmentEvent event = this.getSelectedEvent();
        return event != null ? event.getMoneyChange() : 0L; 
    }
    
    public String getInsufficientMoneyMessage() {
        InvestmentEvent event = this.getSelectedEvent();
        return event != null ? event.getInsufficientMoneyMessage() : "エラー: 投資イベントが抽選されていません。";
    }
    
    // GameActionのexecuteメソッドは基底クラスに委譲済みのため、実装不要
}