package game;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

import game.Nave.Proyectil;

public class GamePanel extends JPanel{
	Nave nave;
	FinalBoss FBoss;
	Gf gf;
	GameFrame gameFrame;
	private Image fondo;
	public GamePanel(GameFrame gameFrame) {
		this.gameFrame = gameFrame;
		nave = new Nave(50, 50);
		FBoss = new FinalBoss(700,400,300,400, gameFrame);
		fondo = new ImageIcon(getClass().getResource("/resources/img/fondo.gif")).getImage();
		
		int tiempo=0;
		Timer time = new Timer(10, new ActionListener() {	
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				repaint();
			}
		});
		time.start();
		addKeyListener(nave);
		setFocusable(true);
	}
	@Override
	protected void paintComponent(Graphics g) {
		// TODO Auto-generated method stub
		super.paintComponent(g);
		g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
		FBoss.mover();
		FBoss.atacar(g, nave);
		nave.mostrar(this, g);
		FBoss.mostrar(g);
		for (Proyectil proyectil : nave.proyectiles) {
	        proyectil.dibujar(g);
	    }
		
	}
}
