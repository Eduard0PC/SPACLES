package game;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map.Entry;

import javax.swing.ImageIcon;

import game.Nave.Proyectil;

import java.util.Random;

public class FinalBoss extends Boss{
	
	private GameFrame gameFrame; // Referencia a GameFrame
	
	private Random rd0 = new Random();
	private int rand0 = 100;
	private int maxTicks1 = 1000+rd0.nextInt(rand0);
	private int counterSMOVE1=0;
	private boolean Embestida=false;
	ArrayList <Gf> gf1 = new ArrayList<Gf>();
	ArrayList <Gf> gf2 = new ArrayList<Gf>();
	ArrayList <Gf> gf3 = new ArrayList<Gf>();
	ArrayList <Gf> gf4 = new ArrayList<Gf>();
	ArrayList <Gf> gf5 = new ArrayList<Gf>();
	ArrayList <Gf> desap;
	Random yo;
	
	private int posActX, posActY, golp = 0;
	private double rotacion[] = new double[2];
	
	private int bidaz = 500;
	private int bidaGf = 10000, inmu = 0;
	private int misilX, misilY;
	boolean impac = false;
	ImageIcon explo;
	
	private ArrayList <Integer> lastpos = new ArrayList<Integer>();
	private int bueno = 0, buenoMisil = 0, malo = 0;
	int numB=0; 
	private boolean que = false, so = false;
	//Guardar un movimiento para que no se repita
	private int tempevent=2; //N+1
	enum MOVE{
		UP,
		DOWN,
		LEFT,
		RIGHT
	}
	enum SPECIALMOVE{
		VERT,
		RUSH
	}
	enum ATTACKS{
		
	}
	private EnumMap<MOVE, Boolean> flmoves = new EnumMap<>(MOVE.class);
	private EnumMap<SPECIALMOVE, Boolean> flMOVES = new EnumMap<>(SPECIALMOVE.class);
	
	public FinalBoss(int X, int Y, int A, int B, GameFrame gameFrame) {
		super(X,Y,A,B);
		this.gameFrame = gameFrame;
		map();
	}
	@Override
	public void mostrar(Graphics g) {
	    ImageIcon sprite = new ImageIcon(getClass().getResource("/resources/img/Cuthulu.gif"));
	    g.drawImage(sprite.getImage(), getCX(), getCY(), getAncho(), getAlto(), null);
	}

