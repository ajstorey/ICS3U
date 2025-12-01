//-----------------------------------------------------------//

// Final project

// Main.java
// Programmed By Aidan Storey from 06.05.17 - 06.18.17
// Password Generator Mega Man 2 Stlye
// Generates a password for Mega Man 2...
// based on E - tanks and bosses defeated

//-----------------------------------------------------------//

package finalproject;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import java.awt.SystemColor;

import javafx.embed.swing.JFXPanel;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Component;

public class Main
{

	private JFrame frmMegaMan;
	private MediaPlayer mediaPlayer;
	final JFXPanel fxPanel = new JFXPanel();
	
	private boolean playing = true;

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
					Main window = new Main();
					window.frmMegaMan.setVisible(true);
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
	
	public Main()
	{
		initialize();
		
		// initialize music playing
		
		String music = System.getProperty("user.dir") + "/src/resources/MegaMan 2 - Password Screen - Music.mp3";
		Media musicFile = new Media(new File(music).toURI().toString());
		mediaPlayer = new MediaPlayer(musicFile);
		mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
		mediaPlayer.play();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize()
	{
		
		// Build Main Frame
		
		frmMegaMan = new JFrame();
		frmMegaMan.setBackground(Color.WHITE);
		frmMegaMan.setFont(new Font("Showcard Gothic", Font.PLAIN, 12));
		frmMegaMan.setResizable(false);
		frmMegaMan.setTitle("Mega Man 2 Password Generator");
		frmMegaMan.setIconImage(Toolkit.getDefaultToolkit().getImage(Main.class.getResource("/resources/ico.jpeg")));
		frmMegaMan.getContentPane().setBackground(Color.BLACK);
		frmMegaMan.getContentPane().setLayout(null);
		
		// JLabels for red dots
		
		JLabel labeldot_a1 = new JLabel("");
		labeldot_a1.setVisible(false);
		
		// ComboBox for energy tank selection
		
		JComboBox<String> comboBox = new JComboBox<String>();
		comboBox.setBackground(SystemColor.textHighlight);
		
		comboBox.addItem("0");
		comboBox.addItem("1");
		comboBox.addItem("2");
		comboBox.addItem("3");
		comboBox.addItem("4");
		comboBox.setBounds(416, 366, 277, 22);
		
		frmMegaMan.getContentPane().add(comboBox);
		labeldot_a1.setHorizontalAlignment(SwingConstants.RIGHT);
		labeldot_a1.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_a1.setBounds(113, 151, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_a1);
		
		JLabel labeldot_c1 = new JLabel("");
		labeldot_c1.setVisible(false);
		labeldot_c1.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_c1.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_c1.setBounds(113, 235, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_c1);
		
		JLabel labeldot_d1 = new JLabel("");
		labeldot_d1.setVisible(false);
		labeldot_d1.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_d1.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_d1.setBounds(113, 277, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_d1);
		
		JLabel labeldot_e1 = new JLabel("");
		labeldot_e1.setVisible(false);
		labeldot_e1.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_e1.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_e1.setBounds(113, 319, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_e1);
		
		JLabel labeldot_a2 = new JLabel("");
		labeldot_a2.setVisible(false);
		labeldot_a2.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_a2.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_a2.setBounds(155, 151, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_a2);
		
		JLabel labeldot_b2 = new JLabel("");
		labeldot_b2.setVisible(false);
		labeldot_b2.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_b2.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_b2.setBounds(155, 194, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_b2);
		
		JLabel labeldot_c2 = new JLabel("");
		labeldot_c2.setVisible(false);
		labeldot_c2.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_c2.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_c2.setBounds(155, 235, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_c2);
		
		JLabel labeldot_d2 = new JLabel("");
		labeldot_d2.setVisible(false);
		labeldot_d2.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_d2.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_d2.setBounds(155, 277, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_d2);
		
		JLabel labeldot_e2 = new JLabel("");
		labeldot_e2.setVisible(false);
		labeldot_e2.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_e2.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_e2.setBounds(155, 319, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_e2);
		
		JLabel labeldot_a3 = new JLabel("");
		labeldot_a3.setVisible(false);
		labeldot_a3.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_a3.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_a3.setBounds(197, 152, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_a3);
		
		JLabel labeldot_b3 = new JLabel("");
		labeldot_b3.setVisible(false);
		labeldot_b3.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_b3.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_b3.setBounds(197, 195, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_b3);
		
		JLabel labeldot_c3 = new JLabel("");
		labeldot_c3.setVisible(false);
		labeldot_c3.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_c3.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_c3.setBounds(197, 236, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_c3);
		
		JLabel labeldot_d3 = new JLabel("");
		labeldot_d3.setVisible(false);
		labeldot_d3.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_d3.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_d3.setBounds(197, 277, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_d3);
		
		JLabel labeldot_e3 = new JLabel("");
		labeldot_e3.setVisible(false);
		labeldot_e3.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_e3.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_e3.setBounds(197, 319, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_e3);
		
		JLabel labeldot_a4 = new JLabel("");
		labeldot_a4.setVisible(false);
		labeldot_a4.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_a4.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_a4.setBounds(239, 152, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_a4);
		
		JLabel labeldot_b4 = new JLabel("");
		labeldot_b4.setVisible(false);
		labeldot_b4.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_b4.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_b4.setBounds(239, 194, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_b4);
		
		JLabel labeldot_c4 = new JLabel("");
		labeldot_c4.setVisible(false);
		labeldot_c4.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_c4.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_c4.setBounds(239, 235, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_c4);
		
		JLabel labeldot_d4 = new JLabel("");
		labeldot_d4.setVisible(false);
		labeldot_d4.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_d4.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_d4.setBounds(239, 276, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_d4);
		
		JLabel labeldot_e4 = new JLabel("");
		labeldot_e4.setVisible(false);
		labeldot_e4.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_e4.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_e4.setBounds(239, 318, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_e4);
		
		JLabel labeldot_a5 = new JLabel("");
		labeldot_a5.setVisible(false);
		labeldot_a5.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_a5.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_a5.setBounds(281, 151, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_a5);
		
		JLabel labeldot_b5 = new JLabel("");
		labeldot_b5.setVisible(false);
		labeldot_b5.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_b5.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_b5.setBounds(281, 194, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_b5);
		
		JLabel labeldot_c5 = new JLabel("");
		labeldot_c5.setVisible(false);
		labeldot_c5.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_c5.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_c5.setBounds(281, 235, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_c5);
		
		JLabel labeldot_d5 = new JLabel("");
		labeldot_d5.setVisible(false);
		labeldot_d5.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_d5.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_d5.setBounds(281, 276, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_d5);
		
		JLabel labeldot_e5 = new JLabel("");
		labeldot_e5.setVisible(false);
		labeldot_e5.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_e5.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_e5.setBounds(281, 318, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_e5);
		
		JLabel labeldot_b1 = new JLabel("");
		labeldot_b1.setVisible(false);
		labeldot_b1.setHorizontalAlignment(SwingConstants.CENTER);
		labeldot_b1.setIcon(new ImageIcon(Main.class.getResource("/resources/red_dot.png")));
		labeldot_b1.setBounds(113, 193, 31, 31);
		frmMegaMan.getContentPane().add(labeldot_b1);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(Main.class.getResource("/resources/400.png")));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 11, 410, 450);
		frmMegaMan.getContentPane().add(lblNewLabel);
		
