package logic;


import java.util.Random;

/**
 * 修行クラス
 * 修行コマンドを実行すると、体力が減り信者を獲得する
 * 失敗することもある
 */

import data.GameStatus;

public class Training implements GameAction {
	 
	@Override
	public String execute(GameStatus status) {
		
		// 10分の3の確率で失敗する
		Random random = new Random();
		int r = random.nextInt(9);
		
		if(r > 2 ) {
			// 修行すると体力が減る
			status.setHp(status.getHp()-30);
			// 健康状態を取得して体力増減を変えてみたい
			// 減少値もランダム要素入れたい
			
			// 信者が増える
			status.setFollowers(status.getFollowers()+500);
			// 増加値もランダム要素入れたい
			
			return "修行に成功しました。\n体力が30減り、信者が500増えました。";
			
		}else {
			// 修行すると体力が減る
			status.setHp(status.getHp()-40);
			return "修行に失敗しました・・・。";
		}
	}

}