	@Override
	public void mover() {
		// TODO Auto-generated method stub
		Random rd = new Random(); 
		//Elige un movimiento
		int numevent = rd.nextInt(2);
		if(numevent==0&&hayMovLibres()&&numevent!=tempevent) {
			tempevent=numevent;
			flMOVES.put(SPECIALMOVE.VERT, true);
		}else if(numevent==1&&hayMovLibres()&&numevent!=tempevent) {
			tempevent=numevent;
			flMOVES.put(SPECIALMOVE.RUSH, true);
		}
		moverVerticalmente(50,200,2);			
		Embestir(700, 1000, 600, 1);
	}
	@Override
	public void atacar(Graphics g, Nave nave) {
		yo = new Random();
	    nave.duracion();
	    ImageIcon balas1 = new ImageIcon(getClass().getResource("/resources/img/ProyectilBoss2.gif"));
	    ImageIcon balas2 = new ImageIcon(getClass().getResource("/resources/img/ProyectilBoss.gif"));
	    ImageIcon balas3 = new ImageIcon(getClass().getResource("/resources/img/Bala3.png"));
	    ImageIcon balas4 = new ImageIcon(getClass().getResource("/resources/img/Bala4.png"));
	    ImageIcon balas5 = new ImageIcon(getClass().getResource("/resources/img/ProyectilBoss0.gif"));
	    ImageIcon desapari= new ImageIcon(getClass().getResource("/resources/img/Impacto.gif"));
	    ImageIcon coli = null;
	    ImageIcon death = null;
	    ImageIcon exp = null;
	    if (que) {
	    	for (Gf i : gf1) {
	    		Movidas1(g, nave, i, 2, rotacion[0]);
	    	}
	    	for (Gf i : gf2) {
	    		Movidas1(g, nave, i, 3, -rotacion[0]);
	    	}
	    	for (Gf i : gf3) {
	    		Movidas1(g, nave, i, 4, rotacion[0]);
	    	}
	    	for (Gf i : gf4) {
	    		Movidas2(g, nave, i, 5, rotacion[1]);
	    	}
	    	for (Gf i : gf5) {
	    		Movidas3(g, nave, i, 6, -rotacion[1]);
	    	}
	    	
	    	if(bueno < 100){
	    		Disapari(g, desapari, desap);	    		
	    	}
	    	
	    	bueno++;
	    	if (impac) {
	    	    if (buenoMisil < 200) {
	    	        buenoMisil++;
	    	        explo = new ImageIcon(getClass().getResource("/resources/img/ImpactoB.gif"));
	    	        Impacto(g, explo);
	    	    } else if (buenoMisil >= 200) {
	    	        buenoMisil++;
	    	    } else {
	    	        explo = null;
	    	        impac = false;
	    	        buenoMisil = 0;  
	    	        
	    	    }
	    	}

	    	if (bueno > 400) {
	    		que = false;
	    		bueno = 0;
	    	}
	    } else {
	    	desap = new ArrayList<Gf>();
	    	desap.addAll(gf1);
	    	desap.addAll(gf2);
	    	desap.addAll(gf3);
	    	desap.addAll(gf4);
	    	desap.addAll(gf5);
	    	
	    	int chi = yo.nextInt(5)+1;
	    	
	    	if(bidaGf > 8000){
	    		gf1 = Lluvia(chi, yo.nextInt(30)+10, balas1);
	    		
	    	}else if(bidaGf > 6000 && bidaGf < 8000){
	    		gf1 = Lluvia(chi, yo.nextInt(50)+10, balas1);
	    		gf2 = Lluvia(chi, yo.nextInt(50)+20, balas2);
	    	}else if(bidaGf > 4000 && bidaGf < 6000){
	    		gf1 = Lluvia(chi, yo.nextInt(30)+10, balas1);
	    		gf2 = Lluvia(chi, yo.nextInt(30)+20, balas2);	    		
	    		gf3 = Lluvia(chi, yo.nextInt(30)+20, balas3);
	    		rotacion[0] = 0.01;
	    		rotacion[0] = 0.01;
	    	}else if(bidaGf > 2000 && bidaGf < 4000){
	    		gf1 = Lluvia(chi, yo.nextInt(20)+10, balas1);
	    		gf2 = Lluvia(chi, yo.nextInt(30)+20, balas2);	    		
	    		gf3 = Lluvia(chi, yo.nextInt(20)+20, balas3);	    		
	    		gf4 = Lluvia(chi, yo.nextInt(20)+30, balas4);
	    		rotacion[0] = 0.002;
	    		rotacion[1] = 0.001;
	    	}else if(bidaGf < 2000){
	    		gf1 = Lluvia(chi, yo.nextInt(20)+10, balas1);
	    		gf2 = Lluvia(chi, yo.nextInt(30)+20, balas2);	    		
	    		gf3 = Lluvia(chi, yo.nextInt(20)+20, balas3);	    		
	    		gf4 = Lluvia(chi, yo.nextInt(20)+30, balas4);	    		
	    		gf5 = Lluvia(chi, yo.nextInt(20)+50, balas5);
	    		rotacion[0] = 0.002;
	    		rotacion[1] = 0.001;
	    	}
    		
	    	System.out.println(bidaGf);
	    	que = true;
	    }
	    bueno++;
	    malo++;
	    
	    if(golp >= 0){
	    	coli= new ImageIcon(getClass().getResource("/resources/img/ImpactoN.gif"));
	    	exp= new ImageIcon(getClass().getResource("/resources/img/Impacto.gif"));
	    	death= new ImageIcon(getClass().getResource("/resources/img/Impacto.gif"));
	    	golp--;	    	
	    	g.drawImage(coli.getImage(), nave.getPosX()+7, nave.getPosY(), 80, 80, null);
	    	g.drawImage(exp.getImage(), nave.getPosX()+15, nave.getPosY()+19, 50, 50, null);	    
	    	g.drawImage(exp.getImage(), nave.getPosX()+10, nave.getPosY()+12, 50, 50, null);	    
	    	g.drawImage(exp.getImage(), nave.getPosX()+17, nave.getPosY()-20, 50, 50, null);	    
	    	if(coli != null){
		    	bidaz--;
		    	if(bidaz < 99){
		    		g.drawImage(death.getImage(), nave.getPosX()-150, nave.getPosY()-150, 400, 400, null);
		    		if(bidaz < 0){
		    			Moricion();		    			
		    		}
		    	}
		    }
	    }
	    
	    g.setColor(Color.GREEN);
	    g.fillRect(getCX(), getCY(), bidaGf/30, 30);
	    g.fillRect(nave.getPosX(), nave.getPosY()-30,bidaz/7, 10);
	    if(bidaGf <= 0){
			GanarWinAcomLolograste();
		}
	}

