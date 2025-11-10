package data;

import java.util.Random;

import logic.EventLogic;

/**
 * InitiationActionで抽選されるイベントを定義するクラス
 */
public enum InitiationEvent implements EventLogic {
    // イベントIDを定義
    EVENT_1("アニャータ・ケイマ正大師いわく、\n「シャクティーパットを施せば、火と水の洗礼を受けずにすみ、最高の喜びでしょう。」\n",50),
    EVENT_2("クッジュッタラーいわく、\n「尊師のエネルギーを込めた神秘の霊石を施し、霊性を向上させてはどうでしょうか。」\n",70),
    EVENT_3("サクラー正悟師いわく、\n「尊師御尊像をつくり施せば、なかなか会うことのできない\n信者の心の隙間をうめることができるでしょう。」\n",80), 
    EVENT_4("ディーラー到達光師いわく、\n「新会員のために、グルの説法テープが必要です。」\n",100), 
    EVENT_5("カンカー・レーヴァタ師長補いわく、\n「尊師の霊的エネルギーの含まれる湯を施すことによって、解脱が早まるでしょう。」\n",50), 
    EVENT_6("ボーディサットヴァ・ヴィマラ師いわく、\n「解脱特別修法（プルシャ）をつくり、修行に役立ててみてはいかがでしょうか。」\n",100), 
    EVENT_7("キサーゴータミー正悟師いわく、\n「尊師と記念撮影をし、末代まで語り継ぎたいという信者が多数あると思います。」\n",100), 
    EVENT_8("サルバニー・ヴァラナ・ヴィシュカンビン師長いわく、\n「尊師の優秀な遺伝子を皆に分け与えるべきです。」\n",150), 
    EVENT_9("ウルヴェーラ・カッサパ師長補いわく、\n「マントラをリズム良く唱えるために、メトロノームが必要です。」\n",150), 
    EVENT_10("ヴァジラティッサ師長いわく、\n「体を浄化するため、キリストのイニシエーションを取り入れるべきです。」\n", 250), 
    EVENT_11("ボーディサットヴァ・クリシュナナンダ師長いわく、\n「本来なら死後味わう恐怖をここで体験し、カルマを落としてみてはどうでしょうか。」\n",300), 
    EVENT_12("メッターベーサッジャパンディタ師いわく、\n「尊師の血を分け与えてはどうでしょうか。」\n",500), 
    EVENT_13("ジーヴァカ正悟師いわく、\n「現代科学の粋を集めて、瞑想をするべきです。」\n",500), 
    EVENT_14("マンジュシュリー・ミトラ正大師いわく、\n「尊師の脳波を電極によって送り込むことが大切です。」\n",500), 
    EVENT_15("マハー・グル・アサハラいわく、\n「一般人はカルマが強いので子孫を残すべきではない。\n最終解脱者の義務として施さなければならない」\n",0),
	EVENT_16("ウッパラヴァンナー正悟師いわく、\n「在家信者の中から、サマナを募りましょう。\n」",100);
	
	
	// フィールド
	private final String proposalMessage; 
	private final long moneyChange;
	
	// ランダム要素やめるならいらないよ
    private static final Random rand = new Random();
    
    // コンストラクタ
    InitiationEvent(String proposalMessage,long moneyChange) {
        this.proposalMessage = proposalMessage;
		this.moneyChange = moneyChange;
    }


    @Override
    public String executeLogic(GameStatus status) {
    	 long finalMoneyChange = this.moneyChange;
    	 long originalProfit = 0L; // オリジナルの利益額を保持
    	 long appliedMoneyChange = 0L; // ★実際にステータスに適用する金額を追跡する変数★
    	 String resutMessage;
    	 // 利益（moneyChangeが正の値）の場合のみ、信者数に応じた補正をかける
    	    if (finalMoneyChange > 0) {
    	        originalProfit = finalMoneyChange; 
    	        
    	        // 1. 現在の信者数を取得
    	        long believerCount = status.getFollowers(); // GameStatusにgetBelieverCount()があることを前提
    	        
    	        // 2. 信者数に応じた乗数計算 (例: 信者数 / 100000 + 1)
    	        // 10万人で1倍、20万人で2倍、30万人で3倍... となる（例示）
    	        // ※ 実際の増益ロジックは、主君の戦略に基づいて調整してください。
    	         long multiplier = 1 + (believerCount / 1000); 
    	        
    	        // 3. 最終的な利益額を計算
    	        finalMoneyChange = originalProfit * multiplier;
    	    }
    	
        switch (this) {
            case EVENT_1:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "\n霊的エネルギーを直接注入し、クンダリニーを覚醒させました。\n";
            	break;
            case EVENT_2:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "尊師の純粋なエネルギーを放射する霊石、ヒヒイロカネを用意しました";
            	break;
            case EVENT_3:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "なかなか、かわいい像をつくることができました。\n";
            	break;
            case EVENT_4:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "新会員の願いをかなえる宝石の言葉をつくってみました。1000時間を目標として聴くとよいでしょう。\n";
            	break;
            case EVENT_5:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "残り湯からミラクルポンドと御宝髪を得ることができました。\n";
            	break;
            case EVENT_6:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "センスのあるバッジ「プルシャ」と、すてきな香りの「たまて箱」ができました。";
            	break;
            case EVENT_7:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "永代幸福祈願を施しました。\n";
            	break;
            case EVENT_8:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "愛のイニシエーションを受けた者の修行ステージが上がりました。\n";
            	break;
            case EVENT_9:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "おもいつきだけでつくってみた結果、なんともいえない器具「マントラメトロノーム」が誕生しました。\n";
            	break;
            case EVENT_10:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "飲んだ者の気分が悪くなり、相当のカルマを落とせたようです。";
            	break;
            case EVENT_11:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "バルドーの悟りのイニシエーションを与えました。\n";
            	break;
            case EVENT_12:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	status.setHp(status.getHp()-30);
            	resutMessage = "血のイニシエーションを施しました。すこし貧血ぎみです。体力が減りました。";
            	break;
            case EVENT_13:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "シークレットイニシエーションを完成させました。";
            	break;
            case EVENT_14:
            	status.changeMoney(finalMoneyChange);
                appliedMoneyChange = finalMoneyChange;
            	resutMessage = "ＰＳＩ（パーフェクト・サーベション・イニシエーション）を開発することができました。\n";
            	break;
            case EVENT_15:
            	status.setHp(status.getHp()+50);
            	resutMessage = "\n左道タントライニシエーションを行いました。やる気が出て体力が増えました。";
            	break;
            case EVENT_16:
                if (rand.nextBoolean()) {
                	status.changeMoney(finalMoneyChange);
                    appliedMoneyChange = finalMoneyChange;
                	resutMessage = "お布施の明細を記入する用紙を用意しました。\n";
                } else {
                	resutMessage = "何も起きませんでした。";
                }break;
            default:
                // エラー時のフォールバック
            	resutMessage =  "予期せぬイベントが発生しました。";
            	break;
        }
        
     // --- 修正2: 資金変動結果をメッセージに追加 ---
        if (appliedMoneyChange != 0) {
            String sign = appliedMoneyChange > 0 ? "+" : "";
            // String.format("%,d") で三桁区切り表示に対応
            String moneyDisplay = String.format("\nイニシエーションを受けた信者から\n💰 %s%,d 万円のお布施を受け付けました。", sign, appliedMoneyChange);
            return resutMessage + moneyDisplay;
        }
        
        return resutMessage;
        
    }


	public String getProposalMessage() {
		return proposalMessage;
	}


	public long getMoneyChange() {
		return moneyChange;
	}
}