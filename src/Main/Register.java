package Main;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;

public class Register extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPasswordField passwordField;
	private JTextField txtEmail;
	private JTextField txtFirstName;
	private JTextField txtLastName;
	private JTextField txtMiddleName;
	private JTextField txtContact;
	private JComboBox<String> cbProgram;
	private JComboBox<String> cbMonth;
	private JComboBox<String> cbDay;
	private JComboBox<String> cbYear;
	
	DbConnect con = new DbConnect();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Register frame = new Register();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Register() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(470, 250, 1033, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblPassword = new JLabel("Password:  ");
		lblPassword.setFont(new Font("Arial", Font.PLAIN, 20));
		lblPassword.setBounds(609, 115, 138, 26);
		contentPane.add(lblPassword);
		
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Arial", Font.PLAIN, 15));
		passwordField.setBounds(727, 117, 209, 26);
		contentPane.add(passwordField);
		
		JButton btnLogin = new JButton("Log In");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LogIn li = new LogIn();
				li.setVisible(true);
				setVisible(false);
			}
		});
		btnLogin.setBackground(new Color(255, 255, 255));
		btnLogin.setFont(new Font("Arial", Font.BOLD, 15));
		btnLogin.setBounds(689, 436, 112, 50);
		contentPane.add(btnLogin);
		
		JButton btnRegister = new JButton("Register");
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				create();
			}
		});
		btnRegister.setForeground(new Color(255, 255, 255));
		btnRegister.setFont(new Font("Arial", Font.BOLD, 15));
		btnRegister.setBackground(new Color(0, 0, 255));
		btnRegister.setBounds(825, 436, 112, 50);
		contentPane.add(btnRegister);
		
		txtEmail = new JTextField();
		txtEmail.setFont(new Font("Arial", Font.PLAIN, 15));
		txtEmail.setColumns(10);
		txtEmail.setBounds(727, 185, 209, 26);
		contentPane.add(txtEmail);
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setFont(new Font("Arial", Font.PLAIN, 20));
		lblEmail.setBounds(609, 171, 138, 50);
		contentPane.add(lblEmail);
		
		txtFirstName = new JTextField();
		txtFirstName.setFont(new Font("Arial", Font.PLAIN, 15));
		txtFirstName.setColumns(10);
		txtFirstName.setBounds(249, 115, 292, 26);
		contentPane.add(txtFirstName);
		
		txtLastName = new JTextField();
		txtLastName.setFont(new Font("Arial", Font.PLAIN, 15));
		txtLastName.setColumns(10);
		txtLastName.setBounds(249, 181, 292, 26);
		contentPane.add(txtLastName);
		
		txtMiddleName = new JTextField();
		txtMiddleName.setFont(new Font("Arial", Font.PLAIN, 15));
		txtMiddleName.setColumns(10);
		txtMiddleName.setBounds(249, 247, 292, 26);
		contentPane.add(txtMiddleName);
		
		txtContact = new JTextField();
		txtContact.setFont(new Font("Arial", Font.PLAIN, 15));
		txtContact.setColumns(10);
		txtContact.setBounds(302, 320, 239, 26);
		contentPane.add(txtContact);
		
		cbMonth = new JComboBox<String>();
		cbMonth.setBounds(249, 381, 120, 26);
		contentPane.add(cbMonth);
		
		String[] month = {"","January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		
		for(int i = 0; i < month.length; i++) {
			cbMonth.addItem(month[i]);
		}
		
		
		cbDay = new JComboBox<String>();
		cbDay.setBounds(379, 381, 58, 26);
		contentPane.add(cbDay);
		
		cbMonth.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cbDay.removeAllItems();
				int selectedIndex = cbMonth.getSelectedIndex();
				int daysInMonth = getDaysInMonth(selectedIndex);
				
				for(int i = 1; i <= daysInMonth; i++) {
					cbDay.addItem(String.valueOf(i));
				}
			}
		
		});
		
		cbYear = new JComboBox<String>();
		cbYear.setBounds(447, 381, 94, 26);
		contentPane.add(cbYear);
		
		cbYear.addItem("");
		for(int i = 1960; i <= 2026; i++) {
			cbYear.addItem(String.valueOf(i));
		}
		
		cbProgram = new JComboBox<String>();
		cbProgram.setBounds(249, 449, 292, 26);
		contentPane.add(cbProgram);
		
		ArrayList<String> program = getProgram();
		for(String p:program) {
			cbProgram.addItem(p);
		}
		
		JLabel lblFirstName = new JLabel("First Name:");
		lblFirstName.setFont(new Font("Arial", Font.PLAIN, 20));
		lblFirstName.setBounds(72, 101, 138, 50);
		contentPane.add(lblFirstName);
		
		JLabel lblLastName = new JLabel("Last Name:");
		lblLastName.setFont(new Font("Arial", Font.PLAIN, 20));
		lblLastName.setBounds(72, 167, 138, 50);
		contentPane.add(lblLastName);
		
		JLabel lblMiddleName = new JLabel("Middle Name:");
		lblMiddleName.setFont(new Font("Arial", Font.PLAIN, 20));
		lblMiddleName.setBounds(72, 237, 138, 50);
		contentPane.add(lblMiddleName);
		
		JLabel lblContactNumber = new JLabel("Contact:");
		lblContactNumber.setFont(new Font("Arial", Font.PLAIN, 20));
		lblContactNumber.setBounds(72, 306, 138, 50);
		contentPane.add(lblContactNumber);
		
		JLabel lblBirthdate = new JLabel("Birthdate:");
		lblBirthdate.setFont(new Font("Arial", Font.PLAIN, 20));
		lblBirthdate.setBounds(72, 366, 138, 50);
		contentPane.add(lblBirthdate);
		
		JLabel lblProgram = new JLabel("Program:");
		lblProgram.setFont(new Font("Arial", Font.PLAIN, 20));
		lblProgram.setBounds(72, 436, 138, 50);
		contentPane.add(lblProgram);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 0, 160));
		panel.setBounds(0, 0, 1017, 69);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblRegister = new JLabel("R E G I S T E R");
		lblRegister.setForeground(new Color(255, 255, 255));
		lblRegister.setBounds(409, 19, 198, 30);
		panel.add(lblRegister);
		lblRegister.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegister.setFont(new Font("Arial", Font.PLAIN, 25));
		
		JLabel lblContactNumber_1 = new JLabel("+639");
		lblContactNumber_1.setFont(new Font("Arial", Font.PLAIN, 20));
		lblContactNumber_1.setBounds(237, 306, 63, 50);
		contentPane.add(lblContactNumber_1);

	}
	
	public static int getDaysInMonth(int month) {
		switch(month) {
		case 2:
			return 28;
		case 4:
		case 6:
		case 9:
		case 11:
			return 30;
		default:
			return 31;
		}
	}
	
	public void create() {
		String user_id = "";
		String password = new String(passwordField.getPassword());
		String role = "Student";
		String email = txtEmail.getText();
		String status = "Active";
		String first_name = txtFirstName.getText();
		String last_name = txtLastName.getText();
		String middle_name = txtMiddleName.getText();
		String contact_number = "+639" + txtContact.getText();
		String birthdate = cbMonth.getSelectedItem() + " " + cbDay.getSelectedItem() + ", " + cbYear.getSelectedItem();
		String program = (String) cbProgram.getSelectedItem();
		int year_level = 1;
		
		LocalDateTime dateTime = LocalDateTime.now();
		String date = String.valueOf(dateTime);
		
		try {
			con.connect();
			user_id = generateID();
			password = generateHash(password);
			if(user_id == null && password == null) {
				JOptionPane.showMessageDialog(this, "Failed to Register, Please try again", "Register", JOptionPane.ERROR_MESSAGE);
			}
			else {
				
				String insert_to_student = "INSERT INTO `student`(`student_id`, `first_name`, `last_name`, `middle_name`, `contact_number`, `birthdate`, `department`, `year_level`) "
						+ "VALUES (?,?,?,?,?,?,?,?)";

				String insert_to_user = "INSERT INTO `users`(`user_id`, `password_hash`, `role`, `email`, `status`, `created_at`) "
						+ "VALUES (?,?,?,?,?,?)";

				PreparedStatement prepUser = con.con.prepareStatement(insert_to_user);
				prepUser.setString(1, user_id);
				prepUser.setString(2, password);
				prepUser.setString(3, role);
				prepUser.setString(4, email);
				prepUser.setString(5, status);
				prepUser.setString(6, date);
				prepUser.execute();
				
				PreparedStatement prepStudent = con.con.prepareStatement(insert_to_student);
				prepStudent.setString(1, user_id);
				prepStudent.setString(2, first_name);
				prepStudent.setString(3, last_name);
				prepStudent.setString(4, middle_name);
				prepStudent.setString(5, contact_number);
				prepStudent.setString(6, birthdate);
				prepStudent.setString(7, program);
				prepStudent.setInt(8, year_level);
				prepStudent.execute();
				
				JOptionPane.showMessageDialog(this, "Your ID is " + user_id + ".\nPlease Take Note as it will serve \nas Your Username for Accounts.");
				LogIn lg = new LogIn();
				lg.setVisible(true);
				setVisible(false);
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String generateID() {
		String year = String.valueOf(LocalDate.now().getYear()).substring(2);
		String select = "SELECT COUNT(*) FROM users where user_id LIKE ?";
		try {
			con.connect();
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, year + "%");
			
			ResultSet result = prep.executeQuery();
			int count = 0;
			if(result.next()) {
				count = result.getInt(1);
			}
			return year+String.format("%04d",count + 1);
			
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public String generateHash(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = md.digest(password.getBytes());
			return Base64.getEncoder().encodeToString(hashBytes);
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	public ArrayList<String> getProgram() {
		ArrayList<String> programList = new ArrayList<>();
		try {
			con.connect();
			String select = "SELECT * FROM program";
			PreparedStatement prep = con.con.prepareStatement(select);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				programList.add(result.getString("program_name"));
			}
			return programList;
		}
		catch (Exception e){
			e.printStackTrace();
			return null;
		}
	}
}
