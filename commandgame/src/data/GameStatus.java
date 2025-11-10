package data;
/**
 * 状態を保持・管理するクラス
 * セーブロードのためシリアライズから実装
 */

import java.io.Serializable;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class GameStatus implements Serializable {
	// 保険
	private static final long serialVersionUID = 1L;
	
	// 表示するフィールド
	private LocalDate currentDate = LocalDate.of(1986, 11, 1);	// 日付
	private int hp = MAX_HP;			// 体力
	private HealthStatus healthStatus = HealthStatus.HEALTHY;	// 健康状態
	private int followers = 1000;	// 信者数
	private int shopCount = 0;		// 店舗数
	private int facilityCount = 0;	// 施設数
	private long money = 40000;	// 資金
	
	// 内部ステータスフィールド
	private int trainingStep = 0;		// 修行進行度
	private int evangelismStep = 1;		// 布教活動進行度
	private int initiationStep = 1;		// イニシエーション進行度
	private int investmentStep = 1;		// 投資進行度
	private int EndingFlag = 0;			// マルチエンディング管理フラグ
	public static final int MAX_HP = 100; // 最大HP
    public static final int MIN_HP = 0; // 最小HP
    private static final int INCOME_PER_SHOP = 70;  // インカム70万
    private static final int INCOME_PER_FACILITY = 80; // インカム80万
	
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
	
	public int getCurrentYear() {
		return this.currentDate.getYear();
	}
	
	public int getCurrentMonth() {
		return this.currentDate.getMonthValue();
	}
	
	public int getHp() {
		return hp;
	}
	// クランプ処理
	public void setHp(int hp) {
		int clampedHp = Math.max(MIN_HP, hp);
		clampedHp = Math.min(MAX_HP, clampedHp);
		this.hp = clampedHp;
		if (this.hp >= 92) {
            this.healthStatus = HealthStatus.HEALTHY;
        }
	}
	
	public HealthStatus getHealthStatus() {
		return healthStatus;
	}
	public void setHealthStatus(HealthStatus healthStatus) {
		this.healthStatus = healthStatus;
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
	+ this.hp + "\n状態：" + this.healthStatus.getDisplayStatus() + "\n信者数：" + this.followers
				+ "\n店舗：" +  this.shopCount + "\n施設：" + facilityCount + 
				"\n資金：" + nf.format(this.money) + "万円";
		
	}
	
	// 布教活動進行度更新(状態の保持管理はGameStatusの責任範疇のため)
	public void advanceEvangelismCount() {
        // ステップをインクリメント
        this.evangelismStep++;
    }
	
	// 信者増減
	public void addFollowers(int i) {
		this.followers += i;
	}
	
	// 資金増減
	public void changeMoney(long i) {
		this.money += i;
	}
	
	// イニシエーション進行度更新(状態の保持管理はGameStatusの責任範疇のため)
	public void advanceInitiationActionCount() {
		this.initiationStep++;
	}
	
	// 投資進行度更新(状態の保持管理はGameStatusの責任範疇のため)
	public void advanceInvestmentActionCount() {
		this.investmentStep++;
	}

	// 日付進行
	public void advanceDate() {
        this.currentDate = this.currentDate.plusMonths(1).withDayOfMonth(1);
    }
	
	// ターン開始時に店舗・施設数で資金が増える
	public void applyPassiveIncome() {
		int totalIncome = 
				this.shopCount * INCOME_PER_SHOP +
				this.facilityCount * INCOME_PER_FACILITY;
		changeMoney(totalIncome);
	}
	
	// 店舗増減
	public void addStores(int i) {
		this.shopCount += i;
	}
	
	// 施設増減
		public void addFacilities(int i) {
			this.facilityCount += i;
		}

	

}
