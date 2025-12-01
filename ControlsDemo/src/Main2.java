import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.UIManager;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main2
{

	private JFrame frame;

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
	public Main2()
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
		
		JComboBox<String> comboBox = new JComboBox<String>();
		
		comboBox.setBounds(23, 24, 185, 22);
		frame.getContentPane().add(comboBox);
		comboBox.addItem("Water");
		comboBox.addItem("Coca Cola");
		comboBox.addItem("Pesi");
		
		JLabel label1 = new JLabel("...");
		label1.setBounds(232, 24, 178, 22);
		frame.getContentPane().add(label1);
		
		JButton button1 = new JButton("Press Me!");
		button1.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				String s = comboBox.getSelectedItem().toString();
				label1.setText("Your choice is " + s + ".");
			}
		}
		
		);
		
		button1.setBounds(23, 69, 185, 37);
		frame.getContentPane().add(button1);
	}

}
