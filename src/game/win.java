package game;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class win extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
    private Clip clip; 
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					win frame = new win();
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
	public win() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 680);
		setLocation(100, 50); // Mueve la ventana un poco más arriba 
        setResizable(false);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
	    // Reproducir música de fondo
        playMusic("/resources/media/win-TheGame.wav");

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnMeniu = new JButton("MENU");
        btnMeniu.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		stopMusic();
        		menuu menu = new menuu();
        		menu.setVisible(true);
        		setVisible(false);
        	}
        });
        btnMeniu.setForeground(new Color(0, 64, 0));
        btnMeniu.setBackground(new Color(255, 255, 255));
        btnMeniu.setFont(new Font("OCR A Extended", Font.PLAIN, 46));
        btnMeniu.setBounds(189, 379, 528, 61);
        contentPane.add(btnMeniu);
        
		
		JLabel lblFondo = new JLabel("New label");
		lblFondo.setIcon(new ImageIcon(win.class.getResource("/resources/img/img/victoria.png")));
		lblFondo.setBounds(0, 0, 884, 641);
		contentPane.add(lblFondo);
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
            clip.stop();
        }
    }
}