	public void map() {
		flmoves.put(MOVE.UP, false);
		flmoves.put(MOVE.DOWN, false);
		flmoves.put(MOVE.LEFT, false);
		flmoves.put(MOVE.RIGHT, false);
		//Este mapeo determinan que movimientos estan ocupados o desocupados
		flMOVES.put(SPECIALMOVE.VERT, false);
		flMOVES.put(SPECIALMOVE.RUSH, false);
	}
	public boolean hayMovLibres() {
		for(Entry<SPECIALMOVE, Boolean> entry : flMOVES.entrySet()) {
			if(entry.getValue()) {
				return false;
			}
		}
		return true;
	}
	public void moverVerticalmente(int minY, int maxY, int step) {
		if(flMOVES.get(SPECIALMOVE.VERT)==true) { //Si el movimiento no esta ocupado
			if(getCY()<=minY) {
				flmoves.put(MOVE.UP, false);
				flmoves.put(MOVE.DOWN, true);
			}else if(getCY()>=maxY) {
				flmoves.put(MOVE.UP, true);
				flmoves.put(MOVE.DOWN, false);
			}
			if(flmoves.get(MOVE.UP)) {
				setPosY(getPosY()-step);
			}
			if(flmoves.get(MOVE.DOWN)){
				setPosY(getPosY()+step);
			}
			counterSMOVE1++;
		}
		if(counterSMOVE1==maxTicks1) {
			flMOVES.put(SPECIALMOVE.VERT, false);
			maxTicks1=1000+rd0.nextInt(rand0);
			counterSMOVE1=0;
		}
	}
	public void Embestir(int XBase, int bottomX, int distanceMax, int step) {
		if(flMOVES.get(SPECIALMOVE.RUSH)==true) { //Si el movimiento no esta ocupado
			//Prepara la embestida
			flmoves.put(MOVE.RIGHT, true);
			if(getCX()>=bottomX) {
				if(Embestida==false) {
					flmoves.put(MOVE.LEFT, true);
					flmoves.put(MOVE.RIGHT, false);
				}
			}else if(getPosX()<=XBase-distanceMax) {
				flmoves.put(MOVE.LEFT, false);
				flmoves.put(MOVE.RIGHT, true);
				Embestida=true;
			}
			if(getPosX()>=XBase&&Embestida==true) {
				flmoves.put(MOVE.LEFT, false);
				flmoves.put(MOVE.RIGHT, false);
				setPosX(XBase);
				flMOVES.put(SPECIALMOVE.RUSH, false);
				Embestida=false;
			}
			if(Embestida==false&&flmoves.get(MOVE.RIGHT)) {
				setPosX(getPosX()+step);
			}else if(Embestida==true&&flmoves.get(MOVE.RIGHT)) {
				setPosX(getPosX()+step*5);
			}
			if(flmoves.get(MOVE.LEFT)) {
				setPosX(getPosX()-step*8);
			}
		}
	}
	
	
	public void Movidas1(Graphics g, Nave nave, Gf i, int velo, double rotacion) {
	    int naveRadius = nave.getAlto() / 4; 
	    
	    
	    i.setRadius(i.getRadius() + velo);  
	    
	   
	    double angle = i.getAngle() + rotacion; 
	    i.setAngle(angle); 

	   
	    int x = (int) (posActX + 150 + i.getRadius() * Math.cos(angle));
	    int y = (int) (posActY + 160 + i.getRadius() * Math.sin(angle));
	    
	    i.setX(x);
	    i.setY(y);
	    
	    g.drawImage(i.getImagen().getImage(), i.getX(), i.getY(), 20, 20, null);
	    
	    Trayectoria(g, nave, i, naveRadius);
	}

	public void Movidas2(Graphics g, Nave nave, Gf i, int velo, double rotationSpeed) {
	    int naveRadius = nave.getAlto() / 4; 
	    
	    
	    i.setRadius(i.getRadius() + velo);  
	    
	    
	    double angle = i.getAngle() + rotationSpeed; 
	    i.setAngle(angle);

	   
	    int x = (int) (posActX + 150 + i.getRadius() * Math.cos(angle));
	    int y = (int) (posActY + 300 + i.getRadius() * Math.sin(angle));
	    
	    i.setX(x);
	    i.setY(y);
	    
	    g.drawImage(i.getImagen().getImage(), i.getX(), i.getY(), 20, 20, null);
	    
	    Trayectoria(g, nave, i, naveRadius);
	}

