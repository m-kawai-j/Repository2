package logic;

import java.util.Random;

import data.GameStatus;
import data.InitiationEvent;

public class InitiationAction implements GameAction {

    // 1. 動的な重みテーブルを定義 (行:イベントID(1-15), 列:実行回数(1-16))
    // 16回目以降は、この16列目(インデックス15)のデータが固定で使われます。
    private static final int[][] EVENT_WEIGHTS = {
        //   1回目 2回目 3回目 4回目 5回目 6回目 7回目 8回目 9回目 10回目 11回目 12回目 13回目 14回目 15回目 16回目(固定)
        {100, 50, 10, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0}, // イベント 1
        {0, 50, 10, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0},   // イベント 2
        {0, 0, 30, 10, 20, 4, 5, 3, 1, 1, 0, 0, 0, 0, 0, 0},   // イベント 3
        {0, 0, 10, 30, 10, 2, 5, 5, 1, 5, 0, 0, 0, 0, 0, 0},   // イベント 4
        {0, 0, 0, 10, 30, 10, 20, 5, 1, 1, 1, 0, 2, 1, 0, 7},  // イベント 5
        {0, 0, 0, 0, 10, 30, 6, 10, 1, 1, 5, 0, 15, 1, 0, 7},  // イベント 6
        {0, 0, 0, 0, 5, 5, 2, 30, 10, 1, 7, 1, 0, 5, 1, 0, 7},  // イベント 7
        {0, 0, 0, 0, 10, 2, 5, 3, 10, 30, 1, 1, 2, 10, 5, 5, 0, 7},  // イベント 8
        {0, 0, 0, 0, 0, 0, 20, 2, 10, 30, 15, 2, 2, 5, 1, 0, 7},  // イベント 9
        {0, 0, 0, 0, 5, 10, 0, 10, 20, 30, 2, 6, 10, 1, 5, 7},  // イベント 10
        {0, 0, 0, 0, 5, 5, 5, 10, 10, 10, 30, 20, 10, 5, 0, 7},  // イベント 11
        {0, 0, 0, 0, 5, 2, 2, 2, 2, 2, 10, 10, 30, 30, 30, 6},  // イベント 12
        {0, 0, 0, 0, 5, 5, 5, 5, 0, 10, 5, 5, 5, 30, 30, 6},  // イベント 13
        {0, 0, 0, 0, 5, 5, 5, 5, 0, 10, 5, 5, 5, 30, 30, 6},  // イベント 14
        {0, 0, 0, 0, 1, 1, 3, 1, 1, 10, 20, 5, 10, 20, 30, 6}   // イベント 15
    };
    
    // 2. 進行回数から重み配列を選択し、抽選を行うヘルパーメソッド
    private InitiationEvent selectEvent(int currentCount) {
        int targetColumnIndex;

        // 実行回数が1未満（0以下）の場合、強制的に1回目のインデックスを使用
        if (currentCount < 1) { 
            currentCount = 1; 
        }

        // 実行回数に対応する列インデックスを決定
        if (currentCount <= 16) {
            // 1～16回目: 1を引いたインデックスを使用 (0～15)
            targetColumnIndex = currentCount - 1; 
        } else {
            // 17回目以降: 16回目のデータ (インデックス15) を固定として使用
            targetColumnIndex = 15;
        }

        // 抽選に使う重み配列（列データ）を取得
        int[] weights = new int[EVENT_WEIGHTS.length];
        int totalWeight = 0;
        
        // ★ 修正点: 重み配列（列）を構築し、totalWeightを動的に計算 ★
        for (int i = 0; i < EVENT_WEIGHTS.length; i++) {
            weights[i] = EVENT_WEIGHTS[i][targetColumnIndex];
            totalWeight += weights[i];
        }

        // 重み合計が0だった場合の防御的措置
        if (totalWeight == 0) {
            // 例えば、この回はイベント1が100%になるなど、代替ロジックを検討
            return InitiationEvent.EVENT_1; 
        }
        
        Random random = new Random();
        int roll = random.nextInt(totalWeight); // 合計値未満で乱数生成
        
        int currentWeightSum = 0;
        InitiationEvent[] events = InitiationEvent.values();
        
        // 重みづけ抽選アルゴリズム
        for (int i = 0; i < weights.length; i++) {
            currentWeightSum += weights[i];
            
            if (roll < currentWeightSum) {
                return events[i]; // 当選
            }
        }
        return null; // 通常は到達しない
    }

    @Override
    public String execute(GameStatus status) {
        // ※前提：GameStatusに getInitiationActionCount() と advanceInitiationActionCount() が必要
        int currentCount = status.getInitiationStep();
        
        // 1. 抽選
        InitiationEvent selectedEvent = selectEvent(currentCount);
        
        if (selectedEvent == null) {
            return "初期イベント抽選で予期せぬエラーが発生しました。データに問題がある可能性があります。";
        }
        
        // 2. ロジックを実行
        String message = selectedEvent.executeLogic(status);
        
        // 3. 実行回数を進める
        status.advanceInitiationActionCount();
        
        // 4. 結果メッセージを返す
        String header = (currentCount <= 16) ? 
            "【イニシエーション活動 " + currentCount + "回目】" : 
            "【イニシエーション活動（固定）】";

        return header + "\n" + message;
    }
}