		// JCheckBoxes for boss selection
		
		JCheckBox chckbxAirMan = new JCheckBox("Air Man / Air Shooter and Item 2");
		chckbxAirMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxAirMan.setBackground(SystemColor.textHighlight);
		chckbxAirMan.setBounds(416, 39, 277, 23);
		frmMegaMan.getContentPane().add(chckbxAirMan);
		
		JCheckBox chckbxBubbleMan = new JCheckBox("Bubble Man / Bubble Lead");
		chckbxBubbleMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxBubbleMan.setBackground(SystemColor.textHighlight);
		chckbxBubbleMan.setBounds(416, 80, 277, 23);
		frmMegaMan.getContentPane().add(chckbxBubbleMan);
		
		JCheckBox chckbxCrashMan = new JCheckBox("Crash Man / Crash Bomber");
		chckbxCrashMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxCrashMan.setBackground(SystemColor.textHighlight);
		chckbxCrashMan.setBounds(416, 121, 277, 23);
		frmMegaMan.getContentPane().add(chckbxCrashMan);
		
		JCheckBox chckbxFlashMan = new JCheckBox("Flash Man / Time Stopper and Item 3");
		chckbxFlashMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxFlashMan.setBackground(SystemColor.textHighlight);
		chckbxFlashMan.setBounds(416, 162, 277, 23);
		frmMegaMan.getContentPane().add(chckbxFlashMan);
		
