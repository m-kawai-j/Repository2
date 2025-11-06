package logic;
/**
 * 休憩クラス
 * 体力を回復する
 * 異常状態だと体力を回復しない
 */


import data.GameStatus;

public class RestAction implements GameAction {

	@Override
	public String execute(GameStatus status) {
		status.setHp(status.getHp() + 30);
		return "休憩しました";
	}

}
