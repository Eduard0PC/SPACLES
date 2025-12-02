package game;

import java.awt.Component;
import java.awt.Graphics;
import javax.swing.ImageIcon;

public class Gf{
	private int x;
	private int y;
	private ImageIcon imagen;
	private double angle;
    private int radius; 
	
	public Gf(int x, int y, ImageIcon imagen) {
		this.x=x;
		this.y=y;
		this.imagen=imagen;
	    this.angle = 0;
        this.radius = 0; 

	}
	
	public ImageIcon getImagen(){
		return imagen;
	}
	
	public int getX(){
		return x;
	}
	
	public int getY(){
		return y;
	}
	
	public void setX(int x){
		this.x = x;
	}
	
	public void setY(int y){
		this.y = y;
	}
	
    public double getAngle() {
        return angle;
    }
    public void setAngle(double angle) {
        this.angle = angle;
    }

    public int getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }
	
	public void dibujarse(Component C, Graphics g) {
		this.imagen.paintIcon(C, g, this.x, this.y);
	}
}