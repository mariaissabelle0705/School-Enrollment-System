package Registrar.AddUpdateDelete;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Base64;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.mysql.cj.protocol.Resultset;

import Main.DbConnect;
import Registrar.ApproveEnrollment;
import Registrar.HomeRegistrar;
import Registrar.ManageAccounts;
import Registrar.ManageSections;
import Registrar.ManageStudents;
import Registrar.ManageSubjects;
import variables.Users;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegisterFaculty extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtFirstName;
	private JTextField txtMiddleName;
	private JTextField txtContactNum;
	private JTextField txtLastName;
	private JTextField txtEmail;
	JComboBox<String> cbProgram = new JComboBox<String>();
	DbConnect con = new DbConnect();
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RegisterFaculty frame = new RegisterFaculty(new Users());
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
	public RegisterFaculty(Users user) {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		HomeRegistrar home = new HomeRegistrar(user);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(470, 250, 1033, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(0, 0, 160));
		panel.setBounds(-6, 0, 1029, 76);
		contentPane.add(panel);
		
		JLabel lblSchoolName = new JLabel("Nexus University");
		lblSchoolName.setHorizontalAlignment(SwingConstants.LEFT);
		lblSchoolName.setForeground(Color.WHITE);
		lblSchoolName.setFont(new Font("Arial", Font.PLAIN, 25));
		lblSchoolName.setBounds(29, 23, 198, 30);
		panel.add(lblSchoolName);
		
		
		JLabel lblFullName = new JLabel(home.getName(user.getUser_id()));
		lblFullName.setHorizontalAlignment(SwingConstants.RIGHT);
		lblFullName.setForeground(Color.WHITE);
		lblFullName.setFont(new Font("Arial", Font.PLAIN, 22));
		lblFullName.setBounds(660, 18, 245, 43);
		panel.add(lblFullName);
		
		String role = user.getRole();
		JLabel lblRole = new JLabel(role);
		lblRole.setHorizontalAlignment(SwingConstants.LEFT);
		lblRole.setForeground(new Color(128, 128, 255));
		lblRole.setFont(new Font("Arial", Font.PLAIN, 15));
		lblRole.setBounds(920, 26, 84, 30);
		panel.add(lblRole);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(5, 78, 226, 485);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JPanel homePanel = new JPanel();
		homePanel.setBackground(new Color(240, 240, 240));
		homePanel.setBounds(0, 22, 226, 47);
		panel_1.add(homePanel);
		homePanel.setLayout(null);
		homePanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				HomeRegistrar home = new HomeRegistrar(user);
				home.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblHome = new JLabel("Home");
		lblHome.setBounds(28, 10, 82, 24);
		homePanel.add(lblHome);
		lblHome.setVerticalAlignment(SwingConstants.TOP);
		lblHome.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-home-24.png"));
		lblHome.setForeground(new Color(0, 0, 0));
		lblHome.setFont(new Font("Arial", Font.PLAIN, 20));
		lblHome.setHorizontalAlignment(SwingConstants.LEFT);
		
		JPanel studentsPanel = new JPanel();
		studentsPanel.setLayout(null);
		studentsPanel.setBounds(0, 73, 226, 47);
		panel_1.add(studentsPanel);
		studentsPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ManageStudents students = new ManageStudents(user);
				students.setVisible(true);
				setVisible(false);
			}
		});
		
		
		JLabel lblStudents = new JLabel("Students");
		lblStudents.setBounds(20, 6, 122, 34);
		studentsPanel.add(lblStudents);
		lblStudents.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-students-24.png"));
		lblStudents.setHorizontalAlignment(SwingConstants.CENTER);
		lblStudents.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel subjectsPanel = new JPanel();
		subjectsPanel.setLayout(null);
		subjectsPanel.setBounds(0, 124, 226, 47);
		panel_1.add(subjectsPanel);
		subjectsPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ManageSubjects subjects = new ManageSubjects(user);
				subjects.setVisible(true);
				setVisible(false);
			}
		});
		
		
		JLabel lblSubjects = new JLabel("Subjects");
		lblSubjects.setBounds(-3, 3, 170, 41);
		subjectsPanel.add(lblSubjects);
		lblSubjects.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblSubjects.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubjects.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel approvePanel = new JPanel();
		approvePanel.setBackground(new Color(240, 240, 240));
		approvePanel.setLayout(null);
		approvePanel.setBounds(0, 175, 226, 47);
		panel_1.add(approvePanel);
		approvePanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ApproveEnrollment enroll = new ApproveEnrollment(user);
				enroll.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
		JLabel lblApprove = new JLabel("Approve");
		lblApprove.setBackground(new Color(240, 240, 240));
		lblApprove.setBounds(-4, 0, 170, 41);
		approvePanel.add(lblApprove);
		lblApprove.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-add-properties-24.png"));
		lblApprove.setHorizontalAlignment(SwingConstants.CENTER);
		lblApprove.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel accountsPanel = new JPanel();
		accountsPanel.setBackground(new Color(240, 240, 240));
		accountsPanel.setLayout(null);
		accountsPanel.setBounds(0, 226, 226, 47);
		panel_1.add(accountsPanel);
		accountsPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ManageAccounts accounts = new ManageAccounts(user);
				accounts.setVisible(true);
				setVisible(false);
			}
		});
		
		
		JLabel lblAccounts = new JLabel("Accounts");
		lblAccounts.setBounds(1, 3, 170, 41);
		accountsPanel.add(lblAccounts);
		lblAccounts.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-person-24.png"));
		lblAccounts.setHorizontalAlignment(SwingConstants.CENTER);
		lblAccounts.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel sectionPanel = new JPanel();
		sectionPanel.setLayout(null);
		sectionPanel.setBounds(0, 275, 226, 47);
		panel_1.add(sectionPanel);
		sectionPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ManageSections sections = new ManageSections(user);
				sections.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblSections = new JLabel("Sections");
		lblSections.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblSections.setHorizontalAlignment(SwingConstants.CENTER);
		lblSections.setFont(new Font("Arial", Font.PLAIN, 20));
		lblSections.setBounds(-3, 3, 170, 41);
		sectionPanel.add(lblSections);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(233, 78, 791, 485);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 10, 759, 465);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblRegisterFaculty = new JLabel("Register Faculty");
		lblRegisterFaculty.setFont(new Font("Arial", Font.BOLD, 28));
		lblRegisterFaculty.setBounds(28, 24, 219, 39);
		panel_3.add(lblRegisterFaculty);
		
		JLabel lblFirstName = new JLabel("First Name");
		lblFirstName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblFirstName.setBounds(28, 86, 125, 26);
		panel_3.add(lblFirstName);
		
		txtFirstName = new JTextField();
		txtFirstName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtFirstName.setColumns(10);
		txtFirstName.setBounds(28, 109, 350, 39);
		panel_3.add(txtFirstName);
		
		JLabel lblMiddlename = new JLabel("Middle Name");
		lblMiddlename.setFont(new Font("Arial", Font.PLAIN, 15));
		lblMiddlename.setBounds(28, 158, 125, 26);
		panel_3.add(lblMiddlename);
		
		txtMiddleName = new JTextField();
		txtMiddleName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtMiddleName.setColumns(10);
		txtMiddleName.setBounds(28, 181, 350, 39);
		panel_3.add(txtMiddleName);
		
		JLabel lblContactNumber = new JLabel("Contact Number");
		lblContactNumber.setFont(new Font("Arial", Font.PLAIN, 15));
		lblContactNumber.setBounds(28, 227, 125, 26);
		panel_3.add(lblContactNumber);
		
		txtContactNum = new JTextField();
		txtContactNum.setFont(new Font("Arial", Font.PLAIN, 20));
		txtContactNum.setColumns(10);
		txtContactNum.setBounds(28, 249, 350, 39);
		panel_3.add(txtContactNum);
		
		JLabel lblLastName = new JLabel("Last Name");
		lblLastName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblLastName.setBounds(384, 86, 125, 26);
		panel_3.add(lblLastName);
		
		txtLastName = new JTextField();
		txtLastName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtLastName.setColumns(10);
		txtLastName.setBounds(384, 109, 350, 39);
		panel_3.add(txtLastName);
		
		JLabel lblProgram = new JLabel("Program");
		lblProgram.setFont(new Font("Arial", Font.PLAIN, 15));
		lblProgram.setBounds(384, 158, 125, 26);
		panel_3.add(lblProgram);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEmail.setBounds(384, 227, 125, 26);
		panel_3.add(lblEmail);
		
		txtEmail = new JTextField();
		txtEmail.setFont(new Font("Arial", Font.PLAIN, 20));
		txtEmail.setColumns(10);
		txtEmail.setBounds(384, 249, 350, 39);
		panel_3.add(txtEmail);
		
		JPanel registerPanel = new JPanel();
		registerPanel.setBackground(new Color(128, 128, 255));
		registerPanel.setLayout(null);
		registerPanel.setBounds(0, 325, 226, 47);
		panel_1.add(registerPanel);
		
		
		JLabel lblRegistrar = new JLabel("Register");
		lblRegistrar.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-register-24.png"));
		lblRegistrar.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrar.setFont(new Font("Arial", Font.PLAIN, 20));
		lblRegistrar.setBounds(-4, 3, 170, 41);
		registerPanel.add(lblRegistrar);
		
		JButton btnRegister = new JButton("Register");
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				create(user.getUser_id());
			}
		});
		btnRegister.setForeground(Color.WHITE);
		btnRegister.setFont(new Font("Arial", Font.BOLD, 18));
		btnRegister.setBackground(Color.BLUE);
		btnRegister.setBounds(609, 388, 125, 39);
		panel_3.add(btnRegister);
		
		
		ArrayList<String> program = getProgram();
		cbProgram = new JComboBox<String>();
		cbProgram.setFont(new Font("Arial", Font.PLAIN, 20));
		cbProgram.setBounds(384, 179, 350, 41);
		panel_3.add(cbProgram);
		for(String p:program) {
			cbProgram.addItem(p);
		}

	}
	
	public void create(String id) {
		String user_id = "";
		String role = "Faculty";
		String status = "Active";
		String first_name = txtFirstName.getText();
		String last_name = txtLastName.getText();
		String middle_name = txtMiddleName.getText();
		String program = (String) cbProgram.getSelectedItem();
		String contact = txtContactNum.getText();
		String email = txtEmail.getText();
		String password = "";
		String action = "Registered a Faculty";
		String registrarID = id;
		
		try {
			user_id = generateID();
			password = generateHash(last_name.toUpperCase() + user_id);
			if(user_id!=null && password!=null) {
				con.connect();
				String insertFaculty = "INSERT INTO `faculty`(`faculty_id`, `first_name`, `last_name`, `middle_name`, `department`, `contact_number`) "
								+ "VALUES (?,?,?,?,?,?)";
				String insertUser = "INSERT INTO `users`(`user_id`, `password_hash`, `role`, `email`, `status`) "
								+ "VALUES (?,?,?,?,?)";
				String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
								+ "VALUES (?,?)";
				
				PreparedStatement prepUser = con.con.prepareStatement(insertUser);
				prepUser.setString(1, user_id);
				prepUser.setString(2, password);
				prepUser.setString(3, role);
				prepUser.setString(4, email);
				prepUser.setString(5, status);
				prepUser.execute();
				
				
				PreparedStatement prepFaculty = con.con.prepareStatement(insertFaculty);
				prepFaculty.setString(1, user_id);
				prepFaculty.setString(2, first_name);
				prepFaculty.setString(3, last_name);
				prepFaculty.setString(4, middle_name);
				prepFaculty.setString(5, program);
				prepFaculty.setString(6, contact);
				prepFaculty.execute();
				
				PreparedStatement prepLog = con.con.prepareStatement(insertLog);
				prepLog.setString(1, registrarID);
				prepLog.setString(2, action);
				prepLog.execute();
				
				
				JOptionPane.showMessageDialog(this, "Your ID is " + user_id + ".\nThe Format of you password will be \nLASTNAMEF1234 with F1234 as your ID\nPlease Take Note as it will serve \nas Your Username for Accounts.");
				clearFields();
			} else {
				JOptionPane.showMessageDialog(this, "Failed to Register, Please try again", "Register", JOptionPane.ERROR_MESSAGE);
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public String generateID() {
		String id = "F";
		try {
			String select = "SELECT COUNT(*) FROM faculty WHERE faculty_id LIKE ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, "F%");
			ResultSet result = prep.executeQuery();
			int count = 0;
			if(result.next()) {
				count = result.getInt(1);
			}
			return id + String.format("%04d", count + 1);
			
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
public void clearFields() {
	txtFirstName.setText("");
	txtLastName.setText("");
	txtMiddleName.setText("");
	txtContactNum.setText("");
	txtEmail.setText("");
	}
}
