package test;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.UIManager;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main2
{

	private JFrame frmMain;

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
					window.frmMain.setVisible(true);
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
		frmMain = new JFrame();
		frmMain.setTitle("Main2");
		frmMain.setBounds(100, 100, 450, 300);
		frmMain.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMain.getContentPane().setLayout(null);
		
		JButton button2 = new JButton("Close Window 2");
		button2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
				frmMain.setVisible(false);
			}
		});
		button2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		button2.setBounds(158, 107, 149, 48);
		frmMain.getContentPane().add(button2);
	}

}
