package logic;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * 布教活動クラス
 * 資金を消費して、信者を得る
 * 実行回数で内容が変わる
 */
import data.GameStatus;

public class EvangelismAction implements GameAction {
	// if分岐を考えたが、進行度取得から直で処理を呼び出せるようにした
    // 進行度(1-5)と、実行すべきメソッドを結びつけるMapを定義
    private static final Map<Integer, BiFunction<EvangelismAction, GameStatus, String>> STEP_ACTIONS;

    static {
        STEP_ACTIONS = new HashMap<>();
        // メソッド参照で各ステップのロジックをMapに登録 (※このクラスのprivateメソッドを参照)
        STEP_ACTIONS.put(1, EvangelismAction::executeStep1);
        STEP_ACTIONS.put(2, EvangelismAction::executeStep2);
        STEP_ACTIONS.put(3, EvangelismAction::executeStep3);
        STEP_ACTIONS.put(4, EvangelismAction::executeStep4);
        STEP_ACTIONS.put(5, EvangelismAction::executeStep5);
    }

    @Override
    public String execute(GameStatus status) {
        int step = status.getEvangelismStep();
        
        // 1. 実行可否のチェック (進行度が6以上の場合は実行不可)
        if (step > 5) {
            return "ビラ配りをしました";
        }
        
        // 2. Mapからメソッドを取得し実行 (stepは 1～5 のいずれか)
        BiFunction<EvangelismAction, GameStatus, String> action = STEP_ACTIONS.get(step);
        
        // 通常は到達しないが、防御的コーディングとしてnullチェック
        if (action == null) {
             return "布教活動の進行度に予期せぬエラーが発生しました。";
        }
        
        // メソッド実行。結果メッセージを取得。
        String message = action.apply(this, status); 

        // 3. 進行度を更新
        status.advanceEvangelismStep(); 
        
        // 4. 5回目が終わった直後（stepが6になった瞬間）のメッセージを付与
        if (status.getEvangelismStep() == 6) {
            return message + "\n\n布教活動の全イベントが完了しました。";
        }

        return message;
    }

    // --- 各イベントの実行ロジック (プライベートメソッド) ---
    // ここで資金や体力の増減ロジックを記述します

    private String executeStep1(GameStatus status) {
        status.setMoney(status.getMoney()-20000000); // 2000万円消費
        return "布教活動の第一段階を開始。初期投資として2,000万円を消費しました。";
    }

    private String executeStep2(GameStatus status) {
        int followersIncrease = 50 + (int)(Math.random() * 150);
        status.setFollowers(status.getFollowers() + followersIncrease);
        return "第二段階：情報収集の結果、信者数が" + followersIncrease + "人増加しました。";
    }
    
    private String executeStep3(GameStatus status) {
        status.setHp(status.getHp() - 10);
        return "第三段階：肉体的な疲労が溜まりました。体力が10減少しました。";
    }

    private String executeStep4(GameStatus status) {
        // 例：資金が一定以上ないと成功しないなどの条件分岐を入れることも可能
        return "第四段階：内部での連携を強化しました。";
    }

    private String executeStep5(GameStatus status) {
    	status.setMoney(status.getMoney()-20000000); // 最終収益
        return "第五段階：最終イベント成功。資金が15,000万円増加しました。";
    }
}