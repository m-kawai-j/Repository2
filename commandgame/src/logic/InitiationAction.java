package logic;

import data.GameStatus;
import data.InitiationEvent;

/**
 * イニシエーションクラス
 * 重み抽選アルゴリズムを継承
 */

public class InitiationAction extends WeightedActionBase {

    // 1. 動的な重みテーブルを定義 (行:イベントID(1-15), 列:実行回数(1-16))
    // 16回目以降は、この16列目(インデックス15)のデータが固定で使われます。
    private static final int[][] INITIATION_WEIGHTS = {
        //1回目 2回目 3回目 4回目 5回目 6回目 7回目 8回目 9回目 10回目 11回目 12回目 13回目 14回目 15回目 16回目(固定)
        {100, 50, 10,  2,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  0, 1}, // イベント 1
        {0,   50, 10,  2,  1,  1,  1,  1,  1,  1,  1,  1,  1,  1,  0, 1},   // イベント 2
        {0,    0, 30, 10, 20,  4,  5,  3,  1,  1,  0,  0,  0,  0,  0, 1},   // イベント 3
        {0,    0, 10, 30, 10,  2,  5,  5,  1,  5,  0,  0,  0,  0,  0, 1},   // イベント 4
        {0,    0, 10, 10, 30, 10, 20,  5,  1,  1,  1,  0,  2,  1,  0, 7},  // イベント 5
        {0,    0,  0,  0, 10, 30,  6, 10,  1,  1,  5,  0, 15,  1,  0, 7},  // イベント 6
        {0,    0,  0,  0,  5,  5, 30,  2, 10,  1,  7,  1,  0,  5,  1, 7},  // イベント 7
        {0,    0,  0,  0, 10,  2,  5, 30, 10, 30,  1,  1,  2, 10,  5, 7},  // イベント 8
        {0,    0,  0,  0,  0,  0, 20,  2, 10, 30, 15,  2,  2,  5,  1, 7},  // イベント 9
        {0,    0,  0,  0,  5, 10,  0, 10, 20, 30,  2,  6, 10,  1,  5, 7},  // イベント 10
        {0,    0,  0,  0,  5,  5,  5, 10, 10, 10, 30, 20, 10,  5,  0, 7},  // イベント 11
        {0,    0,  0,  0,  5,  2,  2,  2,  2,  2, 10, 10, 30, 30, 30, 6},  // イベント 12
        {0,    0,  0,  0,  5,  5,  5,  5,  0, 10,  5,  5,  5, 30, 30, 6},  // イベント 13
        {0,    0,  0,  0,  5,  5,  5,  5,  0, 10,  5,  5,  5, 30, 30, 6},  // イベント 14
        {0,    0,  0,  0,  1,  1,  3,  1,  1, 10, 20,  5, 10, 20, 30, 40},
        {0,    0,  0,  0,  1,  1,  3,  1,  1, 10, 20,  5, 10, 20, 30, 40}// イベント 15
    };
    

	@Override
	protected int[][] getWeightsTable() {
		return INITIATION_WEIGHTS;
	}

	@Override
	protected int getActionCount(GameStatus status) {
		return status.getInitiationStep();
	}

	@Override
	protected void advanceActionCount(GameStatus status) {
		status.advanceInitiationActionCount();
	}

	@Override
	protected int getWeight(EventLogic event, int actionCount) {
		InitiationEvent initEvent = (InitiationEvent) event;
        int index = initEvent.ordinal(); // Enumのインデックスを取得 (0から15)
        int length = INITIATION_WEIGHTS[0].length; 
        
        int columnIndex = (actionCount <= length) ? (actionCount - 1) : (length - 1);
		return INITIATION_WEIGHTS[index][columnIndex];
	}

	@Override
	protected String executeEventLogic(GameStatus status, EventLogic event) {
		InitiationEvent initEvent = (InitiationEvent) event;
        String result = initEvent.executeLogic(status);
        return result;
	}

	@Override
	protected EventLogic[] getEvents() {
		// ★★★ 修正箇所：InitiationEvent の全要素の配列を返す ★★★
				return InitiationEvent.values();
	}

	/**
     * GameControllerから抽選を呼び出すためのメソッド
     * 基底クラスの抽選ロジックを呼び出し、次回実行イベントを決定する。
     */
	public void selectEvent(GameStatus status) {
		// ★★★ 修正箇所：基底クラスの抽選ロジックを呼び出す ★★★
		super.selectNextEvent(status);
	}
	
	/**
     * 抽選されたイベントを取得する
     * GameControllerが提案メッセージや資金チェックに利用する。
     */
	public InitiationEvent getSelectedEvent() {
		// 基底クラスの selectedEvent を InitiationEvent にキャストして返す
		return (InitiationEvent) super.getSelectedEvent();
	}
	
	/**
     * 提案メッセージを取得する
     * GameControllerが実行確認に利用する。
     */
	public String getProposalMessage() {
		InitiationEvent event = this.getSelectedEvent();
		if (event != null) {
			// InitiationEvent の getProposalMessage() が呼ばれることを想定
			return event.getProposalMessage(); 
		}
		return "実行可能なイニシエーションイベントは全て完了しました。";
	}
	
}