import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
//import java.awt.Toolkit; 					// not used

public class Main
{

	private JFrame frmHalfLifeLogo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					Main window = new Main();
					window.frmHalfLifeLogo.setVisible(true);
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
		frmHalfLifeLogo = new JFrame();
		frmHalfLifeLogo.setTitle("Half Life Logo");
		frmHalfLifeLogo.setBounds(100, 100, 450, 300);
		frmHalfLifeLogo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmHalfLifeLogo.getContentPane().setLayout(null);
		
		JLabel lblHalfLife = new JLabel("");
		lblHalfLife.setHorizontalAlignment(SwingConstants.CENTER);
		lblHalfLife.setIcon(new ImageIcon(Main.class.getResource("/resources/HalfLife2_logo_black.png")));
		lblHalfLife.setBounds(109, 30, 200, 200);
		frmHalfLifeLogo.getContentPane().add(lblHalfLife);
	}
}
