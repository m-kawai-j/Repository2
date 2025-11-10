package logic;

import java.util.Random;

import data.GameStatus;
import data.HealthStatus;

/**
 * 休憩クラス
 * 体力を回復し、健康状態に応じて回復量が変動する。
 * 異常状態だと確率で状態が改善する。
 */
public class RestAction implements GameAction {

    private static final Random RANDOM = new Random();
    
    
    // 基本体力回復のランダム範囲 (最低/最大)
    private static final int BASE_MIN_HP_RECOVERY = 30;
    private static final int BASE_MAX_HP_RECOVERY = 50;
    
    // 健康状態が改善する基本確率 (0.0〜1.0)
    private static final double BASE_RECOVERY_CHANCE = 0.6; 

    @Override
    public String execute(GameStatus status) {
        
    	HealthStatus initialStatus = status.getHealthStatus(); // 休憩前の状態を記録
    	int initialHp = status.getHp(); // 回復前のHPを記録
        
        // 1. 体力回復値の計算
        
        // 基本回復量をランダムに決定
        int baseRecovery = BASE_MIN_HP_RECOVERY + RANDOM.nextInt(BASE_MAX_HP_RECOVERY - BASE_MIN_HP_RECOVERY + 1);
        
        // 健康状態によるペナルティ適用 (風邪: 25%ペナルティなど)
        double recoveryMultiplier = 1.0 - initialStatus.getFailurePenalty(); 
        
        int finalRecovery = (int) (baseRecovery * recoveryMultiplier);
        
        // 体力を回復
        status.setHp(status.getHp() + finalRecovery);
        // 2. ★実際に回復した量の計算★
        int finalHp = status.getHp();
        int actualRecovery = finalHp - initialHp; // 実際に増えたHP
        
        // 2. 確率抽選（強制HEALTHYが起こらなかった場合のみ）
        HealthStatus postHpUpdateStatus = status.getHealthStatus(); 
        
        if (postHpUpdateStatus != HealthStatus.HEALTHY) { // まだ健康でない場合のみ抽選
            
            if (RANDOM.nextDouble() < BASE_RECOVERY_CHANCE) {
                // 次のより良い状態を取得し、状態を更新
                HealthStatus nextBetterStatus = getNextBetterStatus(postHpUpdateStatus);
                status.setHealthStatus(nextBetterStatus);
            }
        }
        
        // 3. 最終メッセージの生成（すべての状態変更完了後）
        HealthStatus finalStatus = status.getHealthStatus();
        String message = String.format("休憩しました。\n体力が%d回復しました。", actualRecovery);

        if (finalStatus != initialStatus) {
            
            // 状態が変化した場合のメッセージを統一的に処理
            if (finalStatus == HealthStatus.HEALTHY) {
                 // 強制回復 or 確率抽選でHEALTHYになった
                 message += "\n✨ 健康になりました！";
            } else {
                 // 確率抽選で一段階改善（例: 風邪→疲労）
                 message += "\n✅ 休息が功を奏し、健康状態が「" + finalStatus.getDisplayStatus() + "」に改善しました。";
            }
            
        } else if (initialStatus != HealthStatus.HEALTHY) {
            // 抽選や強制回復の条件を満たさず、状態が変わらなかった場合
            message += "\n休息しましたが、健康状態の改善は見られませんでした。";
        }
        
        return message;
    }
    
    /**
     * 現在の状態から一つ良い状態を取得するヘルパーメソッド
     */
    private HealthStatus getNextBetterStatus(HealthStatus current) {
        if (current == HealthStatus.SICK) return HealthStatus.TIRED;
        if (current == HealthStatus.TIRED) return HealthStatus.HEALTHY;
        return current; // HEALTHYの場合はHEALTHYのまま
    }
}