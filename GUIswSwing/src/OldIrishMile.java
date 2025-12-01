import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import java.awt.Color;

@SuppressWarnings("unused")

public class OldIrishMile
{

	private JFrame frmOldirishmile;
	private JTextField textField;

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
					OldIrishMile window = new OldIrishMile();
					window.frmOldirishmile.setVisible(true);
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
	
	public OldIrishMile()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	@SuppressWarnings("unchecked")
	private void initialize()
	{
		frmOldirishmile = new JFrame();
		frmOldirishmile.getContentPane().setBackground(new Color(0, 100, 0));
		frmOldirishmile.setTitle("Old Irish Mile");
		frmOldirishmile.setBounds(100, 100, 450, 300);
		frmOldirishmile.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmOldirishmile.getContentPane().setLayout(null);
		frmOldirishmile.setResizable(false);
		
		JLabel label = new JLabel("");
		label.setBounds(30, 11, 46, 14);
		frmOldirishmile.getContentPane().add(label);
		
		@SuppressWarnings("rawtypes")
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 11));
		comboBox.setBounds(30, 36, 108, 26);
		frmOldirishmile.getContentPane().add(comboBox);
		comboBox.addItem("Irish Mile");
		comboBox.addItem("Scottish Mile");
		
		textField = new JTextField();
		textField.setBounds(165, 36, 207, 26);
		frmOldirishmile.getContentPane().add(textField);
		textField.setColumns(10);
		
		JTextArea textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
		textArea.setEditable(false);
		textArea.setLineWrap(true);
		textArea.setBounds(29, 127, 343, 108);
		frmOldirishmile.getContentPane().add(textArea);
		
		JButton btnNewButton = new JButton("Convert to Kilometers");
		btnNewButton.addActionListener(new ActionListener() 
		
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				DecimalFormat format = new DecimalFormat ("0.00");
				
				String s = comboBox.getSelectedItem().toString();
		
				double km = 0;
				
				
				try
				{
					double input = Double.parseDouble(textField.getText());
					
					if (input >= 0)
					{	
						
						if (s.equals("Irish Mile"))
						{
							km = input * 2.048256;
								
							textArea.setText("" + input + " Irish mile(s) is equal to " + format.format(km) + " km.");
						}
						
						
						else if (s.equals("Scottish Mile"))
						{
							km = input * 1.81417;
								
							textArea.setText("" + input + " Scottish mile(s) is equal to " + format.format(km) + " km.");
						}
					}
					
					else
						textArea.setText("Invalid input. Please enter a valid number.");
						
				}
					
					catch (Exception e)
					{
						System.out.println(e.toString());
						textArea.setText("Invalid input. Please enter a valid number.");
					}
				
			}
		}
		
		);
		
		btnNewButton.setBounds(209, 73, 163, 26);
		frmOldirishmile.getContentPane().add(btnNewButton);
		
		
	}
}
