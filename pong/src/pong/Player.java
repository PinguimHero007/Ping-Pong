package pong;

import java.awt.Color;
import java.awt.Graphics;

public class Player {
	public boolean right,left;
	
	public int width,height;
	public int x,y;
	public Player(int x,int y) {
		this.x = x;
		this.y =y;
		width = 110;
		height = 100;
	}
	public void tick() {
		if(right) {
			x++;
			x ++;
			x ++;
			x ++;
			x ++;
			x ++;
			
		}else if(left) {
			x --;
			x --;
			x --;
			x --;
			x --;
			x --;
		}
		if(x+width > Game.WIDTH) {
		x = Game.WIDTH - width;
		}
		else if(x < 0) {
			x = 0;
		}
	
	}
	
	public void render(Graphics g) {
		g.setColor(Color.RED);
		g.fillRect(x,y,width,height);
	}
}
