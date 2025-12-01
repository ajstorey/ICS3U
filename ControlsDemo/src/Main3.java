import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JRadioButton;
import java.awt.Font;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main3
{

	private JFrame frame;
	private final ButtonGroup buttonGroup = new ButtonGroup();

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
					Main3 window = new Main3();
					window.frame.setVisible(true);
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
	
	public Main3()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	private void initialize()
	{
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JRadioButton rdbtnChoice = new JRadioButton("Choice #1");
		buttonGroup.add(rdbtnChoice);
		rdbtnChoice.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdbtnChoice.setBounds(24, 26, 142, 33);
		frame.getContentPane().add(rdbtnChoice);
		
		JRadioButton rdbtnChoice_1 = new JRadioButton("Choice #2");
		buttonGroup.add(rdbtnChoice_1);
		rdbtnChoice_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdbtnChoice_1.setBounds(24, 99, 109, 23);
		frame.getContentPane().add(rdbtnChoice_1);
		
		JRadioButton rdbtnChoice_2 = new JRadioButton("Choice #3");
		buttonGroup.add(rdbtnChoice_2);
		rdbtnChoice_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdbtnChoice_2.setBounds(24, 162, 109, 23);
		frame.getContentPane().add(rdbtnChoice_2);
		
		JLabel label = new JLabel("...");
		label.setVerticalAlignment(SwingConstants.TOP);
		label.setHorizontalAlignment(SwingConstants.LEFT);
		label.setFont(new Font("Tahoma", Font.PLAIN, 16));
		label.setBounds(216, 60, 176, 125);
		frame.getContentPane().add(label);
		
		JButton btnLeButton = new JButton("Le Button");
		btnLeButton.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent e) 
			{
				boolean s1 = rdbtnChoice.isSelected();
				if (s1)
				{
					label.setText("You chose choice #1!");
				}
				
				boolean s2 = rdbtnChoice_1.isSelected();
				if (s2)
				{
					label.setText("You chose choice #2!");
				}
				
				boolean s3 = rdbtnChoice_2.isSelected();
				if (s3)
				{
					label.setText("You chose choice #3!");
				}
				
				if (s1 == false && s2 == false && s3 == false)
				{
					label.setText("No choice selected...");
				}
				
				
			}
		}
		
		);
		btnLeButton.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnLeButton.setBounds(24, 205, 142, 46);
		frame.getContentPane().add(btnLeButton);
	}
}
