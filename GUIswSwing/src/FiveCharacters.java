import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Toolkit;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import java.awt.Color;

public class FiveCharacters
{

	private JFrame frmSixCharacters;
	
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
					FiveCharacters window = new FiveCharacters();
					window.frmSixCharacters.setVisible(true);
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
	
	public FiveCharacters()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	@SuppressWarnings("unchecked")
	private void initialize()
	{
		frmSixCharacters = new JFrame();
		frmSixCharacters.getContentPane().setBackground(Color.PINK);
		frmSixCharacters.setBackground(Color.PINK);
		frmSixCharacters.setIconImage(Toolkit.getDefaultToolkit().getImage(FiveCharacters.class.getResource("/resources/pinkie.ico")));
		frmSixCharacters.setTitle("Six Characters");
		frmSixCharacters.setBounds(100, 100, 450, 353);
		frmSixCharacters.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSixCharacters.getContentPane().setLayout(null);
		frmSixCharacters.setResizable(false);
		
		@SuppressWarnings("rawtypes")
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		comboBox.setBounds(10, 11, 125, 20);
		frmSixCharacters.getContentPane().add(comboBox);
		
		comboBox.addItem("Twilight Sparkle");
		comboBox.addItem("Rainbow Dash");
		comboBox.addItem("Fluttershy");
		comboBox.addItem("Pinkie Pie");
		comboBox.addItem("Rarity");
		comboBox.addItem("Applejack");
		
		JLabel label1 = new JLabel("");
		label1.setHorizontalAlignment(SwingConstants.CENTER);
		label1.setVisible(false);
		label1.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/twilight.png")));
		label1.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label1);
		
		JLabel label5 = new JLabel("");
		label5.setVisible(false);
		
		JLabel label6 = new JLabel("");
		label6.setVisible(false);
		label6.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/Applejack.png")));
		label6.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label6);
		label5.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/tumblr_mqbj9zVFxj1qi3fato4_400.png")));
		label5.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label5);
		
		JLabel label3 = new JLabel("");
		label3.setVisible(false);
		label3.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/Fluttershy.png")));
		label3.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label3);
		
		JLabel label2 = new JLabel("");
		label2.setVisible(false);
		label2.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/Rainbowdash.png")));
		label2.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label2);
		
		JLabel label4 = new JLabel("");
		label4.setVisible(false);
		label4.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/Pinkie.png")));
		label4.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label4);
		
		JLabel label7 = new JLabel("Waiting...");
		label7.setHorizontalAlignment(SwingConstants.CENTER);
		label7.setFont(new Font("Tahoma", Font.PLAIN, 16));
		label7.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(label7);
		
		JButton button = new JButton("Press");
		button.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) 
			{
				String s = comboBox.getSelectedItem().toString();
				
				label7.setVisible(false);
				
				if (s.equals("Twilight Sparkle"))
				{
					label1.setVisible(true);
					label2.setVisible(false);
					label3.setVisible(false);
					label4.setVisible(false);
					label5.setVisible(false);
					label6.setVisible(false);
						
				}
				
				if (s.equals("Rainbow Dash"))
				{
					label2.setVisible(true);
					label1.setVisible(false);
					label3.setVisible(false);
					label4.setVisible(false);
					label5.setVisible(false);
					label6.setVisible(false);
						
				}
				
				if (s.equals("Fluttershy"))
				{
					label3.setVisible(true);
					label2.setVisible(false);
					label1.setVisible(false);
					label4.setVisible(false);
					label5.setVisible(false);
					label6.setVisible(false);
						
				}
				
				if (s.equals("Pinkie Pie"))
				{
					label4.setVisible(true);
					label2.setVisible(false);
					label3.setVisible(false);
					label1.setVisible(false);
					label5.setVisible(false);
					label6.setVisible(false);
						
				}
				
				if (s.equals("Rarity"))
				{
					label5.setVisible(true);
					label2.setVisible(false);
					label3.setVisible(false);
					label4.setVisible(false);
					label1.setVisible(false);
					label6.setVisible(false);
						
				}
				
				if (s.equals("Applejack"))
				{
					label6.setVisible(true);
					label2.setVisible(false);
					label3.setVisible(false);
					label4.setVisible(false);
					label5.setVisible(false);
					label1.setVisible(false);
						
				}
			
			}
		}
		);
		
		button.setBounds(10, 276, 125, 23);
		frmSixCharacters.getContentPane().add(button);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel.setIcon(new ImageIcon(FiveCharacters.class.getResource("/resources/javis.png")));
		lblNewLabel.setBounds(10, 42, 124, 233);
		frmSixCharacters.getContentPane().add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new BevelBorder(BevelBorder.RAISED, Color.BLACK, null, null, null));
		panel_1.setBounds(145, 11, 288, 288);
		frmSixCharacters.getContentPane().add(panel_1);
		
	}
}
