package logic;

import java.util.Random;

import data.GameStatus;
import data.HealthStatus; // HealthStatusをインポート

/**
 * 修行クラス
 * 修行コマンドを実行すると、体力が減り信者を獲得する
 * 失敗することもある
 */

public class Training implements GameAction {
    
    private static final Random RANDOM = new Random();
    
    // 基本失敗確率 (0.0〜1.0)
    private static final double BASE_FAILURE_RATE = 0.3; 
    
    // 健康状態が悪化する基本確率 (0.0〜1.0)
    private static final double BASE_FATIGUE_RATE = 0.2; 
    
    // 体力減少のランダム範囲 (最低/最大)
    private static final int MIN_HP_LOSS = 20;
    private static final int MAX_HP_LOSS = 40;
    
    // 成功時の信者増加のランダム範囲 (最低/最大)
    private static final int MIN_FOLLOWER_GAIN = 400;
    private static final int MAX_FOLLOWER_GAIN = 650;
    
    @Override
    public String execute(GameStatus status) {
        
        // 1. 失敗確率の計算
        double currentFailureRate = BASE_FAILURE_RATE + status.getHealthStatus().getFailurePenalty();
        
        boolean isSuccess = RANDOM.nextDouble() > currentFailureRate;
        String message;
        
        // 体力減少値を決定 (成功/失敗で共通)
        int hpLoss = MIN_HP_LOSS + RANDOM.nextInt(MAX_HP_LOSS - MIN_HP_LOSS + 1);
        status.setHp(status.getHp() - hpLoss);
        
        if (isSuccess) {
            // 2. 成功処理
            int followerGain = MIN_FOLLOWER_GAIN + RANDOM.nextInt(MAX_FOLLOWER_GAIN - MIN_FOLLOWER_GAIN + 1);
            status.setFollowers(status.getFollowers() + followerGain);
            
            message = String.format("修行に成功しました。\n体力が%d減り、信者が%d増えました。", hpLoss, followerGain);
            
        } else {
            // 3. 失敗処理 (体力減少は上で既に実行済み)
            message = String.format("修行に失敗しました...。\n体力が%d減りました。", hpLoss);
        }
        
        // 4. 健康状態の悪化チェック (成功/失敗に関わらず発生)
        if (status.getHealthStatus() != HealthStatus.SICK) {
            
            // 連続実行による疲労確率の増加要素 (例: 疲労率を現在の悪化度に応じて増加)
            double fatigueRate = BASE_FATIGUE_RATE + status.getHealthStatus().getFailurePenalty() * 0.5;
            
            if (RANDOM.nextDouble() < fatigueRate) {
                HealthStatus nextStatus = status.getHealthStatus().getNextWorseStatus();
                status.setHealthStatus(nextStatus);
                message += "\n【警告】無理が祟り、健康状態が「" + nextStatus.getDisplayStatus() + "」に悪化しました！";
            }
        }
        
        return message;
    }

}
