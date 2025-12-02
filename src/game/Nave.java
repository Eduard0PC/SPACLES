package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Nave implements KeyListener{
	//Variables
	private int posX;
	private int posY;
	//Variables temporales
	private int ancho;
	private int alto;
	private int espAtac = 0;
	
    private boolean isStuneao = false;  // This flag will disable movement when true
    private int stunDuracion = 0;  
    
	//Añada archivo para imagen de nave
	//Variables de métodos
	enum MOVE{
		UP,
		DOWN,
		LEFT,
		RIGHT,
		ATTACK
	}
	ArrayList<Proyectil> proyectiles = new ArrayList<>();
	private Map<Integer,MOVE> moves =  new HashMap<>();
	private EnumMap<MOVE, Boolean> movesActivados = new EnumMap<>(MOVE.class);
	//Variables de prueba
	public Nave() {}
	public Nave(int X, int Y) {
		map(moves);
		posX=X;
		posY=Y;
		//Variables temporales del constructor
		ancho=80;
		alto=80;
		new Timer(5, e -> {
            moverProyectiles(800);
            if(espAtac > 0){
    			espAtac--;
    		}
        }).start();
	}
	public int getPosX() {
		return posX;
	}
	public void setPosX(int posX) {
		this.posX = posX;
	}
	public int getPosY() {
		return posY;
	}
	public void setPosY(int posY) {
		this.posY = posY;
	}
	
	public int getArea(){
		return posX*posY;
	}
	
	public double getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }
    
    public boolean isStuneao() {
        return isStuneao;
    }

    public void setStuneao(boolean isStunned) {
        this.isStuneao = isStunned;
    }

    public void setStunDuracion(int stunDuration) {
        if(this.stunDuracion < 50){
        	this.stunDuracion += stunDuration;        	
        }
    }

    public void duracion() {
        if (stunDuracion > 0) {
            stunDuracion--;
        }else{
        	setStuneao(false);
        }
    }

	
	public void mostrar(JPanel panel, Graphics g){
		ImageIcon sprite = new ImageIcon(getClass().getResource("/resources/img/Nave.gif"));
	    g.drawImage(sprite.getImage(), posX, posY, ancho, alto, null);
	    //g.drawOval(posX+8, posY+7, ancho-10, alto-20);
	}
	public void map(Map<Integer,MOVE> moves) {
		//Movimientos
		moves.put(KeyEvent.VK_UP,MOVE.UP);
		moves.put(KeyEvent.VK_DOWN,MOVE.DOWN);
		moves.put(KeyEvent.VK_LEFT,MOVE.LEFT);
		moves.put(KeyEvent.VK_RIGHT,MOVE.RIGHT);
		//Ataques
		moves.put(KeyEvent.VK_SPACE, MOVE.ATTACK);
	}
	//Metodos de prueba
	//Fin de metodos de prueba
	private void mover(MOVE move, int dis) {
		switch(move) {
			case UP:
				setPosY(getPosY()-dis);
				break;
			case DOWN:
				setPosY(getPosY()+dis);
				break;
			case LEFT:
				setPosX(getPosX()-dis);
				break;
			case RIGHT:
				setPosX(getPosX()+dis);
				break;
			case ATTACK:
				atacar();
		}
	}
	private void getMove(int step) {
	    if (this.isStuneao) {
	        return;
	    }

	    for (Map.Entry<MOVE, Boolean> entry : movesActivados.entrySet()) {
	        if (entry.getValue()) {
	            mover(entry.getKey(), step);
	            System.out.println(entry.getKey());
	        }
	    }
	}
	private void atacar() {
		if(espAtac <= 0){
			proyectiles.add(new Proyectil(posX + ancho, posY + alto / 2, 5, 10));			
			espAtac += 50;
		}
		
	}
	
	class Proyectil {
        int x, y;
        int ancho = 2, alto = 2;  // Forma
        int velocidad = 2;
        Image misilImagen;

        public Proyectil(int x, int y, int velocidad, int herida) {
            this.x = x;
            this.y = y;
            this.velocidad = velocidad;

            // Cargar la imagen del misil
            ImageIcon icono = new ImageIcon(getClass().getResource("/resources/img/ProyectilNave.gif"));
            	// Verifica la ruta de la imagen
            misilImagen = icono.getImage();
        }
        
        public int getX(){
        	return this.x;
        }
        
        public int getY(){
        	return this.y;
        }

        // Mover el proyectil
        public void mover() {
            x += velocidad;
        }

        // Dibujar el proyectil 
        public void dibujar(Graphics g) {
            if (misilImagen != null) {
                g.drawImage(misilImagen, x, y, 40,40,null);  // Dibuja la imagen del misil
            } else {
                // Si no hay imagen, dibujar un rectángulo por defecto
                g.setColor(Color.BLUE);
                g.fillRect(x, y, ancho, alto);
            }
        }

        // Verificar si el proyectil está fuera de la pantalla
        public boolean estaFueraDePantalla(int panelWidth) {
            return x > panelWidth || x < 0;  // Ajusta si los disparos enemigos van en dirección negativa
        }
    }
	
	// Mover todos los proyectiles
    public void moverProyectiles(int panelWidth) {
        for (int i = 0; i < proyectiles.size(); i++) {
            Proyectil proyectil = proyectiles.get(i);
            proyectil.mover();

            // Eliminar el proyectil si está fuera de la pantalla
            if (proyectil.estaFueraDePantalla(panelWidth)) {
                proyectiles.remove(i);
                i--;
            }
        }
    }
	
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
	}
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		int cTecla=e.getKeyCode();
		MOVE adMove=moves.get(cTecla);
		try {
			movesActivados.put(adMove, true);
		}catch(NullPointerException ne) {
			
		}
		getMove(10);
	}
	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		int cTecla=e.getKeyCode();
		MOVE adMove=moves.get(cTecla);
		try {
			movesActivados.put(adMove, false);
		}catch(NullPointerException ne) {
			
		}
	}
}