		JCheckBox chckbxHeatMan = new JCheckBox("Heat Man / Atomic Fire and Item 1");
		chckbxHeatMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxHeatMan.setBackground(SystemColor.textHighlight);
		chckbxHeatMan.setBounds(416, 244, 277, 23);
		frmMegaMan.getContentPane().add(chckbxHeatMan);
		
		JCheckBox chckbxMetalMan = new JCheckBox("Metal Man / Metal Blade");
		chckbxMetalMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxMetalMan.setBackground(SystemColor.textHighlight);
		chckbxMetalMan.setBounds(416, 203, 277, 23);
		frmMegaMan.getContentPane().add(chckbxMetalMan);
		
		JCheckBox chckbxQuickMan = new JCheckBox("Quick Man / Quick Boomerang");
		chckbxQuickMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxQuickMan.setBackground(SystemColor.textHighlight);
		chckbxQuickMan.setBounds(416, 285, 277, 23);
		frmMegaMan.getContentPane().add(chckbxQuickMan);
		
		JCheckBox chckbxWoodMan = new JCheckBox("Wood Man / Leaf Shield");
		chckbxWoodMan.setFont(new Font("Monospaced", Font.PLAIN, 12));
		chckbxWoodMan.setBackground(SystemColor.textHighlight);
		chckbxWoodMan.setBounds(416, 326, 277, 23);
		frmMegaMan.getContentPane().add(chckbxWoodMan);
		
		JLabel label = new JLabel("");
		label.setHorizontalAlignment(SwingConstants.CENTER);
		label.setIcon(new ImageIcon(Main.class.getResource("/resources/tank (1).png")));
		label.setBounds(720, 352, 46, 50);
		
		// music toggle
		
