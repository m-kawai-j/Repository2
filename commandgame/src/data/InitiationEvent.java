package data;

import java.util.Random;

// 15個のイベントの種類とロジックを定義
public enum InitiationEvent {
    EVENT_1, EVENT_2, EVENT_3, EVENT_4, EVENT_5, EVENT_6, EVENT_7, EVENT_8, 
    EVENT_9, EVENT_10, EVENT_11, EVENT_12, EVENT_13, EVENT_14, EVENT_15;

    // 実行ロジック：イベントIDに基づいてステータスを変更し、メッセージを返す
    public String executeLogic(GameStatus status) {
        Random rand = new Random();
        String message;
        
        // ※ ここで各イベントの具体的なロジックを記述します
        switch (this) {
            case EVENT_1:
                status.setHp(status.getHp() + 10);
                message = "イベント1: 体力が回復しました。";
                break;
            case EVENT_2:
                status.changeMoney(-3000);
                message = "イベント2: 不慮の出費があり、資金が減少しました。";
                break;
            case EVENT_3:
                status.addFollowers(100);
                message = "イベント3: 新たな出会いがあり、信者が増加しました。";
                break;
            case EVENT_4:
                status.setHp(status.getHp() - 5);
                message = "イベント4: 軽微な疲労が蓄積しました。";
                break;
            case EVENT_5:
                status.changeMoney(20000);
                message = "イベント5: 大きな資金を獲得しました。";
                break;
            case EVENT_6:
                status.setHp(status.getHp() - 10);
                message = "イベント6: 計画に無理があり、体力を消耗しました。";
                break;
            case EVENT_7:
                status.addFollowers(10);
                message = "イベント7: 小さな進展がありました。";
                break;
            case EVENT_8:
                status.setHp(status.getHp() + 5);
                message = "イベント8: 体力がわずかに回復しました。";
                break;
            case EVENT_9:
                status.changeMoney(-1000);
                message = "イベント9: わずかな資金が失われました。";
                break;
            case EVENT_10:
                message = "イベント10: 特に変化はありませんでした。";
                break;
            case EVENT_11:
                status.changeMoney(10000);
                message = "イベント11: 中程度の資金を獲得しました。";
                break;
            case EVENT_12:
                status.setHp(status.getHp() + 5);
                message = "イベント12: わずかな回復。";
                break;
            case EVENT_13:
                status.addFollowers(300);
                message = "イベント13: 中程度の信者増加がありました。";
                break;
            case EVENT_14:
                status.changeMoney(-500);
                message = "イベント14: 軽微な資金減少。";
                break;
            case EVENT_15:
                if (rand.nextBoolean()) {
                    status.setHp(status.getHp() + 10);
                    message = "イベント15: 幸運な結果で体力が回復しました。";
                } else {
                    status.changeMoney(-5000);
                    message = "イベント15: 不運な結果で資金を失いました。";
                }
                break;
            default:
                message = "予期せぬイベントが発生しました。";
                break;
        }
        return message; // 結果メッセージを返す
    }
}