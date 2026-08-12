package Registrar;
import java.awt.Color;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import Main.DbConnect;
import Main.LogIn;
import Registrar.AddUpdateDelete.RegisterFaculty;
import variables.Users;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;

public class HomeRegistrar extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	DbConnect con = new DbConnect();
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HomeRegistrar frame = new HomeRegistrar(new Users());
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
	public HomeRegistrar(Users user) {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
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
		
		
		JLabel lblFullName = new JLabel(getName(user.getUser_id()));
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
		homePanel.setBackground(new Color(128, 128, 255));
		homePanel.setBounds(0, 22, 226, 47);
		panel_1.add(homePanel);
		homePanel.setLayout(null);
		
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
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 1029, 76);
		panel.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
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
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(233, 78, 791, 485);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 10, 759, 465);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblDashboard = new JLabel("Dashboard");
		lblDashboard.setFont(new Font("Arial", Font.BOLD, 28));
		lblDashboard.setBounds(28, 24, 219, 39);
		panel_3.add(lblDashboard);
		
		JLabel lblstSemesterSchool = new JLabel("1st Semester, School Year 2025-2026");
		lblstSemesterSchool.setFont(new Font("Arial", Font.PLAIN, 15));
		lblstSemesterSchool.setBounds(28, 52, 271, 39);
		panel_3.add(lblstSemesterSchool);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		panel_4.setBounds(19, 101, 118, 132);
		panel_3.add(panel_4);
		panel_4.setLayout(null);
		
		JLabel lblEnrolled = new JLabel("Enrolled");
		lblEnrolled.setBounds(10, 5, 76, 32);
		panel_4.add(lblEnrolled);
		lblEnrolled.setFont(new Font("Arial", Font.PLAIN, 13));
		
		JLabel lblStudents_1 = new JLabel("Students");
		lblStudents_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblStudents_1.setBounds(10, 22, 76, 32);
		panel_4.add(lblStudents_1);
		
		String enrollCount = getStudentCount();
		JLabel lblEnrollCount = new JLabel(enrollCount);
		lblEnrollCount.setBounds(10, 50, 60, 39);
		panel_4.add(lblEnrollCount);
		lblEnrollCount.setFont(new Font("Arial", Font.BOLD, 28));
		
		JPanel panel_4_1 = new JPanel();
		panel_4_1.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		panel_4_1.setBounds(539, 101, 197, 335);
		panel_3.add(panel_4_1);
		panel_4_1.setLayout(null);
		
		JLabel lblDashboard_1_1 = new JLabel("Recent Activity");
		lblDashboard_1_1.setFont(new Font("Arial", Font.BOLD, 18));
		lblDashboard_1_1.setBounds(12, 8, 150, 32);
		panel_4_1.add(lblDashboard_1_1);
		
		table = new JTable();
		table.setShowVerticalLines(false);
		table.setFont(new Font("Arial", Font.PLAIN, 12));
		table.setRowSelectionAllowed(false);
		table.setBorder(null);
		table.setBackground(new Color(240, 240, 240));
		table.setBounds(12, 42, 175, 283);
		panel_4_1.add(table);
		
