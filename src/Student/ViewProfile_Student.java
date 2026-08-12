package Student;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import Faculty.ViewProfile_Faculty;
import Main.DbConnect;
import Main.LogIn;
import variables.Students;
import variables.Users;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ViewProfile_Student extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	DbConnect con = new DbConnect();
	private JTextField txtFirstName;
	private JTextField txtLastName;
	private JTextField txtMiddleName;
	private JTextField txtBirthdate;
	private JTextField txtContact;
	private JTextField txtEmail;
	private JTextField txtProgram;
	private JTextField txtYearLevel;
	private Users user;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewProfile_Student frame = new ViewProfile_Student(new Users());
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
	public ViewProfile_Student(Users user) {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		this.user = user;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(470, 250, 1033, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(0, 0, 160));
		panel.setBounds(-5, 0, 1029, 76);
		contentPane.add(panel);
		
		JLabel lblSchoolName = new JLabel("Nexus University");
		lblSchoolName.setHorizontalAlignment(SwingConstants.LEFT);
		lblSchoolName.setForeground(Color.WHITE);
		lblSchoolName.setFont(new Font("Arial", Font.PLAIN, 25));
		lblSchoolName.setBounds(29, 23, 198, 30);
		panel.add(lblSchoolName);
		
		String name = userStudent(user.getUser_id()).getLast_name() + ", " + userStudent(user.getUser_id()).getFirst_name() + " " + userStudent(user.getUser_id()).getMiddle_name();
		JLabel lblFullName = new JLabel(name);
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
				MainDashboard main = new MainDashboard(user);
				main.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblHome = new JLabel("Home");
		lblHome.setBounds(25, 10, 82, 24);
		homePanel.add(lblHome);
		lblHome.setVerticalAlignment(SwingConstants.TOP);
		lblHome.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-home-24.png"));
		lblHome.setForeground(new Color(0, 0, 0));
		lblHome.setFont(new Font("Arial", Font.PLAIN, 20));
		lblHome.setHorizontalAlignment(SwingConstants.LEFT);
		
		JPanel schedulePanel = new JPanel();
		schedulePanel.setLayout(null);
		schedulePanel.setBounds(0, 73, 226, 47);
		panel_1.add(schedulePanel);
		schedulePanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				StudentSchedule studentSched = new StudentSchedule(user);
				studentSched.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblSchedule = new JLabel("Schedule");
		lblSchedule.setBounds(20, 6, 122, 34);
		schedulePanel.add(lblSchedule);
		lblSchedule.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-calendar-24.png"));
		lblSchedule.setHorizontalAlignment(SwingConstants.CENTER);
		lblSchedule.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel gradePanel = new JPanel();
		gradePanel.setLayout(null);
		gradePanel.setBounds(0, 124, 226, 47);
		panel_1.add(gradePanel);
		gradePanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ViewGrades viewGrades = new ViewGrades(user);
				viewGrades.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
		JLabel lblGrades = new JLabel("Grades");
		lblGrades.setBounds(-12, 3, 170, 41);
		gradePanel.add(lblGrades);
		lblGrades.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblGrades.setHorizontalAlignment(SwingConstants.CENTER);
		lblGrades.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel enrollPanel = new JPanel();
		enrollPanel.setBackground(new Color(240, 240, 240));
		enrollPanel.setLayout(null);
		enrollPanel.setBounds(0, 175, 226, 47);
		panel_1.add(enrollPanel);
		enrollPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				EnrollSubjects enroll = new EnrollSubjects(user);
				enroll.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblEnroll = new JLabel("Enroll");
		lblEnroll.setBounds(-19, 3, 170, 41);
		enrollPanel.add(lblEnroll);
		lblEnroll.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-add-properties-24.png"));
		lblEnroll.setHorizontalAlignment(SwingConstants.CENTER);
		lblEnroll.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel homePanel_1_1_1_1 = new JPanel();
		homePanel_1_1_1_1.setBackground(new Color(128, 128, 255));
		homePanel_1_1_1_1.setLayout(null);
		homePanel_1_1_1_1.setBounds(0, 226, 226, 47);
		panel_1.add(homePanel_1_1_1_1);
		
		JLabel lblProfile = new JLabel("Profile");
		lblProfile.setBounds(-15, 3, 170, 41);
		homePanel_1_1_1_1.add(lblProfile);
		lblProfile.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-person-24.png"));
		lblProfile.setHorizontalAlignment(SwingConstants.CENTER);
		lblProfile.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(233, 78, 791, 485);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 10, 759, 465);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblFullNameProfile = new JLabel(userStudent(user.getUser_id()).getFirst_name() + " " + userStudent(user.getUser_id()).getLast_name());
		lblFullNameProfile.setFont(new Font("Arial", Font.BOLD, 28));
		lblFullNameProfile.setBounds(130, 31, 219, 39);
		panel_3.add(lblFullNameProfile);
		
		JLabel lblId = new JLabel(user.getUser_id());
		lblId.setFont(new Font("Arial", Font.PLAIN, 15));
		lblId.setBounds(130, 58, 271, 39);
		panel_3.add(lblId);
		
		JButton btnNewButton = new JButton("Save Edit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				update(user.getUser_id());
			}
		});
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(0, 0, 255));
		btnNewButton.setFont(new Font("Arial", Font.BOLD, 18));
		btnNewButton.setBounds(613, 403, 125, 39);
		panel_3.add(btnNewButton);
		
		
		txtFirstName = new JTextField(userStudent(user.getUser_id()).getFirst_name());
		txtFirstName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtFirstName.setBounds(32, 130, 350, 39);
		panel_3.add(txtFirstName);
		txtFirstName.setColumns(10);
		
		txtLastName = new JTextField(userStudent(user.getUser_id()).getLast_name());
		txtLastName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtLastName.setColumns(10);
		txtLastName.setBounds(388, 130, 350, 39);
		panel_3.add(txtLastName);
		
		txtMiddleName = new JTextField(userStudent(user.getUser_id()).getMiddle_name());
		txtMiddleName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtMiddleName.setColumns(10);
		txtMiddleName.setBounds(32, 202, 350, 39);
		panel_3.add(txtMiddleName);
		
		txtBirthdate = new JTextField(userStudent(user.getUser_id()).getBirthdate());
		txtBirthdate.setFont(new Font("Arial", Font.PLAIN, 20));
		txtBirthdate.setColumns(10);
		txtBirthdate.setBounds(388, 202, 350, 39);
		panel_3.add(txtBirthdate);
		
		txtContact = new JTextField(userStudent(user.getUser_id()).getContact_number());
		txtContact.setFont(new Font("Arial", Font.PLAIN, 20));
		txtContact.setColumns(10);
		txtContact.setBounds(32, 270, 350, 39);
		panel_3.add(txtContact);
		
		txtEmail = new JTextField(user.getEmail());
		txtEmail.setFont(new Font("Arial", Font.PLAIN, 20));
		txtEmail.setColumns(10);
		txtEmail.setBounds(388, 270, 350, 39);
		panel_3.add(txtEmail);
		
		txtProgram = new JTextField(userStudent(user.getUser_id()).getDepartment());
		txtProgram.setEditable(false);
		txtProgram.setFont(new Font("Arial", Font.PLAIN, 20));
		txtProgram.setColumns(10);
		txtProgram.setBounds(32, 344, 350, 39);
		panel_3.add(txtProgram);
		
		String yearLevel = String.valueOf(userStudent(user.getUser_id()).getYear_level());
		txtYearLevel = new JTextField(yearLevel);
		txtYearLevel.setFont(new Font("Arial", Font.PLAIN, 20));
		txtYearLevel.setEditable(false);
		txtYearLevel.setColumns(10);
		txtYearLevel.setBounds(388, 344, 350, 39);
		panel_3.add(txtYearLevel);
		
		JLabel lblFirstName = new JLabel("First Name");
		lblFirstName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblFirstName.setBounds(32, 107, 125, 26);
		panel_3.add(lblFirstName);
		
		JLabel lblLastName = new JLabel("Last Name");
		lblLastName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblLastName.setBounds(388, 107, 125, 26);
		panel_3.add(lblLastName);
		
		JLabel lblMiddlename = new JLabel("Middle Name");
		lblMiddlename.setFont(new Font("Arial", Font.PLAIN, 15));
		lblMiddlename.setBounds(32, 179, 125, 26);
		panel_3.add(lblMiddlename);
		
		JLabel lblBirthdate = new JLabel("Birthdate");
		lblBirthdate.setFont(new Font("Arial", Font.PLAIN, 15));
		lblBirthdate.setBounds(388, 179, 125, 26);
		panel_3.add(lblBirthdate);
		
		JLabel lblContactNumber = new JLabel("Contact Number");
		lblContactNumber.setFont(new Font("Arial", Font.PLAIN, 15));
		lblContactNumber.setBounds(32, 248, 125, 26);
		panel_3.add(lblContactNumber);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEmail.setBounds(388, 248, 125, 26);
		panel_3.add(lblEmail);
		
		JLabel lblProgram = new JLabel("Program");
		lblProgram.setFont(new Font("Arial", Font.PLAIN, 15));
		lblProgram.setBounds(32, 321, 125, 26);
		panel_3.add(lblProgram);
		
		JLabel lblYearLevel = new JLabel("Year Level");
		lblYearLevel.setFont(new Font("Arial", Font.PLAIN, 15));
		lblYearLevel.setBounds(388, 321, 125, 26);
		panel_3.add(lblYearLevel);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(new Color(128, 128, 255));
		panel_4.setBounds(35, 22, 77, 71);
		panel_3.add(panel_4);
		panel_4.setLayout(null);
		
		JLabel lblInitials = new JLabel(String.valueOf(userStudent(user.getUser_id()).getFirst_name().charAt(0)) + String.valueOf(userStudent(user.getUser_id()).getLast_name().charAt(0)));
		lblInitials.setHorizontalAlignment(SwingConstants.CENTER);
		lblInitials.setBounds(10, 10, 57, 56);
		panel_4.add(lblInitials);
		lblInitials.setFont(new Font("Arial", Font.BOLD, 28));
		
		JButton btnLogOut = new JButton("Log Out");
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LogIn login = new LogIn();
				login.setVisible(true);
				setVisible(false);
			}
		});
		btnLogOut.setForeground(Color.BLACK);
		btnLogOut.setFont(new Font("Arial", Font.BOLD, 18));
		btnLogOut.setBackground(Color.WHITE);
		btnLogOut.setBounds(474, 403, 125, 39);
		panel_3.add(btnLogOut);

	}
	
	public Students userStudent(String id) {
		Students student = new Students();
		try {
			con.connect();
			String select = "SELECT * FROM student where student_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				student.setFirst_name(result.getString("first_name"));
				student.setLast_name(result.getString("last_name"));
				student.setMiddle_name(result.getString("middle_name"));
				student.setContact_number(result.getString("contact_number"));
				student.setBirthdate(result.getString("birthdate"));
				student.setDepartment(result.getString("department"));
				student.setYear_level(result.getInt("year_level"));
				
			}
			return student;
		} catch(Exception e){
			e.printStackTrace();
			return null;
		}
		
	}
	
	public void update(String id) {
		String firstName = txtFirstName.getText();
		String lastName = txtLastName.getText();
		String middleName = txtMiddleName.getText();
		String contact = txtContact.getText();
		String birthDate = txtBirthdate.getText();
		String email = txtEmail.getText();
		String action = "Edited Profile Values";
		
		try {
			con.connect();
			String update = "UPDATE `student` SET `first_name`= ?,`last_name`=?,`middle_name`=?,"
						+ "`contact_number`=?,`birthdate`=? WHERE student_id LIKE ?";
			
			String updateUserMail = "UPDATE `users` SET `email`=? WHERE user_id = ?";
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepUser = con.con.prepareStatement(updateUserMail);
			prepUser.setString(1, email);
			prepUser.setString(2, id);
			prepUser.execute();
			user.setEmail(email);
			
			PreparedStatement prep = con.con.prepareStatement(update);
			prep.setString(1, firstName);
			prep.setString(2, lastName);
			prep.setString(3, middleName);
			prep.setString(4, contact);
			prep.setString(5, birthDate);
			prep.setString(6, id);
			prep.execute();
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action);
			prepLog.execute();
			
			
			JOptionPane.showMessageDialog(this, "You have successfully edited your Information");
		} catch(Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Failed to Edit, Please try again", "Edit", JOptionPane.ERROR_MESSAGE);
		}
		
	}
	
	
}
