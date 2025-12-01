package resources;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javafx.embed.swing.JFXPanel;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Toolkit;
import java.awt.Font;

public class Skeletons
{

	private JFrame frmImAfraidOf;
	
	private MediaPlayer mediaPlayer;
	final JFXPanel fxPanel = new JFXPanel();

	/**
	 * Launch the application.
	 */
	
	public static void main(String[] args)
	{
		try
		{
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		}
		
		catch (Exception e)
		{
			System.out.println("Couldn't set LookAndFeel to System.");
			System.exit(-1);
		}
		
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					Skeletons window = new Skeletons();
					window.frmImAfraidOf.setVisible(true);
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	
	public Skeletons()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize()
	{
		frmImAfraidOf = new JFrame();
		frmImAfraidOf.setFont(new Font("Snap ITC", Font.PLAIN, 12));
		frmImAfraidOf.setIconImage(Toolkit.getDefaultToolkit().getImage(Skeletons.class.getResource("/resources/images.jpg")));
		frmImAfraidOf.getContentPane().setBackground(Color.BLACK);
		frmImAfraidOf.setTitle("I`m Afraid of a Skeletons");
		frmImAfraidOf.setBounds(100, 100, 450, 300);
		frmImAfraidOf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmImAfraidOf.getContentPane().setLayout(null);
		frmImAfraidOf.setResizable(false);
		
		JButton btnPlay = new JButton("Play");
		btnPlay.setFont(new Font("Showcard Gothic", Font.PLAIN, 12));
		btnPlay.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				String music = System.getProperty("user.dir") + "/src/resources/Im afraid of a Skeletons (By David Boney).mp3";
				Media musicFile = new Media(new File(music).toURI().toString());
				mediaPlayer = new MediaPlayer(musicFile);
				mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
				mediaPlayer.play();
			}
			
		}
		
		);
		btnPlay.setBounds(284, 90, 91, 34);
		frmImAfraidOf.getContentPane().add(btnPlay);
		
		JButton btnStop = new JButton("Stop");
		btnStop.setFont(new Font("Showcard Gothic", Font.PLAIN, 12));
		btnStop.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				mediaPlayer.stop();
			}
		}
		
		);
		btnStop.setBounds(284, 135, 91, 34);
		frmImAfraidOf.getContentPane().add(btnStop);
		
		JLabel label = new JLabel("");
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setIcon(new ImageIcon(Skeletons.class.getResource("/resources/images.jpg")));
		label.setBounds(36, 64, 238, 123);
		frmImAfraidOf.getContentPane().add(label);
	}
}
