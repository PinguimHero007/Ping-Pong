package pong;

import java.awt.Color;
import java.awt.Graphics;

public class Inimigo {

	//isso aqui é porque como o inimigo varia então precisamos de números quebrados,não é algo definido como o 
	//jogador que já é algo mais inteiro.
	public double x,y;
	public int width,height;
	
	public Inimigo(int x,int y){
		this.x = x;
		this.y = y;
		width = 110;
		height = 10;
				
		
	}
	public void tick() {
		
		x += (Game.bola.x - x - 8)*0.3;
		x -= (Game.bola.x - x - 8)*0.3;
		
	}
	
	public void render(Graphics g) {
		
		g.setColor(Color.BLUE);
		g.fillRect((int)x,(int) y, width, height);
		
		
	}
	
	
	
}