	public void Movidas3(Graphics g, Nave nave, Gf i, int velo, double rotationSpeed) {
	    int naveRadius = nave.getAlto() / 4; 
	    
	    i.setRadius(i.getRadius() + velo);  
	    
	    double angle = i.getAngle() + rotationSpeed; 
	    i.setAngle(angle); 

	    int x = (int) (posActX + 150 + i.getRadius() * Math.cos(angle));
	    int y = (int) (posActY - 50 + i.getRadius() * Math.sin(angle));
	    
	    i.setX(x);
	    i.setY(y);
	    
	    g.drawImage(i.getImagen().getImage(), i.getX(), i.getY(), 20, 20, null);
	    
	    Trayectoria(g, nave, i, naveRadius);
	}

	public ArrayList<Gf> Lluvia(int paso, int canti, ImageIcon balas) {
	    ArrayList<Gf> gf = new ArrayList<Gf>();
	    for (int i = 0; i < canti; i += paso) {
	        double angle = 2 * Math.PI * i / canti;
	        int radius = 50; 
	        int x = (int) (getCX() + radius * Math.cos(angle));
	        int y = (int) (getCY() + radius * Math.sin(angle));
	        Gf bullet = new Gf(x, y, balas);
	        bullet.setAngle(angle); 
	        bullet.setRadius(radius);
	        gf.add(bullet);
	    }

	    posActX = getCX();
	    posActY = getCY();

	    return gf;
	}

	public void Disapari(Graphics g, ImageIcon desapari, ArrayList <Gf> gf){
		for (Gf j : gf) {
			g.drawImage(desapari.getImage(), j.getX()-10, j.getY()-10, 50, 50, null);
		}
	}
	
	public void Trayectoria(Graphics g, Nave nave, Gf i, int naveRadius) {
		int bulletCenterX = i.getX() + 10;
		int bulletCenterY = i.getY() + 10; 
		
		int gfCenterX = getPosX();
		int gfCenterY = getPosY(); 
		
		double distance = Math.sqrt(Math.pow(nave.getPosX() + naveRadius - bulletCenterX, 2) + 
				Math.pow(nave.getPosY() + naveRadius - bulletCenterY, 2));
		double gfdistance = Math.sqrt(Math.pow(nave.getPosX() + naveRadius - gfCenterX, 2) + 
				Math.pow(nave.getPosY() + naveRadius - gfCenterY, 2));
		
		if (distance <= (naveRadius + 10)) {
			if(golp <= 0){
				
	    		nave.setStuneao(true); 
	    		nave.setStunDuracion(50);
	    		golp += 100;
	    	}
			
		}
		
		for (int k = 0; k < nave.proyectiles.size(); k++) {
		    Proyectil j = nave.proyectiles.get(k);

		    // Check for collision with the boss
		    if (j.getX() < getPosX() + 100 + getAncho() && j.getX() + getAncho() > getPosX() + 100 &&
		        j.getY() < getPosY() - 250 + getAlto() && j.getY() + getAlto() > getPosY() + 250) {
		        
		        inmu = 1;
		        
		        // Impact and remove the missile
		        explo= new ImageIcon(getClass().getResource("/resources/img/Bala5.png"));
		        Impacto(g, explo);
		        
		        misilX = j.getX();
		        misilY = j.getY();
		        impac = true;
		        buenoMisil = 0;
		        nave.proyectiles.remove(k);
		        k--;  // Adjust the index after removal to avoid skipping elements
		    }
		}

		
	    if (nave.getPosX() < getPosX()+100 + getAncho() && nave.getPosX() + getAncho() > getPosX()+100 &&
	        nave.getPosY() < getPosY()-250 + getAlto() && nave.getPosY() + getAlto() > getPosY()+250) {
	    	if(golp <= 0){
	    		nave.setStuneao(true); 
	    		nave.setStunDuracion(50);
	    		golp += 100;
	    	}
	    }
	}
	
	public void Impacto(Graphics g, ImageIcon coli){
		if(inmu > 0){
			bidaGf -= 100;
			inmu--;
			
		}
		g.drawImage(coli.getImage(), misilX, misilY, 35, 35, null);
	}
	
	public void GanarWinAcomLolograste(){
		gameFrame.stopMusic();
        // Mostrar la pantalla de muerte
        gameFrame.mostrarWin();
	}
	
	public void Moricion(){
		// Detener la música del GameFrame
        gameFrame.stopMusic();
        // Mostrar la pantalla de muerte
        gameFrame.mostrarMuerte();
        
	}
}