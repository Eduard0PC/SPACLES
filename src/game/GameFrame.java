package game;

import java.awt.EventQueue;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JFrame;
import javax.swing.border.EmptyBorder;

public class GameFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private GamePanel gamePanel;
	private Clip clip; 
	 private FinalBoss finalBoss; // Referencia a FinalBoss
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GameFrame frame = new GameFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GameFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 680);
		setLocation(100, 50); // Mueve la ventana un poco más arriba 
		
	     // Reproducir música de fondo
        playMusic("/resources/media/TheGame.wav");
        
		gamePanel = new GamePanel(this);
		gamePanel.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(gamePanel);
		
		// Crear instancia de FinalBoss y pasar este GameFrame
        finalBoss = new FinalBoss(100, 100, 50, 50, this); // Pasamos el GameFrame
	}
    private void playMusic(String resourcePath) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResourceAsStream(resourcePath));
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // Para reproducir en loop
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();  // Detener la música
        }
    }
    
    //Metodo para mostrar pantalla de win
    public void mostrarWin() {
        win winScreen = new win();
        winScreen.setVisible(true);
        this.dispose(); // Cerrar el GameFrame actual
    }
    // Método para mostrar la pantalla de Muerte
    public void mostrarMuerte() {
        muerte muerteScreen = new muerte();
        muerteScreen.setVisible(true);
        this.dispose(); // Cerrar el GameFrame actual
    }
}
