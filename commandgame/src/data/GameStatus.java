package data;
/**
 * 状態を保持・管理するクラス
 */

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class GameStatus {
	// 表示するフィールド
	private LocalDate currentDate = LocalDate.of(1986, 11, 1);	// 日付
	private int hp = 100;			// 体力
	private String health = "健康";	// 健康状態※Enumにするべきだとおもう
	private int followers = 1000;	// 信者数
	private int shopCount = 0;		// 店舗数
	private int facilityCount = 0;	// 施設数
	private long money = 400000000;	// 資金
	
	// 内部ステータスフィールド
	private int trainingStep = 0;		// 修行進行度
	private int evangelismStep = 1;		// 布教活動進行度
	private int initiationStep = 1;		// イニシエーション進行度
	private int investmentStep = 0;		// 投資進行度
	private int EndingFlag = 0;			// マルチエンディング管理フラグ
	
//	// コンストラクタ
//	public GameStatus(LocalDate currentDate, int hp, String health, int followers, int shopCount, int facilityCount,
//			long money) {
//		super();
//		this.currentDate = currentDate;
//		this.hp = hp;
//		this.health = health;
//		this.followers = followers;
//		this.shopCount = shopCount;
//		this.facilityCount = facilityCount;
//		this.money = money;
//	}
	
	public GameStatus() {
		super();
	}
	
	// アクセッサ
	public LocalDate getCurrentDate() {
		return currentDate;
	}
	public void setCurrentDate(LocalDate currentDate) {
		this.currentDate = currentDate;
	}
	
	public int getHp() {
		return hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}
	
	public String getHealth() {
		return health;
	}
	public void setHealth(String health) {
		this.health = health;
	}
	
	public int getFollowers() {
		return followers;
	}
	public void setFollowers(int followers) {
		this.followers = followers;
	}
	
	public int getShopCount() {
		return shopCount;
	}
	public void setShopCount(int shopCount) {
		this.shopCount = shopCount;
	}
	
	public int getFacilityCount() {
		return facilityCount;
	}
	public void setFacilityCount(int facilityCount) {
		this.facilityCount = facilityCount;
	}
	
	public long getMoney() {
		return money;
	}
	public void setMoney(long money) {
		this.money = money;
	}
	
	public int getTrainingStep() {
		return trainingStep;
	}
	public void setTrainingStep(int trainingStep) {
		this.trainingStep = trainingStep;
	}
	
	public int getEvangelismStep() {
		return evangelismStep;
	}
	public void setEvangelismStep(int evangelismStep) {
		this.evangelismStep = evangelismStep;
	}
	
	public int getInitiationStep() {
		return initiationStep;
	}
	public void setInitiationStep(int initiationStep) {
		this.initiationStep = initiationStep;
	}
	
	public int getInvestmentStep() {
		return investmentStep;
	}
	public void setInvestmentStep(int investmentStep) {
		this.investmentStep = investmentStep;
	}
	
	public int getEndingFlag() {
		return EndingFlag;
	}
	public void setEndingFlag(int endingFlag) {
		EndingFlag = endingFlag;
	}

	
	
	
	// メソッド
	@Override
	public String toString() {
		NumberFormat nf = NumberFormat.getNumberInstance(Locale.JAPAN);
		return "【現在のステータス】\n" + "日付：" + this.currentDate + "\n体力：" 
	+ this.hp + "\n状態：" + this.health + "\n信者数：" + this.followers
				+ "\n店舗：" +  this.shopCount + "\n施設：" + facilityCount + 
				"\n資金：" + nf.format(this.money) + "円";
		
	}
	
	// 布教活動進行度更新(状態の保持管理はGameStatusの責任範疇のため)
	public void advanceEvangelismStep() {
        // ステップをインクリメント
        this.evangelismStep++;
    }
	
	// 信者増減
	public void addFollowers(int i) {
		this.followers += i;
	}

	public void changeMoney(int i) {
		this.money += i;
	}
	
	// イニシエーション進行度更新(状態の保持管理はGameStatusの責任範疇のため)
	public void advanceInitiationActionCount() {
		this.initiationStep++;
	}
	


	

}
