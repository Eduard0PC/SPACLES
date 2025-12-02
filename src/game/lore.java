package game;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class lore extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
    private Clip clip; 
    
    private JLabel lblLore; // JLabel para el texto que se moverá
    private int yPos; // Posición vertical del texto
    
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
	public lore(Clip clip) {
		
		this.clip = clip;  // RSeferencia del clip
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 680);
        setLocation(100, 50); // Mueve la ventana un poco más arriba 
        setResizable(false);
        
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
        JButton btnStart = new JButton("¡Comienza la batalla!");
        btnStart.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
	        		if (clip != null && clip.isRunning()) {
	        			clip.stop();
	        		}
        		GameFrame gf = new GameFrame();
        		gf.setVisible(true);
        		setVisible(false);
        	}
        });
        btnStart.setForeground(new Color(0, 64, 0));
        btnStart.setBackground(new Color(255, 255, 255));
        btnStart.setFont(new Font("OCR A Extended", Font.PLAIN, 38));
        btnStart.setBounds(180, 553, 528, 61);
        contentPane.add(btnStart);
        
        // Crear el JLabel con el texto que se moverá hacia arriba
        lblLore = new JLabel(
        	    "<html><div style='text-align: center; color: white;'>"
        	    + "Cuenta la leyenda... que en lo más profundo de la eternidad "
        	    + "donde la luz y el tiempo no se atreven a llegar, se dio surgimiento "
        	    + "a una bestia ancestral. Más antigua que el gran antes, "
        	    + "más feroz que la misma muerte, "
        	    + "destinada a consumir todo lo que osara "
        	    + "interponerse a su paso. <br> "
        	    + "La humanidad creía que eran solo leyendas... "
        	    + "<br>"
        	    + "<br>"
        	    + "<br>"
        	    + "<br>"
        	    + "<br>"
        	    + "<br>"
        	    + "<br>"
        	    + "<br>"
        	    + "O al menos hasta que la vieron sobre sus cabezas..."
        	    + "</div></html>");
        	lblLore.setFont(new Font("Serif", Font.BOLD, 38)); // Ajusta el tamaño de la fuente si es necesario
        	lblLore.setBounds(116, 700, 690, 1500); // Ajusta la altura para incluir todo el texto
        	contentPane.add(lblLore);

        	// Inicializar la posición vertical del texto (fuera de la pantalla)
        	yPos = 400;

        	// Timer para mover el texto hacia arriba
        	Timer timer = new Timer(30, new ActionListener() {
        	    @Override
        	    public void actionPerformed(ActionEvent e) {
        	        yPos -= 1; // Aumentar la velocidad del desplazamiento
        	        lblLore.setLocation(lblLore.getX(), yPos);

        	        // Detener el timer si el texto sale completamente de la pantalla
        	        if (yPos + lblLore.getHeight() < 0) {
        	            ((Timer) e.getSource()).stop();
        	        }
        	    }
        	});
        	timer.start();
        
		JLabel lblFondo = new JLabel("New label");
		lblFondo.setIcon(new ImageIcon(lore.class.getResource("/resources/img/img/back.png")));
		lblFondo.setBounds(-10, 0, 894, 663);
		contentPane.add(lblFondo);
	}
    public void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }


}
