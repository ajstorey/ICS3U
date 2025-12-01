import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
//import java.awt.TextField;

import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.JTextField;
//import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main
{

	private JFrame frame;
	private JTextField textField_1;
	private JTextField textField_2;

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
	
	public Main()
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
		
		JLabel label1 = new JLabel("Your Name:");
		label1.setHorizontalAlignment(SwingConstants.CENTER);
		label1.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
		label1.setBounds(10, 11, 133, 52);
		frame.getContentPane().add(label1);
		
		JLabel label2 = new JLabel("...");
		label2.setHorizontalAlignment(SwingConstants.LEFT);
		label2.setBounds(153, 171, 271, 80);
		frame.getContentPane().add(label2);
		
		JLabel label3 = new JLabel("Your Age:");
		label3.setHorizontalAlignment(SwingConstants.CENTER);
		label3.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
		label3.setBounds(10, 59, 120, 52);
		frame.getContentPane().add(label3);
		
		textField_2 = new JTextField();
		textField_2.setHorizontalAlignment(SwingConstants.LEFT);
		textField_2.setColumns(10);
		textField_2.setBounds(153, 73, 86, 32);
		frame.getContentPane().add(textField_2);
		
		textField_1 = new JTextField();
		textField_1.setHorizontalAlignment(SwingConstants.LEFT);
		textField_1.setBounds(153, 25, 172, 32);
		frame.getContentPane().add(textField_1);
		textField_1.setColumns(10);
		
		JButton btnNewButton = new JButton("Press Me!");
		btnNewButton.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				String name = textField_1.getText();
				double age = Double.parseDouble(textField_2.getText());
				label2.setText("Your name is " + name + " and your age is " + age +".");

			}
		}
		
		);
		
		btnNewButton.setBounds(153, 123, 172, 37);
		frame.getContentPane().add(btnNewButton);
		
	}
}
