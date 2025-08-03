package pongGame;


import java.awt.*;

public class Score1 extends Rectangle{
	

	static int GAME_WIDTH;
	static int GAME_HEIGHT;
	int player1;
	int player2;
	
	Score1(int GAME_WIDTH, int GAME_HEIGHT){
		Score1.GAME_WIDTH = GAME_WIDTH;
		Score1.GAME_HEIGHT = GAME_HEIGHT;
	}
	public void Score(int gameWidth, int gameHeight) {
		// TODO Auto-generated constructor stub
	}
	public void draw(Graphics g) {
		g.setColor(Color.white);
		g.setFont(new Font("Consolas",Font.PLAIN,60));
		
		g.drawLine(GAME_WIDTH/2, 0, GAME_WIDTH/2, GAME_HEIGHT);
		
		g.drawString(String.valueOf(player1/10)+String.valueOf(player1%10), (GAME_WIDTH/2)-85, 50);
		g.drawString(String.valueOf(player2/10)+String.valueOf(player2%10), (GAME_WIDTH/2)+20, 50);
	}
}
