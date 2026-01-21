package pong;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

public class Game extends Canvas implements Runnable,KeyListener{

	public final static int WIDTH = 940;
	public final static int HEIGHT = 470;
	private final int SCALE = 2;
	public static Player player;
	public static Inimigo inimigo;
	public static Bola bola;
	
	public BufferedImage layer = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB);
	public Game() {
		player = new Player(460,HEIGHT-10);
		inimigo = new Inimigo(460,0);
		bola = new Bola(460,HEIGHT/2-1);
		this.setPreferredSize(new Dimension(WIDTH*SCALE,HEIGHT*SCALE));
		
		//mexa o curso até o Game para adicionar os metodos do keylistener.
		this.addKeyListener(this);
	}
	//quando implementa Runnable têm que botar os metodos no caso public void run(){      }
	//se quiser só mova o curso do mouse para Game que vai aparecer.
	
	public static void main(String[]args) {
		
	
		Game game = new Game();
		//JFrame é um objeto do próprio java para criar uma nova janela. 
		JFrame frame = new JFrame("Ping Pong (versão Kaio)");
		
		//isso é para que o usuario não reidimensione a janela.
		frame.setResizable(false);
		
		//isso é para quando o usuario fechar a janela não fique rodando por trás do Java.
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(game);
		frame.pack();
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		
		new Thread(game).start();;
		
	}
 
	public void tick() {
		player.tick();
		inimigo.tick();
		bola.tick();
	}

	public void render() {
		
		 BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		Graphics g = layer.getGraphics();
		g.setColor(Color.black);
		g.fillRect(0,0, WIDTH, HEIGHT);
		player.render(g);
		inimigo.render(g);
		bola.render(g);
		
		g.setFont(new Font ("Arial",Font.BOLD,90));
		g.setColor(Color.WHITE);
		g.drawString("- - - - - - - - - - - - - - - - - ", 13, 270);
		
		g = bs.getDrawGraphics();
		g.drawImage(layer,0,0, WIDTH*SCALE,HEIGHT*SCALE,null);
		bs.show();
	}
	
	public void run() {
		
		while(true) {

			render();
			tick();
		try {
			Thread.sleep(1000/60);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		}
	}
	
	public void keyTyped(KeyEvent e) {
		
		
	}
	//aqui no keypressed você vai dizer quais teclas são pressionadas e oque acontece se forem
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			
			player.right = true;
		}else if(e.getKeyCode() == KeyEvent.VK_LEFT) {
			player.left = true;
		}
			
		
	}
	//nota:quando botar teclas pressionadas diga também aqui quando não são pressionadas no caso keyRealeased
	public void keyReleased(KeyEvent e) {
		
if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			
			player.right = false;
		}else if(e.getKeyCode() == KeyEvent.VK_LEFT) {
			player.left = false;
		}
	}
	
	
}
