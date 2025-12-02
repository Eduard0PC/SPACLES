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

public class menuu extends JFrame {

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
					menuu frame = new menuu();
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
	public menuu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 680);
        setLocation(100, 50); // Mueve la ventana un poco más arriba 
        setResizable(false);
        
     // Reproducir música de fondo
        playMusic("/resources/media/Menu-TheGame.wav");
        
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
        JButton btnStart = new JButton("START");
        btnStart.setBackground(new Color(255, 255, 255));
        btnStart.setForeground(new Color(0, 64, 0));
        btnStart.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
                
                lore lore = new lore(clip);  // Pasar el clip a lore
                lore.setVisible(true);
                setVisible(false);
        	}
        });
        btnStart.setFont(new Font("OCR A Extended", Font.PLAIN, 61));
        btnStart.setBounds(256, 403, 393, 61);
        contentPane.add(btnStart);
        
		JLabel lblFondo = new JLabel("New label");
		lblFondo.setIcon(new ImageIcon(menuu.class.getResource("/resources/img/img/menuBack.png")));
		lblFondo.setBounds(-10, 0, 894, 663);
		contentPane.add(lblFondo);
	}
    // Método para reproducir música de fondo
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

}
