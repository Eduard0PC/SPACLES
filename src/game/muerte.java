package game;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class muerte extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
    private Clip clip; 
    private String[] mensajes = {
    		"Arriba soldado, esto no termina.",
    		"Despues de la tormenta, vendra la calma",
    		"La pizza con piña no es tan mala realmente",
    		"Tras un tiempo, aprendes a ignorar lo que los demás te dicen y confiar en ti mismo",
    		"La vida es como una caja de chocolates, nunca sabes lo que te va a tocar",
    		"No dejes que el miedo te impida hacer lo que debes hacer",
    		"La fuerza estará contigo, siempre",
    		"No son las habilidades lo que demuestra lo que somos, son nuestras decisiones",
    		"Todas las oportunidades marcan el transcurso de nuestra vida, incluso las que dejamos ir",
    		"La muerte nos sonríe a todos. Devolvámosle la sonrisa",
    		"¿Por qué caemos? Para aprender a levantarnos",
    		"Por muy dura que nos parezca la vida, mientras haya vida hay esperanza",
    		"Las grandes cosas tienen pequeños comienzos",
    		"La noche es más oscura justo antes del amanecer. Y os lo prometo, está a punto de amanecer",
    		"Si te enfocas en lo que pasaste, no podrás ver lo que te espera."
    	};
    
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					muerte frame = new muerte();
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
	public muerte() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 680);
		setLocation(100, 50); // Mueve la ventana un poco más arriba 
        setResizable(false);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

	    // Reproducir música de fondo
        playMusic("/resources/media/muerte-TheGame.wav");
        
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnAgain = new JButton("¡Vamos al lio!");
        btnAgain.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		stopMusic();
        		GameFrame gf = new GameFrame();
        		gf.setVisible(true);
        		setVisible(false);
        	}
        });
        btnAgain.setForeground(new Color(0, 64, 0));
        btnAgain.setBackground(new Color(255, 255, 255));
        btnAgain.setFont(new Font("OCR A Extended", Font.PLAIN, 46));
        btnAgain.setBounds(189, 379, 528, 61);
        contentPane.add(btnAgain);
        
		JLabel lblRemember = new JLabel("Recuerda: ");
		lblRemember.setHorizontalAlignment(SwingConstants.CENTER);
		lblRemember.setForeground(new Color(255, 255, 255));
		lblRemember.setFont(new Font("OCR A Extended", Font.PLAIN, 14));
		lblRemember.setBounds(308, 559, 262, 32);
		contentPane.add(lblRemember);
        
        Random random = new Random();
		String mensajeAleatorio = mensajes[random.nextInt(mensajes.length)];
		
		JLabel lblMensaje = new JLabel(mensajeAleatorio);
		lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
		lblMensaje.setForeground(new Color(255, 255, 255));
		lblMensaje.setFont(new Font("OCR A Extended", Font.PLAIN, 15));
		lblMensaje.setBounds(10, 569, 864, 61);
		contentPane.add(lblMensaje);
		
		JLabel lblFondo = new JLabel("New label");
		lblFondo.setIcon(new ImageIcon(muerte.class.getResource("/resources/img/img/muerte.png")));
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
