package gameProgram;

	import java.util.Scanner;
	public class Game {
		static String gameName="COD";
		Weapon pressButton()
		{
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter the Score: ");
			int score=sc.nextInt();
			if(score<=400)
			{
				System.out.println("You Got the Knife");
				Knife k=new Knife();
				return k;
			}
			else if(score>400 && score<=800)
			{
				System.out.println("You got the Gun");
				Gun g=new Gun();
				return g;
			}
			else
			{
				System.out.println("You got the Bomb");
				Bomb b=new Bomb();
				return b;
			}
		}
	}