//		JScrollPane scrollPane = new JScrollPane(table);
//		scrollPane.setBounds(12, 42, 175, 283);
//		panel_4_1.add(scrollPane);
		
		JPanel panel_4_2 = new JPanel();
		panel_4_2.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		panel_4_2.setBounds(149, 101, 118, 132);
		panel_3.add(panel_4_2);
		panel_4_2.setLayout(null);
		
		JLabel lblActive = new JLabel("Active");
		lblActive.setFont(new Font("Arial", Font.PLAIN, 13));
		lblActive.setBounds(10, 5, 76, 32);
		panel_4_2.add(lblActive);
		
		JLabel lblFaculty = new JLabel("Faculty");
		lblFaculty.setFont(new Font("Arial", Font.PLAIN, 13));
		lblFaculty.setBounds(10, 22, 76, 32);
		panel_4_2.add(lblFaculty);
		
		String facultyCount = getFacultyCount();
		JLabel lblFacCount = new JLabel(facultyCount);
		lblFacCount.setFont(new Font("Arial", Font.BOLD, 28));
		lblFacCount.setBounds(10, 50, 60, 39);
		panel_4_2.add(lblFacCount);
		
		JLabel Department = new JLabel("across " + deptCount());
		Department.setFont(new Font("Arial", Font.PLAIN, 12));
		Department.setBounds(10, 85, 76, 32);
		panel_4_2.add(Department);
		
		JLabel lblDepartments = new JLabel("departments");
		lblDepartments.setFont(new Font("Arial", Font.PLAIN, 12));
		lblDepartments.setBounds(10, 100, 76, 32);
		panel_4_2.add(lblDepartments);
		
		JPanel panel_4_3 = new JPanel();
		panel_4_3.setBackground(new Color(254, 231, 186));
		panel_4_3.setBorder(new LineBorder(new Color(255, 128, 64), 1, true));
		panel_4_3.setBounds(279, 101, 118, 132);
		panel_3.add(panel_4_3);
		panel_4_3.setLayout(null);
		
		JLabel lblPending = new JLabel("Pending");
		lblPending.setForeground(new Color(255, 99, 23));
		lblPending.setFont(new Font("Arial", Font.PLAIN, 13));
		lblPending.setBounds(10, 5, 76, 32);
		panel_4_3.add(lblPending);
		
		JLabel lblApprovals = new JLabel("Approvals");
		lblApprovals.setForeground(new Color(255, 99, 23));
		lblApprovals.setFont(new Font("Arial", Font.PLAIN, 13));
		lblApprovals.setBounds(10, 22, 76, 32);
		panel_4_3.add(lblApprovals);
		
		String enrollCnt = getEnrollCount();
		JLabel lblPendingCount = new JLabel(enrollCnt);
		lblPendingCount.setForeground(new Color(255, 99, 23));
		lblPendingCount.setFont(new Font("Arial", Font.BOLD, 28));
		lblPendingCount.setBounds(10, 50, 60, 39);
		panel_4_3.add(lblPendingCount);
		
		JLabel lblNeedsReview = new JLabel("needs review");
		lblNeedsReview.setForeground(new Color(255, 99, 23));
		lblNeedsReview.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNeedsReview.setBounds(10, 85, 76, 32);
		panel_4_3.add(lblNeedsReview);
		
		JPanel panel_4_4 = new JPanel();
		panel_4_4.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		panel_4_4.setBounds(409, 101, 118, 132);
		panel_3.add(panel_4_4);
		panel_4_4.setLayout(null);
		
		JLabel lblOpen = new JLabel("Open");
		lblOpen.setFont(new Font("Arial", Font.PLAIN, 13));
		lblOpen.setBounds(10, 5, 76, 32);
		panel_4_4.add(lblOpen);
		
		JLabel lblSections_1 = new JLabel("Sections");
		lblSections_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblSections_1.setBounds(10, 22, 76, 32);
		panel_4_4.add(lblSections_1);
		
		JLabel lblSectionCount = new JLabel(String.valueOf(sectionCount()));
		lblSectionCount.setFont(new Font("Arial", Font.BOLD, 28));
		lblSectionCount.setBounds(10, 50, 60, 39);
		panel_4_4.add(lblSectionCount);
		
		JPanel panel_4_5 = new JPanel();
		panel_4_5.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		panel_4_5.setBounds(19, 249, 508, 187);
		panel_3.add(panel_4_5);
		panel_4_5.setLayout(null);
		
		JLabel lblEnrollmentByProgram = new JLabel("Enrollment By Program");
		lblEnrollmentByProgram.setFont(new Font("Arial", Font.BOLD, 18));
		lblEnrollmentByProgram.setBounds(12, 8, 216, 32);
		panel_4_5.add(lblEnrollmentByProgram);
		
		JPanel panelprograms = new JPanel();
		panelprograms.setBounds(10, 42, 488, 135);
		panel_4_5.add(panelprograms);
		panelprograms.setLayout(null);
		
		JLabel picture = new JLabel("BEED");
		picture.setBounds(6, 111, 33, 14);
		panelprograms.add(picture);
		picture.setHorizontalAlignment(SwingConstants.CENTER);
		picture.setFont(new Font("Arial", Font.PLAIN, 12));
		
		JLabel lblNewLabel_1 = new JLabel("BSA");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_1.setBounds(45, 112, 33, 14);
		panelprograms.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("BSBA");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_2.setBounds(84, 112, 33, 14);
		panelprograms.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("BSN");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_3.setBounds(123, 112, 33, 14);
		panelprograms.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("BSCE");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_4.setBounds(162, 112, 33, 14);
		panelprograms.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("BSCPE");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_5.setBounds(201, 112, 51, 14);
		panelprograms.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("BSCrim");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_6.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_6.setBounds(258, 111, 56, 14);
		panelprograms.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("BSCS");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_7.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_7.setBounds(320, 112, 33, 14);
		panelprograms.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("BSED");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_8.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_8.setBounds(359, 112, 33, 14);
		panelprograms.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("BSHM");
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_9.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_9.setBounds(398, 112, 40, 14);
		panelprograms.add(lblNewLabel_9);
		
		JLabel lblNewLabel_10 = new JLabel("BSIT");
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_10.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel_10.setBounds(444, 112, 33, 14);
		panelprograms.add(lblNewLabel_10);

		Map<String, Integer> programCounts = getProgramCounts();
		int maxCount = Collections.max(programCounts.values());
		if (maxCount == 0) maxCount = 1;

		int barWidth = 24;
		int maxBarHeight = 77; 
		int bottomY = 29 + maxBarHeight; 

		int[] xPositions = {13, 53, 92, 132, 173, 222, 275, 328, 370, 410, 450};
		String[] programs = {"BEED","BSA","BSBA","BSN","BSCE","BSCPE","BSCRIM","BSCS","BSED","BSHM","BSIT"};

		for (int i = 0; i < programs.length; i++) {
		    int count = programCounts.getOrDefault(programs[i], 0);
		    int height = (int) Math.round(((double) count / maxCount) * maxBarHeight);
		    if (height < 2) height = 2;

		    JPanel bar = new JPanel();
		    bar.setBackground(Color.BLUE);
		    bar.setBounds(xPositions[i] - 2, bottomY - height, barWidth, height);
		    panelprograms.add(bar);
		}
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 42, 486, 135);
		panel_4_5.add(scrollPane);
		
		JButton btnLogOut = new JButton("Log Out");
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LogIn login  = new LogIn();
				login.setVisible(true);
				setVisible(false);
			}
		});
		btnLogOut.setFont(new Font("Arial", Font.BOLD, 15));
		btnLogOut.setBackground(Color.WHITE);
		btnLogOut.setBounds(624, 25, 112, 50);
		panel_3.add(btnLogOut);
		
		getLogs();

	}
	
	public String getFacultyCount() {
		try {
			con.connect();
			String select = "SELECT COUNT(*) FROM faculty where faculty_id LIKE ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, "F%");
			ResultSet result = prep.executeQuery();
			int count = 0;
			if(result.next()) {
				count = result.getInt(1);
			}
			return String.format("%02d",count);
		} catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	public String getStudentCount() {
		
		try {
			con.connect();
			String select = "SELECT COUNT(*) FROM student where student_id LIKE ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, "26%");
			ResultSet result = prep.executeQuery();
			int count = 0;
			if(result.next()) {
				count = result.getInt(1);
			}
			return String.format("%02d",count);
		} catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	public String getEnrollCount() {
		int resultInt = 0;
		try {
			String select = "SELECT COUNT(*) FROM enrollment WHERE status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, "Pending Approval");
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				resultInt =  result.getInt(1);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return String.format("%02d",resultInt);
	}
	
	public String getName(String user) {
		String name = "";
		try {
			con.connect();
			String select = "SELECT * FROM registrar WHERE registrar_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, user);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				name = result.getString("last_name") + ", " + result.getString("first_name");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return name;
	}
	
	public int sectionCount() {
		int resultInt = 0;
		try {
			String select = "SELECT COUNT(*) FROM sections";
			PreparedStatement prep = con.con.prepareStatement(select);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				resultInt =  result.getInt(1);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return resultInt;
	}
	
	public int deptCount() {
		int resultInt = 0;
		try {
			String select = "SELECT COUNT(*) FROM program";
			PreparedStatement prep = con.con.prepareStatement(select);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				resultInt =  result.getInt(1);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return resultInt;
	}
	
	public void getLogs() {
		try {
			DefaultTableModel model = new DefaultTableModel();
			model.addColumn("");
			model.addColumn("");
			con.connect();
			int count = 0;
			String selectCount = "SELECT COUNT(*) FROM logs";
			PreparedStatement prepCount = con.con.prepareStatement(selectCount);
			ResultSet resultCount = prepCount.executeQuery();
			if(resultCount.next()) {
				count = resultCount.getInt(1) + 6;
			}
			
			String select = "SELECT * FROM logs WHERE log_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			
			int rowCount = count - 8;
			
			for(int i = count; i > rowCount; i--) {
				prep.setInt(1, i);
				ResultSet result = prep.executeQuery();
				if(result.next()) {
					String id = "<html><b>" + result.getString("user_id")+":" + "</b></html>";
					model.addRow(new Object[] {
						id,
						result.getString("action")
					});
				}
				
			}
			
			table.setModel(model);
			table.setRowHeight(35);
			table.getColumnModel().getColumn(0).setMaxWidth(50);
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public Map<String, Integer> getProgramCounts() {
		Map<String, Integer> counts = new LinkedHashMap<>();
	    String[] programs = {"BEED","BSA","BSBA","BSN","BSCE","BSCPE","BSCRIM","BSCS","BSED","BSHM","BSIT"};
		try {
			con.connect();
			String select = "SELECT COUNT(*) FROM student s JOIN program p ON "
					+ "p.program_name = s.department WHERE p.program_code = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			for (String code : programs) {
	            prep.setString(1, code);
	            ResultSet result = prep.executeQuery();
	            int count = 0;
	            if (result.next()) {
	                count = result.getInt(1);
	            }
	            counts.put(code, count);
	        }
			
		} catch(Exception e){
			e.printStackTrace();
		}
		
		return counts;
	}
}
