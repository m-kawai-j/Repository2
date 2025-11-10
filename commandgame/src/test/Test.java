package test;

import data.GameStatus;
import logic.EvangelismAction;
import logic.InitiationAction;
import logic.InvestmentAction;
import logic.RestAction;
import logic.Training;

public class Test {

	public static void main(String[] args) {
		GameStatus g = new GameStatus();
		Training t = new Training();
		RestAction r = new RestAction();
		EvangelismAction e = new EvangelismAction();
		InitiationAction i = new InitiationAction();
		InvestmentAction in = new InvestmentAction();
		System.out.println(t.execute(g));
		System.out.println(g.toString());
		System.out.println(r.execute(g));
		System.out.println(g.toString());
		System.out.println(e.execute(g));
		System.out.println(g.toString());
		System.out.println(e.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(i.execute(g));
		System.out.println(g.toString());
		System.out.println(in.execute(g));
		System.out.println(g.toString());
		System.out.println(in.execute(g));
		System.out.println(g.toString());
		System.out.println(in.execute(g));
		System.out.println(g.toString());
		System.out.println(in.execute(g));
		g.advanceDate();
		System.out.println(g.toString());
		System.out.println(in.execute(g));
		g.advanceDate();
		System.out.println(g.toString());
	}

}
