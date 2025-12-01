import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;

public class Thermostat
{

	private JFrame frmThermostat;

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
					Thermostat window = new Thermostat();
					window.frmThermostat.setVisible(true);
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
	
	public Thermostat()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	public int temp = 20;
	
	public DecimalFormat noPlaces = new DecimalFormat ("0");
	
	private void initialize()
	{
		frmThermostat = new JFrame();
		frmThermostat.getContentPane().setBackground(Color.BLACK);
		frmThermostat.setTitle("Thermostat");
		frmThermostat.setBounds(100, 100, 450, 300);
		frmThermostat.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmThermostat.setResizable(false);
		frmThermostat.getContentPane().setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("+1         +5          -1         -5");
		lblNewLabel_2.setBounds(153, 6, 156, 14);
		frmThermostat.getContentPane().add(lblNewLabel_2);
		
		JLabel labelMain = new JLabel("20 \u00B0C");
		labelMain.setHorizontalAlignment(SwingConstants.CENTER);
		labelMain.setFont(new Font("Tahoma", Font.PLAIN, 16));
		labelMain.setBackground(Color.WHITE);
		labelMain.setBounds(185, 60, 84, 42);
		frmThermostat.getContentPane().add(labelMain);
		
		JButton button1 = new JButton("");
		button1.setBackground(Color.ORANGE);
		button1.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				temp = temp + 1;
				labelMain.setText("" + temp + " °C");
				
				if (temp > 100)
				{
					labelMain.setText("Too Hot!");
					temp = 100;
				}
				
				else if (temp < -100)
				{
					labelMain.setText("Too Cold!");
					temp = -100;
				}
			}
			
		});
		
		button1.setFont(new Font("Tahoma", Font.PLAIN, 10));
		button1.setBounds(148, 131, 33, 30);
		frmThermostat.getContentPane().add(button1);
		
		JButton button2 = new JButton("");
		button2.setBackground(Color.RED);
		button2.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				temp = temp + 5;
				labelMain.setText("" + temp + " °C");
				
				if (temp > 100)
				{
					labelMain.setText("Too Hot!");
					temp = 100;
				}
				
				else if (temp < -100)
				{
					labelMain.setText("Too Cold!");
					temp = -100;
				}
	
			}
			
		});
		
		button2.setFont(new Font("Tahoma", Font.PLAIN, 10));
		button2.setBounds(187, 131, 33, 30);
		frmThermostat.getContentPane().add(button2);
		
		JButton button3 = new JButton("");
		button3.setBackground(Color.BLUE);
		button3.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				temp = temp -1;
				labelMain.setText("" + temp + " °C");
				
				if (temp > 100)
				{
					labelMain.setText("Too Hot!");
					temp = 100;
				}
				
				else if (temp < -100)
				{
					labelMain.setText("Too Cold!");
					temp = -100;
				}
				
			}
			
		});
		
		button3.setFont(new Font("Tahoma", Font.PLAIN, 10));
		button3.setBounds(228, 131, 33, 30);
		frmThermostat.getContentPane().add(button3);
		
		JButton button4 = new JButton("");
		button4.setBackground(Color.CYAN);
		button4.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				temp = temp - 5;
				labelMain.setText("" + temp + " °C");
				
				if (temp > 100)
				{
					labelMain.setText("Too Hot!");
					temp = 100;
				}
				
				else if (temp < -100)
				{
					labelMain.setText("Too Cold!");
					temp = -100;
				}
				
			}
			
		});
		
		button4.setFont(new Font("Tahoma", Font.PLAIN, 10));
		button4.setBounds(271, 131, 33, 30);
		frmThermostat.getContentPane().add(button4);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setIcon(new ImageIcon(Thermostat.class.getResource("/resources/thermostat.jpg")));
		lblNewLabel.setBounds(66, 0, 320, 180);
		frmThermostat.getContentPane().add(lblNewLabel);
		
		JButton btnReset = new JButton("RESET");
		btnReset.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e) 
			{
				temp = 20;
				labelMain.setText("20 °C");
			}
			
		});
		
		btnReset.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnReset.setBounds(10, 204, 424, 56);
		frmThermostat.getContentPane().add(btnReset);
		
	}
}
