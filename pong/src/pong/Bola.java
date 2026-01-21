package pong;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class Bola {
	public double x,y;
	public int width,height;
	public double dx,dy;
	public double speed = 5.1;
	
	public Bola(int x,int y){
		this.x = x;
		this.y = y;
		width = 30;
		height = 20;
			
		
		int angle = new Random(45).nextInt(90);
		dx = Math.cos(Math.toRadians(angle));
		dy = Math.sin(Math.toRadians(angle));
		
	}
	public void tick() {
		// o (+)e o (=) têm que sempre ficar juntos que nem o (==)que é usado em algumas vezes.
		if(x+(dx*speed) + width >= Game.WIDTH) {
			dx *= -1;
		}else if(x+(dx*speed) < 0){
			dx *= -1;
		}
		if(y >= Game.HEIGHT) {
			
			//ponto do Inimigo
			System.out.println("o inimigo venceu");
			//o new Game aqui e o return é para toda vez que um perder reiniciar
			new Game();
			return;
		}else if(y < 0) {
			//ponto do jogador
			System.out.println("tu venceu,parabéns");
			//o new Game aqui e o return é para toda vez que um perder reiniciar
			new Game();
			return;
		}
		Rectangle bounds = new Rectangle((int)(x+(dx*speed)),(int)(y+(dy*speed)),width,height);
		
Rectangle boundsPlayer = new Rectangle(Game.player.x,Game.player.y,Game.player.width,Game.player.height);
Rectangle boundsInimigo = new Rectangle((int)Game.inimigo.x,(int)Game.inimigo.y,Game.inimigo.width,Game.inimigo.height);

if(bounds.intersects(boundsPlayer)) {
	int angle = new Random().nextInt(359-45)+ 45 +1;
	dx = Math.cos(Math.toRadians(angle));
	dy = Math.sin(Math.toRadians(angle));
	if(dy > 0)
	dy *= -1;
}else if(bounds.intersects(boundsInimigo)) {
	int angle = new Random().nextInt(120-45)+45 +1;
	dx = Math.cos(Math.toRadians(angle));
	dy = Math.sin(Math.toRadians(angle));
	if(dy < 0)
	dy *= -1;
}
		x += dx*speed;
		y += dy*speed;
		
		
		
	}
	
	public void render(Graphics g) {
		
		g.setColor(Color.yellow);
		g.fillOval((int)x,(int) y, width, height);
		
		
	}
}
