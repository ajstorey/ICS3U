import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.SystemColor;

@SuppressWarnings("unused")
public class HiddenPassword
{

	private JFrame frmHiddenpassword;
	private JTextField textField1;
	private JPasswordField passwordField;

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
					HiddenPassword window = new HiddenPassword();
					window.frmHiddenpassword.setVisible(true);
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
	public HiddenPassword()
	{
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize()
	{
		frmHiddenpassword = new JFrame();
		frmHiddenpassword.getContentPane().setBackground(Color.PINK);
		frmHiddenpassword.setTitle("HiddenPassword");
		frmHiddenpassword.setBounds(100, 100, 450, 300);
		frmHiddenpassword.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmHiddenpassword.getContentPane().setLayout(null);
		frmHiddenpassword.setResizable(false);
		
		JLabel label1 = new JLabel("Username:");
		label1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		label1.setBounds(31, 57, 84, 28);
		frmHiddenpassword.getContentPane().add(label1);
		
		JLabel label2 = new JLabel("Password:");
		label2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		label2.setBounds(31, 123, 84, 28);
		frmHiddenpassword.getContentPane().add(label2);
		
		textField1 = new JTextField();
		textField1.setBounds(134, 63, 86, 20);
		frmHiddenpassword.getContentPane().add(textField1);
		textField1.setColumns(10);
	
		
		JLabel label3 = new JLabel("Awaiting Response...");
		label3.setHorizontalAlignment(SwingConstants.LEFT);
		label3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		label3.setBounds(31, 205, 340, 28);
		frmHiddenpassword.getContentPane().add(label3);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(134, 129, 86, 20);
		frmHiddenpassword.getContentPane().add(passwordField);
		
		JLabel lblNewLabel = new JLabel("*Username: Old Gregg                                            *Password: password");
		lblNewLabel.setBounds(29, 253, 405, 14);
		frmHiddenpassword.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Username & Password are CaSe sENsItiVE!");
		lblNewLabel_1.setBounds(29, 162, 213, 14);
		frmHiddenpassword.getContentPane().add(lblNewLabel_1);
		
		JLabel locked = new JLabel("");
		locked.setIcon(new ImageIcon(HiddenPassword.class.getResource("/resources/locked.png")));
		locked.setBounds(379, 66, 55, 85);
		frmHiddenpassword.getContentPane().add(locked);
		locked.setVisible(true);
		
		JLabel unlocked = new JLabel("");
		unlocked.setIcon(new ImageIcon(HiddenPassword.class.getResource("/resources/unlocked.png")));
		unlocked.setBounds(379, 66, 55, 85);
		frmHiddenpassword.getContentPane().add(unlocked);
		unlocked.setVisible(false);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.setBackground(new Color(255, 105, 180));
		btnNewButton.addActionListener(new ActionListener() {
			@SuppressWarnings("deprecation")
			
			public void actionPerformed(ActionEvent arg0) 
			{
				if ((textField1.getText().equals("Old Gregg") && (passwordField.getText().equals("password"))))
				{
					label3.setText("Access Granted.");
					
					locked.setVisible(false);
					unlocked.setVisible(true);
				}
				
				else
				{
					label3.setText("Access Denied!");
				
					locked.setVisible(true);
					unlocked.setVisible(false);
				}
			}
			
			
		}
		
		);
		
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton.setBounds(280, 62, 89, 89);
		frmHiddenpassword.getContentPane().add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("\"Hidden\" Password");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setBounds(0, 11, 444, 35);
		frmHiddenpassword.getContentPane().add(lblNewLabel_2);
		
	}
}
