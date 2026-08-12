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

import Main.DbConnect;
import Registrar.ApproveEnrollment;
import Registrar.HomeRegistrar;
import Registrar.ManageAccounts;
import Registrar.ManageSections;
import Registrar.ManageStudents;
import Registrar.ManageSubjects;
import variables.Students;
import variables.Users;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JSpinner;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EditStudent extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtFirstName;
	private JTextField txtMiddleName;
	private JTextField txtContactNumber;
	private JTextField txtLastName;
	private JTextField txtEmail;
	DbConnect con = new DbConnect();
	private JComboBox<String> comboBox = new JComboBox<String>();
	private JComboBox<String> cbProgram;
	private JPasswordField passwordField;
	private JComboBox<String> cbMonth = new JComboBox<String>();
	private JComboBox<String> cbDay = new JComboBox<String>();
	private JComboBox<String> cbYear = new JComboBox<String>();
	private JSpinner spYear = new JSpinner();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EditStudent frame = new EditStudent(new Users(), new String());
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
	public EditStudent(Users user, String studentId) {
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
		studentsPanel.setBackground(new Color(128, 128, 255));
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
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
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
		
		JPanel registerPanel = new JPanel();
		registerPanel.setLayout(null);
		registerPanel.setBounds(0, 325, 226, 47);
		panel_1.add(registerPanel);
		registerPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				RegisterFaculty register = new RegisterFaculty(user);
				register.setVisible(true);
				setVisible(false);
			}
		});
		
		
		JLabel lblRegistrar = new JLabel("Register");
		lblRegistrar.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-register-24.png"));
		lblRegistrar.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrar.setFont(new Font("Arial", Font.PLAIN, 20));
		lblRegistrar.setBounds(-4, 3, 170, 41);
		registerPanel.add(lblRegistrar);
		
		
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
		
		JLabel lblAddSect = new JLabel("Edit Student");
		lblAddSect.setFont(new Font("Arial", Font.BOLD, 28));
		lblAddSect.setBounds(28, 24, 219, 39);
		panel_3.add(lblAddSect);
		
		JLabel lblFirstName = new JLabel("First Name");
		lblFirstName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblFirstName.setBounds(28, 83, 125, 26);
		panel_3.add(lblFirstName);
		
		txtFirstName = new JTextField(getStudentInfo(studentId).getFirst_name());
		txtFirstName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtFirstName.setColumns(10);
		txtFirstName.setBounds(28, 106, 350, 39);
		panel_3.add(txtFirstName);
		
		JLabel lblMiddlename = new JLabel("Middle Name");
		lblMiddlename.setFont(new Font("Arial", Font.PLAIN, 15));
		lblMiddlename.setBounds(28, 155, 125, 26);
		panel_3.add(lblMiddlename);
		
		txtMiddleName = new JTextField(getStudentInfo(studentId).getMiddle_name());
		txtMiddleName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtMiddleName.setColumns(10);
		txtMiddleName.setBounds(28, 178, 350, 39);
		panel_3.add(txtMiddleName);
		
		JLabel lblContactNumber = new JLabel("Contact Number");
		lblContactNumber.setFont(new Font("Arial", Font.PLAIN, 15));
		lblContactNumber.setBounds(28, 224, 125, 26);
		panel_3.add(lblContactNumber);
		
		txtContactNumber = new JTextField(getStudentInfo(studentId).getContact_number());
		txtContactNumber.setFont(new Font("Arial", Font.PLAIN, 20));
		txtContactNumber.setColumns(10);
		txtContactNumber.setBounds(28, 246, 350, 39);
		panel_3.add(txtContactNumber);
		
		JLabel lblProgram = new JLabel("Program");
		lblProgram.setFont(new Font("Arial", Font.PLAIN, 15));
		lblProgram.setBounds(28, 297, 125, 26);
		panel_3.add(lblProgram);
		
		JLabel lblLastName = new JLabel("Last Name");
		lblLastName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblLastName.setBounds(384, 83, 125, 26);
		panel_3.add(lblLastName);
		
		txtLastName = new JTextField(getStudentInfo(studentId).getLast_name());
		txtLastName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtLastName.setColumns(10);
		txtLastName.setBounds(384, 106, 350, 39);
		panel_3.add(txtLastName);
		
		JLabel lblBirthdate = new JLabel("Birthdate");
		lblBirthdate.setFont(new Font("Arial", Font.PLAIN, 15));
		lblBirthdate.setBounds(384, 155, 125, 26);
		panel_3.add(lblBirthdate);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEmail.setBounds(384, 224, 125, 26);
		panel_3.add(lblEmail);
		
		txtEmail = new JTextField(getUserInfo(studentId).getEmail());
		txtEmail.setFont(new Font("Arial", Font.PLAIN, 20));
		txtEmail.setColumns(10);
		txtEmail.setBounds(384, 246, 350, 39);
		panel_3.add(txtEmail);
		
		JLabel lblYearLevel = new JLabel("Year Level");
		lblYearLevel.setFont(new Font("Arial", Font.PLAIN, 15));
		lblYearLevel.setBounds(384, 297, 125, 26);
		panel_3.add(lblYearLevel);
		
		ArrayList<String> program = getProgram();
		
		String progam = getStudentInfo(studentId).getDepartment();
		
		cbProgram = new JComboBox<String>();
		cbProgram.setFont(new Font("Arial", Font.PLAIN, 15));
		cbProgram.setBounds(28, 320, 350, 39);
		panel_3.add(cbProgram);
		
		for(String p:program) {
			cbProgram.addItem(p);
		}
		
		cbProgram.setSelectedItem(progam);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setFont(new Font("Arial", Font.PLAIN, 15));
		lblPassword.setBounds(28, 371, 125, 26);
		panel_3.add(lblPassword);
		
		JButton btnAddSubject = new JButton("Update");
		btnAddSubject.addActionListener(new ActionListener() {
			ManageStudents manage = new ManageStudents(user);
			public void actionPerformed(ActionEvent arg0) {
				editStudent(user.getUser_id(), studentId);
				manage.setVisible(true);
				setVisible(false);
				
			}
		});
		btnAddSubject.setForeground(Color.WHITE);
		btnAddSubject.setFont(new Font("Arial", Font.BOLD, 18));
		btnAddSubject.setBackground(Color.BLUE);
		btnAddSubject.setBounds(565, 393, 169, 39);
		panel_3.add(btnAddSubject);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(28, 393, 350, 39);
		panel_3.add(passwordField);
		
		spYear = new JSpinner();
		spYear.setFont(new Font("Arial", Font.PLAIN, 20));
		spYear.setBounds(384, 320, 350, 39);
		panel_3.add(spYear);
		spYear.setValue(getStudentInfo(studentId).getYear_level());
		
		cbMonth = new JComboBox<String>();
		cbMonth.setBounds(388, 178, 135, 39);
		panel_3.add(cbMonth);
		
		String[] month = {"","January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		
		for(int i = 0; i < month.length; i++) {
			cbMonth.addItem(month[i]);
		}
		
		cbDay = new JComboBox<String>();
		cbDay.setBounds(533, 178, 88, 39);
		panel_3.add(cbDay);
		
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
		cbYear.setBounds(631, 178, 103, 39);
		panel_3.add(cbYear);
		for(int i = 1920; i <= 2026; i++) {
			cbYear.addItem(String.valueOf(i));
		}
		
		setBirthdateFields(getStudentInfo(studentId).getBirthdate());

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
	
	public void editStudent(String id, String student_id) {
		String first_name = txtFirstName.getText();
		String last_name = txtLastName.getText();
		String middle_name = txtMiddleName.getText();
		String contact_number = txtContactNumber.getText();
		String email = txtEmail.getText();
		String program = (String) cbProgram.getSelectedItem();
		String birthDate = (String) cbMonth.getSelectedItem() + " " + (String) cbDay.getSelectedItem() + ", " + (String) cbYear.getSelectedItem();
		int year_level = (int) spYear.getValue();
		String new_password = new String(passwordField.getPassword());
		String action = "Updated Student Values";
		
		try {
			con.connect();
			String update = "UPDATE `student` SET `first_name`=?,`last_name`=?,`middle_name`=?,"
							+ "`contact_number`=?,`birthdate`=?,`department`=?,`year_level`=? WHERE `student_id` = ?";
			PreparedStatement prep = con.con.prepareStatement(update);
			prep.setString(1, first_name);
			prep.setString(2, last_name);
			prep.setString(3, middle_name);
			prep.setString(4, contact_number);
			prep.setString(5, birthDate);
			prep.setString(6, program);
			prep.setInt(7, year_level);
			prep.setString(8, student_id);
			prep.execute();
			
			if(!new_password.isEmpty()) {
				String updateUser = "UPDATE `users` SET `password_hash`=?,"
						+ "`email`=? WHERE `user_id` = ?";
				PreparedStatement prepUser = con.con.prepareStatement(updateUser);
				prepUser.setString(1, generateHash(new_password));
				prepUser.setString(2, email);
				prepUser.setString(3, student_id);
				prepUser.execute();
			} else {
				String updateUser = "UPDATE `users` SET " + "`email`=? WHERE `user_id` = ?";
				PreparedStatement prepUser = con.con.prepareStatement(updateUser);
				prepUser.setString(1, email);
				prepUser.setString(2, student_id);
				prepUser.execute();
			}
			
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action);
			prepLog.execute();
			
			JOptionPane.showMessageDialog(this, "You have successfully edited " + student_id);
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public Students getStudentInfo(String id) {
		Students student = new Students();
		try {
			con.connect();
			String select = "SELECT * FROM student WHERE student_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				student.setFirst_name(result.getString("first_name"));
				student.setLast_name(result.getString("last_name"));
				student.setMiddle_name(result.getString("middle_name"));
				student.setContact_number(result.getString("contact_number"));
				student.setDepartment(result.getString("department"));
				student.setBirthdate(result.getString("birthdate"));
				student.setYear_level(result.getInt("year_level"));
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		return student;
	}
	
	public Users getUserInfo(String id) {
		Users user = new Users();
		try {
			con.connect();
			String select = "SELECT * FROM users where user_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				user.setEmail(result.getString("email"));
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		return user;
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
	
	public void setBirthdateFields(String birthdate) {
	    if (birthdate == null || birthdate.isEmpty()) return;

	    String[] parts = birthdate.split(" ");
	    if (parts.length < 3) return;

	    String month = parts[0];
	    String day = parts[1].replace(",", "");
	    String year = parts[2];

	    cbMonth.setSelectedItem(month); 
	    cbDay.setSelectedItem(day);    
	    cbYear.setSelectedItem(year);
	}
	
}
