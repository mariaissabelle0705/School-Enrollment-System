package Main;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.SoftBevelBorder;

import Faculty.HomeFaculty;
import Registrar.HomeRegistrar;
import Student.MainDashboard;
import variables.Users;

import javax.swing.border.BevelBorder;
import java.awt.event.ActionListener;
import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Base64;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import java.awt.Toolkit;

public class LogIn extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUsername;
	private JPasswordField passwordField;
	
	DbConnect con = new DbConnect();
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LogIn frame = new LogIn();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public LogIn() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(470, 250, 1033, 600);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		panel.setBounds(283, 77, 453, 409);
		contentPane.add(panel);
		panel.setLayout(null);
		
		txtUsername = new JTextField();
		txtUsername.setToolTipText("Enter Your ID Number");
		txtUsername.setFont(new Font("Arial", Font.PLAIN, 15));
		txtUsername.setBounds(184, 178, 237, 38);
		panel.add(txtUsername);
		txtUsername.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Arial", Font.PLAIN, 15));
		passwordField.setBounds(184, 242, 237, 38);
		panel.add(passwordField);
		
		JButton btnLogIn = new JButton("Log In");
		btnLogIn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				login(new Users());
			}
		});
		btnLogIn.setBackground(new Color(0, 0, 255));
		btnLogIn.setForeground(new Color(255, 255, 255));
		btnLogIn.setFont(new Font("Arial", Font.BOLD, 15));
		btnLogIn.setBounds(309, 323, 112, 50);
		panel.add(btnLogIn);
		
		JButton btnReset = new JButton("Register");
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Register reg = new Register();
				reg.setVisible(true);
				setVisible(false);
			}
		});
		btnReset.setBackground(new Color(255, 255, 255));
		btnReset.setFont(new Font("Arial", Font.BOLD, 15));
		btnReset.setBounds(185, 323, 112, 50);
		panel.add(btnReset);
		
		JPanel panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setBackground(new Color(0, 0, 160));
		panel_1.setBounds(0, 0, 453, 103);
		panel.add(panel_1);
		
		JLabel lblLogIn = new JLabel("L O G I N");
		lblLogIn.setBackground(new Color(0, 0, 0));
		lblLogIn.setBounds(133, 125, 198, 30);
		panel.add(lblLogIn);
		lblLogIn.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogIn.setForeground(new Color(0, 0, 0));
		lblLogIn.setFont(new Font("Arial", Font.BOLD, 25));
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(218, 218, 218));
		panel_2.setBounds(36, 178, 149, 38);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblUsername = new JLabel("USERNAME:");
		lblUsername.setBounds(44, 7, 95, 24);
		panel_2.add(lblUsername);
		lblUsername.setFont(new Font("Arial", Font.PLAIN, 15));
		
		JLabel lblPersonIcon = new JLabel("");
		lblPersonIcon.setBounds(10, 8, 29, 23);
		panel_2.add(lblPersonIcon);
		lblPersonIcon.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-person-24.png"));
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(218, 218, 218));
		panel_3.setBounds(36, 242, 149, 38);
		panel.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblPassword = new JLabel("PASSWORD:");
		lblPassword.setBounds(45, 7, 94, 24);
		panel_3.add(lblPassword);
		lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
		
		JLabel lblLock = new JLabel("");
		lblLock.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-lock-24.png"));
		lblLock.setBounds(10, 7, 29, 23);
		panel_3.add(lblLock);
		
		JLabel lblPicture = new JLabel("New label");
		lblPicture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\school-building-5.jpg"));
		lblPicture.setBounds(0, 0, 1224, 604);
		contentPane.add(lblPicture);

	}
	
	public void login(Users user) {
		String username = txtUsername.getText();
		String password = new String(passwordField.getPassword());
		String hashPass = checkPass(password);
		
		try {
			con.connect();
			
			String select = "SELECT * from users where user_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, username);
			
			ResultSet result = prep.executeQuery(); 
			if(result.next()) { 
				user.setUser_id(result.getString("user_id"));
				user.setPassword_hash(result.getString("password_hash"));
				user.setRole(result.getString("role"));
				user.setStatus(result.getString("status"));
				user.setEmail(result.getString("email"));
				if(hashPass.equals(user.getPassword_hash()) || password.equals(user.getPassword_hash())){
					if(user.getStatus().equals("Active")) {
						if(user.getRole().equals("Student")) {
							MainDashboard main = new MainDashboard(user);
							main.setVisible(true);
							setVisible(false);
						} else if(user.getRole().equals("Faculty")) {
							HomeFaculty faculty = new HomeFaculty(user);
							faculty.setVisible(true);
							setVisible(false);
						} else if(user.getRole().equals("Registrar")) {
							HomeRegistrar registrar = new HomeRegistrar(user);
							registrar.setVisible(true);
							setVisible(false);
						} 
					}else {
						JOptionPane.showMessageDialog(this, "Log In Failed, Innactive Account.", "LogIn", JOptionPane.ERROR_MESSAGE);
						clear();
					}
					
				} else {
					JOptionPane.showMessageDialog(this, "Log In Failed, Incorrect Password. Please Try Again", "LogIn", JOptionPane.ERROR_MESSAGE);
					clear();
				}
				
			} else {
				JOptionPane.showMessageDialog(this, "Log In Failed, User Does not Exist. Please Try Again", "LogIn", JOptionPane.ERROR_MESSAGE);
				clear();
			}
			
			
		} catch(Exception e) {
			e.printStackTrace();
			
		}
	}
	
	private void clear() {
		txtUsername.setText("");
		passwordField.setText("");
		
	}
	
	public String checkPass(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = md.digest(password.getBytes());
			String hashPass = Base64.getEncoder().encodeToString(hashBytes);
			return hashPass;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	

	
	
	
	
}
