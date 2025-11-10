package logic;

import data.GameStatus;

/**
 * すべての行動が実装すべきインターフェース
 */

public interface GameAction {
	// フィールドなし
	// 抽象メソッド
	// 行動（コマンド実行）はすべて実行メソッドを持たせる
	// 実行したらString型のメッセージを返す
	String execute(GameStatus status);
	

}