		JButton btnToggleMusic = new JButton("");
		btnToggleMusic.setIcon(new ImageIcon(Main.class.getResource("/resources/note.png")));
		btnToggleMusic.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e) 
			{				
				if (playing)
				{
					mediaPlayer.stop();
					playing = false;
				}
				
				else
				{
					mediaPlayer.play();
					playing = true;					
				}		
			}
			
		});
		btnToggleMusic.setBounds(734, 11, 50, 50);
		
		JButton btnGenerate = new JButton("Generate");
		btnGenerate.setBackground(SystemColor.textHighlight);
		btnGenerate.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnGenerate.setFont(new Font("Monospaced", Font.BOLD, 12));
		btnGenerate.addActionListener(new ActionListener() 
		{
			
			public void actionPerformed(ActionEvent arg0) 
			{
				// get combobox option for energy tanks
				
				String s = comboBox.getSelectedItem().toString();
				
				
				// play sound effect when generate is pressed
				
				 String music = System.getProperty("user.dir") + "/src/resources/Mega Man 2 SFX (20).wav";
				 Media musicFile = new Media(new File(music).toURI().toString());
				 MediaPlayer mediaPlayer2 = new MediaPlayer(musicFile);
				 mediaPlayer2.play();
				
				
				// boolean for each check option
				
				
				boolean s1 = chckbxAirMan.isSelected();
				boolean s2 = chckbxBubbleMan.isSelected();
				boolean s3 = chckbxCrashMan.isSelected();
				boolean s4 = chckbxFlashMan.isSelected();
				boolean s5 = chckbxHeatMan.isSelected();
				boolean s6 = chckbxMetalMan.isSelected();
				boolean s7 = chckbxQuickMan.isSelected();
				boolean s8 = chckbxWoodMan.isSelected();
				
				
				// reset all red dots' visibility to false
				
				
				labeldot_a1.setVisible(false);
				labeldot_a2.setVisible(false);
				labeldot_a3.setVisible(false);
				labeldot_a4.setVisible(false);
				labeldot_a5.setVisible(false);
				
				labeldot_b1.setVisible(false);
				labeldot_b2.setVisible(false);
				labeldot_b3.setVisible(false);
				labeldot_b4.setVisible(false);
				labeldot_b5.setVisible(false);
				
				labeldot_c1.setVisible(false);
				labeldot_c2.setVisible(false);
				labeldot_c3.setVisible(false);
				labeldot_c4.setVisible(false);
				labeldot_c5.setVisible(false);
				
				labeldot_d1.setVisible(false);
				labeldot_d2.setVisible(false);
				labeldot_d3.setVisible(false);
				labeldot_d4.setVisible(false);
				labeldot_d5.setVisible(false);
				
				labeldot_e1.setVisible(false);
				labeldot_e2.setVisible(false);
				labeldot_e3.setVisible(false);
				labeldot_e4.setVisible(false);
				labeldot_e5.setVisible(false);
				
				
				// logic for A - row energy tank selection from combobox
				
				
				if (s.equals("0"))
					labeldot_a1.setVisible(true);
				else
					labeldot_a1.setVisible(false);
				
				if (s.equals("1"))
					labeldot_a2.setVisible(true);
				else
					labeldot_a2.setVisible(false);
				
				if (s.equals("2"))
					labeldot_a3.setVisible(true);
				else
					labeldot_a3.setVisible(false);
				
				if (s.equals("3"))
					labeldot_a4.setVisible(true);
				else
					labeldot_a4.setVisible(false);
				
				if (s.equals("4"))
					labeldot_a5.setVisible(true);
				else
					labeldot_a5.setVisible(false);
				
				
				// logic breakdown
				// separated by each boolean
				
				
				if ((s1) && (s.equals("0")))
					labeldot_e3.setVisible(true);
				
				if (!(s1) && (s.equals("0")))
					labeldot_d2.setVisible(true);
				
				if ((s1) && (s.equals("1")))
					labeldot_e4.setVisible(true);
				
				if (!(s1) && (s.equals("1")))
					labeldot_d3.setVisible(true);
				
				if ((s1) && (s.equals("2")))
					labeldot_e5.setVisible(true);
				
				if (!(s1) && (s.equals("2")))
					labeldot_d4.setVisible(true);
				
				if ((s1) && (s.equals("3")))
					labeldot_b1.setVisible(true);
				
				if (!(s1) && (s.equals("3")))
					labeldot_d5.setVisible(true);
				
				if ((s1) && (s.equals("4")))
					labeldot_b2.setVisible(true);
				
				if (!(s1) && (s.equals("4")))
					labeldot_e1.setVisible(true);
				
				
				//
				
				
				if ((s2) && (s.equals("0")))
					labeldot_d1.setVisible(true);
				
				if (!(s2) && (s.equals("0")))
					labeldot_c3.setVisible(true);
				
				if ((s2) && (s.equals("1")))
					labeldot_d2.setVisible(true);
				
				if (!(s2) && (s.equals("1")))
					labeldot_c4.setVisible(true);
				
				if ((s2) && (s.equals("2")))
					labeldot_d3.setVisible(true);
				
				if (!(s2) && (s.equals("2")))
					labeldot_c5.setVisible(true);
				
				if ((s2) && (s.equals("3")))
					labeldot_d4.setVisible(true);
				
				if (!(s2) && (s.equals("3")))
					labeldot_d1.setVisible(true);
				
				if ((s2) && (s.equals("4")))
					labeldot_d5.setVisible(true);
				
				if (!(s2) && (s.equals("4")))
					labeldot_d2.setVisible(true);
				
				
				//
				
				
				if ((s3) && (s.equals("0")))
					labeldot_c5.setVisible(true);
				
				if (!(s3) && (s.equals("0")))
					labeldot_e2.setVisible(true);
				
				if ((s3) && (s.equals("1")))
					labeldot_d1.setVisible(true);
				
				if (!(s3) && (s.equals("1")))
					labeldot_e3.setVisible(true);
				
				if ((s3) && (s.equals("2")))
					labeldot_d2.setVisible(true);
				
				if (!(s3) && (s.equals("2")))
					labeldot_e4.setVisible(true);
				
				if ((s3) && (s.equals("3")))
					labeldot_d3.setVisible(true);
				
				if (!(s3) && (s.equals("3")))
					labeldot_e5.setVisible(true);
				
				if ((s3) && (s.equals("4")))
					labeldot_d4.setVisible(true);
				
				if (!(s3) && (s.equals("4")))
					labeldot_b1.setVisible(true);
				
				
				//
				
				
				
				if ((s4) && (s.equals("0")))
					labeldot_c1.setVisible(true);
				
				if (!(s4) && (s.equals("0")))
					labeldot_e4.setVisible(true);
				
				if ((s4) && (s.equals("1")))
					labeldot_c2.setVisible(true);
				
				if (!(s4) && (s.equals("1")))
					labeldot_e5.setVisible(true);
				
				if ((s4) && (s.equals("2")))
					labeldot_c3.setVisible(true);
				
				if (!(s4) && (s.equals("2")))
					labeldot_b1.setVisible(true);
				
				if ((s4) && (s.equals("3")))
					labeldot_c4.setVisible(true);
				
				if (!(s4) && (s.equals("3")))
					labeldot_b2.setVisible(true);
				
				if ((s4) && (s.equals("4")))
					labeldot_c5.setVisible(true);
				
				if (!(s4) && (s.equals("4")))
					labeldot_b3.setVisible(true);	
				
				
				//
				
				
				if ((s5) && (s.equals("0")))
					labeldot_b2.setVisible(true);
				
				if (!(s5) && (s.equals("0")))
					labeldot_d5.setVisible(true);
				
				if ((s5) && (s.equals("1")))
					labeldot_b3.setVisible(true);
				
				if (!(s5) && (s.equals("1")))
					labeldot_e1.setVisible(true);
				
				if ((s5) && (s.equals("2")))
					labeldot_b4.setVisible(true);
				
				if (!(s5) && (s.equals("2")))
					labeldot_e2.setVisible(true);
				
				if ((s5) && (s.equals("3")))
					labeldot_b5.setVisible(true);
				
				if (!(s5) && (s.equals("3")))
					labeldot_e3.setVisible(true);
				
				if ((s5) && (s.equals("4")))
					labeldot_c1.setVisible(true);
				
				if (!(s5) && (s.equals("4")))
					labeldot_e4.setVisible(true);
				
				
				//
				
				
				if ((s6) && (s.equals("0")))
					labeldot_e5.setVisible(true);
				
				if (!(s6) && (s.equals("0")))
					labeldot_e1.setVisible(true);
				
				if ((s6) && (s.equals("1")))
					labeldot_b1.setVisible(true);
				
				if (!(s6) && (s.equals("1")))
					labeldot_e2.setVisible(true);
				
				if ((s6) && (s.equals("2")))
					labeldot_b2.setVisible(true);
				
				if (!(s6) && (s.equals("2")))
					labeldot_e3.setVisible(true);
				
				if ((s6) && (s.equals("3")))
					labeldot_b3.setVisible(true);
				
				if (!(s6) && (s.equals("3")))
					labeldot_e4.setVisible(true);
				
				if ((s6) && (s.equals("4")))
					labeldot_b4.setVisible(true);
				
				if (!(s6) && (s.equals("4")))
					labeldot_e5.setVisible(true);
				
				
				//
				
				
				if ((s7) && (s.equals("0")))
					labeldot_b4.setVisible(true);
				
				if (!(s7) && (s.equals("0")))
					labeldot_c4.setVisible(true);
				
				if ((s7) && (s.equals("1")))
					labeldot_b5.setVisible(true);
				
				if (!(s7) && (s.equals("1")))
					labeldot_c5.setVisible(true);
				
				if ((s7) && (s.equals("2")))
					labeldot_c1.setVisible(true);
				
				if (!(s7) && (s.equals("2")))
					labeldot_d1.setVisible(true);
				
				if ((s7) && (s.equals("3")))
					labeldot_c2.setVisible(true);
				
				if (!(s7) && (s.equals("3")))
					labeldot_d2.setVisible(true);
				
				if ((s7) && (s.equals("4")))
					labeldot_c3.setVisible(true);
				
				if (!(s7) && (s.equals("4")))
					labeldot_d3.setVisible(true);
				
				
				//
				
				
				if ((s8) && (s.equals("0")))
					labeldot_d3.setVisible(true);
				
				if (!(s8) && (s.equals("0")))
					labeldot_b5.setVisible(true);
				
				if ((s8) && (s.equals("1")))
					labeldot_d4.setVisible(true);
				
				if (!(s8) && (s.equals("1")))
					labeldot_c1.setVisible(true);
				
				if ((s8) && (s.equals("2")))
					labeldot_d5.setVisible(true);
				
				if (!(s8) && (s.equals("2")))
					labeldot_c2.setVisible(true);
				
				if ((s8) && (s.equals("3")))
					labeldot_e1.setVisible(true);
				
				if (!(s8) && (s.equals("3")))
					labeldot_c3.setVisible(true);
				
				if ((s8) && (s.equals("4")))
					labeldot_e2.setVisible(true);
				
				if (!(s8) && (s.equals("4")))
					labeldot_c4.setVisible(true);
			}
		});
		
		btnGenerate.setBounds(416, 399, 277, 31);
		
		frmMegaMan.getContentPane().add(btnGenerate);
		frmMegaMan.getContentPane().add(btnToggleMusic);
		frmMegaMan.getContentPane().add(label);
		frmMegaMan.setBounds(100, 100, 800, 500);
		frmMegaMan.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
}
