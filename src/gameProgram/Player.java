
	package gameProgram;

	public class Player 
	{
		static String playerName="John";
		
		public static void main(String[] args)
		{
			Game g=new Game();
			Weapon w=g.pressButton();
			w.use();
		}
	}


