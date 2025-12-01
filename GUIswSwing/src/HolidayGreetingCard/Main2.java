package HolidayGreetingCard;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

public class Main2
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
					Main2 window = new Main2();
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
	
	public Main2()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize()
	{
		frmHolidayGreetingCard = new JFrame();
		frmHolidayGreetingCard.setTitle("Holiday Greeting Card");
		frmHolidayGreetingCard.getContentPane().setBackground(new Color(0, 100, 0));
		frmHolidayGreetingCard.setBounds(100, 100, 450, 300);
		frmHolidayGreetingCard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmHolidayGreetingCard.setResizable(false);
		frmHolidayGreetingCard.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Aidan Storey programmed this masterpiece on:");
		lblNewLabel.setBounds(37, 66, 387, 23);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		frmHolidayGreetingCard.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("May 21st, 2017");
		lblNewLabel_1.setBounds(37, 99, 387, 14);
		frmHolidayGreetingCard.getContentPane().add(lblNewLabel_1);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(255, 0, 0), 4, true));
		panel.setBackground(new Color(0, 100, 0));
		panel.setBounds(10, 11, 424, 250);
		frmHolidayGreetingCard.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblAbout = new JLabel("About");
		lblAbout.setBounds(164, 11, 86, 28);
		panel.add(lblAbout);
		lblAbout.setFont(new Font("Dialog", Font.PLAIN, 30));
		
		JButton btnNewButton = new JButton("Close");
		btnNewButton.setBounds(340, 216, 74, 23);
		panel.add(btnNewButton);
		btnNewButton.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				frmHolidayGreetingCard.setVisible(false);
			}
		});
	}
}