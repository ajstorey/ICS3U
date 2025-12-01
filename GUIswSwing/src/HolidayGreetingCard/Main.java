package HolidayGreetingCard;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JPanel;
//import javax.swing.border.TitledBorder;



import javax.swing.border.LineBorder;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main
{

	private JFrame frmHolidayGreetingCard;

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
					window.frmHolidayGreetingCard.setVisible(true);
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
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize()
	{
		frmHolidayGreetingCard = new JFrame();
		frmHolidayGreetingCard.getContentPane().setBackground(new Color(0, 100, 0));
		frmHolidayGreetingCard.getContentPane().setLayout(null);
		frmHolidayGreetingCard.setResizable(false);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(255, 0, 0), 4, true));
		panel.setBackground(new Color(0, 100, 0));
		panel.setBounds(10, 11, 424, 250);
		frmHolidayGreetingCard.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Season's Greetings!");
		lblNewLabel.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel.setBounds(10, 11, 394, 41);
		panel.add(lblNewLabel);
		lblNewLabel.setForeground(new Color(220, 20, 60));
		lblNewLabel.setFont(new Font("Urdu Typesetting", Font.BOLD, 30));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setIcon(new ImageIcon(Main.class.getResource("/resources/tree.png")));
		lblNewLabel_1.setBounds(10, 52, 404, 187);
		panel.add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("About");
		btnNewButton.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				Main2.main(null);
			}
			
		});
		
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 10));
		btnNewButton.setBounds(340, 216, 74, 23);
		panel.add(btnNewButton);
		
		frmHolidayGreetingCard.setTitle("Holiday Greeting Card");
		frmHolidayGreetingCard.setBounds(100, 100, 450, 300);
		frmHolidayGreetingCard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

}
