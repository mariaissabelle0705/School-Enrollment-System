package Registrar.AddUpdateDelete;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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
import variables.Users;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class EditAccount extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUserId;
	private JTextField txtRole;
	private JTextField txtEmail;
	DbConnect con = new DbConnect();
	private JComboBox<String> cbStatus = new JComboBox<String>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EditAccount frame = new EditAccount(new Users(), new String());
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
	public EditAccount(Users user, String userId) {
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
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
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
		
		
		JLabel lblApprove = new JLabel("Approve");
		lblApprove.setBackground(new Color(240, 240, 240));
		lblApprove.setBounds(-4, 0, 170, 41);
		approvePanel.add(lblApprove);
		lblApprove.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-add-properties-24.png"));
		lblApprove.setHorizontalAlignment(SwingConstants.CENTER);
		lblApprove.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel accountsPanel = new JPanel();
		accountsPanel.setBackground(new Color(128, 128, 255));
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
		
		JLabel lblAddAcc = new JLabel("Edit Account");
		lblAddAcc.setFont(new Font("Arial", Font.BOLD, 28));
		lblAddAcc.setBounds(28, 24, 219, 39);
		panel_3.add(lblAddAcc);
		
		txtUserId = new JTextField(userId);
		txtUserId.setEditable(false);
		txtUserId.setFont(new Font("Arial", Font.PLAIN, 20));
		txtUserId.setColumns(10);
		txtUserId.setBounds(28, 103, 350, 39);
		panel_3.add(txtUserId);
		
		JLabel lblUserId = new JLabel("User ID");
		lblUserId.setFont(new Font("Arial", Font.PLAIN, 15));
		lblUserId.setBounds(28, 78, 125, 26);
		panel_3.add(lblUserId);
		
		JLabel lblRole_1 = new JLabel("Role");
		lblRole_1.setFont(new Font("Arial", Font.PLAIN, 15));
		lblRole_1.setBounds(388, 78, 125, 26);
		panel_3.add(lblRole_1);
		
		txtRole = new JTextField(getUserInfo(userId).getRole());
		txtRole.setFont(new Font("Arial", Font.PLAIN, 20));
		txtRole.setColumns(10);
		txtRole.setBounds(388, 103, 350, 39);
		panel_3.add(txtRole);
		
		txtEmail = new JTextField(getUserInfo(userId).getEmail());
		txtEmail.setFont(new Font("Arial", Font.PLAIN, 20));
		txtEmail.setColumns(10);
		txtEmail.setBounds(28, 184, 350, 39);
		panel_3.add(txtEmail);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Arial", Font.PLAIN, 15));
		lblEmail.setBounds(28, 159, 125, 26);
		panel_3.add(lblEmail);
		
		JLabel lblStatus = new JLabel("Status");
		lblStatus.setFont(new Font("Arial", Font.PLAIN, 15));
		lblStatus.setBounds(388, 159, 125, 26);
		panel_3.add(lblStatus);
		
		JButton btnAddSubject = new JButton("Update");
		btnAddSubject.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				edit(user.getUser_id(), userId);
				ManageAccounts acc = new ManageAccounts(user);
				acc.setVisible(true);
				setVisible(false);
			}
		});
		btnAddSubject.setForeground(Color.WHITE);
		btnAddSubject.setFont(new Font("Arial", Font.BOLD, 18));
		btnAddSubject.setBackground(Color.BLUE);
		btnAddSubject.setBounds(569, 398, 169, 39);
		panel_3.add(btnAddSubject);
		
		cbStatus = new JComboBox<String>();
		cbStatus.setFont(new Font("Arial", Font.PLAIN, 20));
		cbStatus.setModel(new DefaultComboBoxModel(new String[] {"Active", "Inactive"}));
		cbStatus.setBounds(388, 184, 350, 39);
		panel_3.add(cbStatus);
		
		cbStatus.setSelectedItem(getUserInfo(userId).getStatus());

	}
	
	public void edit(String id, String UserId) {
		String role = txtRole.getText();
		String email = txtEmail.getText();
		String status = (String) cbStatus.getSelectedItem();
		String action = "Edited User ";
		
		try {
			con.connect();
			String update = "UPDATE `users` SET `role`=?,`email`=?,"
					+ "`status`=? WHERE user_id = ?";
			PreparedStatement prep = con.con.prepareStatement(update);
			prep.setString(1, role);
			prep.setString(2, email);
			prep.setString(3, status);
			prep.setString(4, UserId);
			prep.execute();
			
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action + UserId);
			prepLog.execute();
			
			JOptionPane.showMessageDialog(this, "You have successfully edited " + UserId);
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public Users getUserInfo(String UserId) {
		Users user = new Users();
		try {
			con.connect();
			String select = "SELECT * FROM users where user_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, UserId);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				user.setEmail(result.getString("email"));
				user.setRole(result.getString("role"));
				user.setStatus(result.getString("status"));
			}
		} catch(Exception e){
			e.printStackTrace();
		}
		return user;
	}
}
