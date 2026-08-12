package Student;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import Main.DbConnect;
import variables.Students;
import variables.Users;

import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JTable;

public class MainDashboard extends JFrame {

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
					MainDashboard frame = new MainDashboard(new Users());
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
	public MainDashboard(Users user) {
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
		homePanel.setBackground(new Color(128, 128, 255));
		homePanel.setBounds(0, 22, 226, 47);
		panel_1.add(homePanel);
		homePanel.setLayout(null);
		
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
		
		JPanel enrollPane = new JPanel();
		enrollPane.setLayout(null);
		enrollPane.setBounds(0, 175, 226, 47);
		panel_1.add(enrollPane);
		enrollPane.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				EnrollSubjects enroll = new EnrollSubjects(user);
				enroll.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblEnroll = new JLabel("Enroll");
		lblEnroll.setBounds(-19, 3, 170, 41);
		enrollPane.add(lblEnroll);
		lblEnroll.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-add-properties-24.png"));
		lblEnroll.setHorizontalAlignment(SwingConstants.CENTER);
		lblEnroll.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel profilePanel = new JPanel();
		profilePanel.setLayout(null);
		profilePanel.setBounds(0, 226, 226, 47);
		panel_1.add(profilePanel);
		profilePanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ViewProfile_Student studentProfile = new ViewProfile_Student(user);
				studentProfile.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblProfile = new JLabel("Profile");
		lblProfile.setBounds(-15, 3, 170, 41);
		profilePanel.add(lblProfile);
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
		
		JLabel lblClassSchedTag = new JLabel("Welcome Back, " + userStudent(user.getUser_id()).getFirst_name());
		lblClassSchedTag.setFont(new Font("Arial", Font.BOLD, 28));
		lblClassSchedTag.setBounds(23, 23, 382, 39);
		panel_3.add(lblClassSchedTag);
		
		JLabel lblDepartment = new JLabel(userStudent(user.getUser_id()).getDepartment());
		lblDepartment.setFont(new Font("Arial", Font.PLAIN, 15));
		lblDepartment.setBounds(23, 60, 325, 26);
		panel_3.add(lblDepartment);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(new Color(255, 255, 255));
		panel_4.setBounds(30, 106, 219, 100);
		panel_3.add(panel_4);
		panel_4.setLayout(null);
		
		JLabel lblTodaysSchedule_1 = new JLabel("Enrolled Subjects");
		lblTodaysSchedule_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblTodaysSchedule_1.setBounds(18, 10, 182, 26);
		panel_4.add(lblTodaysSchedule_1);
		
		JLabel lblClassSchedTag_1 = new JLabel(String.valueOf(getCountEnroll(user.getUser_id())));
		lblClassSchedTag_1.setBounds(18, 46, 113, 39);
		panel_4.add(lblClassSchedTag_1);
		lblClassSchedTag_1.setFont(new Font("Arial", Font.BOLD, 32));
		
		JPanel panel_4_1 = new JPanel();
		panel_4_1.setBackground(Color.WHITE);
		panel_4_1.setBounds(274, 106, 219, 100);
		panel_3.add(panel_4_1);
		panel_4_1.setLayout(null);
		
		JLabel lblTodaysSchedule_1_1 = new JLabel("Current Average");
		lblTodaysSchedule_1_1.setFont(new Font("Arial", Font.PLAIN, 13));
		lblTodaysSchedule_1_1.setBounds(18, 10, 182, 26);
		panel_4_1.add(lblTodaysSchedule_1_1);
		
		JLabel lblClassSchedTag_1_1 = new JLabel(String.valueOf(getAverage(user.getUser_id())));
		lblClassSchedTag_1_1.setFont(new Font("Arial", Font.BOLD, 32));
		lblClassSchedTag_1_1.setBounds(18, 46, 160, 39);
		panel_4_1.add(lblClassSchedTag_1_1);
		
		JPanel panel_4_2 = new JPanel();
		panel_4_2.setBackground(Color.WHITE);
		panel_4_2.setBounds(518, 106, 219, 100);
		panel_3.add(panel_4_2);
		panel_4_2.setLayout(null);
		
		JLabel lblTodaysSchedule_1_2 = new JLabel("Classes Today");
		lblTodaysSchedule_1_2.setFont(new Font("Arial", Font.PLAIN, 13));
		lblTodaysSchedule_1_2.setBounds(18, 10, 182, 26);
		panel_4_2.add(lblTodaysSchedule_1_2);
		
		
		
		JLabel lblTodaysSchedule = new JLabel("Today's Schedule");
		lblTodaysSchedule.setFont(new Font("Arial", Font.BOLD, 20));
		lblTodaysSchedule.setBounds(23, 235, 325, 26);
		panel_3.add(lblTodaysSchedule);
		
		table = new JTable();
		table.setFont(new Font("Arial", Font.PLAIN, 18));
		table.setShowVerticalLines(false);
		table.setBackground(new Color(255, 255, 255));
		table.setBounds(33, 280, 689, 152);
		panel_3.add(table);
		
		JPanel panel_5 = new JPanel();
		panel_5.setBackground(new Color(0, 0, 160));
		panel_5.setBounds(23, 106, 9, 100);
		panel_3.add(panel_5);
		
		JPanel panel_5_1 = new JPanel();
		panel_5_1.setBackground(new Color(0, 0, 160));
		panel_5_1.setBounds(266, 106, 9, 100);
		panel_3.add(panel_5_1);
		
		JPanel panel_5_2 = new JPanel();
		panel_5_2.setBackground(new Color(0, 0, 160));
		panel_5_2.setBounds(511, 106, 9, 100);
		panel_3.add(panel_5_2);
		
		JPanel panel_6 = new JPanel();
		panel_6.setBackground(new Color(255, 255, 255));
		panel_6.setBounds(23, 269, 709, 173);
		panel_3.add(panel_6);
		
		getSched(user.getUser_id());
		
		JLabel lblClassSchedTag_1_2 = new JLabel(String.valueOf(table.getRowCount()));
		lblClassSchedTag_1_2.setFont(new Font("Arial", Font.BOLD, 32));
		lblClassSchedTag_1_2.setBounds(18, 46, 113, 39);
		panel_4_2.add(lblClassSchedTag_1_2);
		
		JLabel lblNewLabel = new JLabel("_______________________________________________________________________________________");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setForeground(Color.GRAY);
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		lblNewLabel.setBounds(28, 200, 708, 26);
		panel_3.add(lblNewLabel);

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
	
	public int getCountEnroll(String id) {
		int count = 0;
		try {
			con.connect();
			String select = "SELECT COUNT(*) FROM enrollment WHERE student_id = ? AND status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			prep.setString(2, "Approved");
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				count = result.getInt(1);
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	
	public double getAverage(String id) {
		double values = 0;
		double average = 0;
		int count = 0;
		try {
			con.connect();
			String select = "SELECT g.total_grade, e.status FROM enrollment e JOIN grades g ON g.enrollment_id = e.enrollment_id WHERE e.student_id = ? AND e.status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			prep.setString(2, "Approved");
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				values += result.getDouble("total_grade");
				count ++;
			}
			
			average = values/count;
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return average;
	}
	
	
	public void getSched(String id) {
		try {
			DefaultTableModel model = new DefaultTableModel();
			model.addColumn("");
			model.addColumn("");
			con.connect();
			String select = "SELECT sec.section_id, sec.subject_code, sec.schedule, sub.subject_name"
					+ " FROM sections sec JOIN enrollment e ON e.section_id = sec.section_id JOIN "
					+ "subjects sub ON sec.subject_code = sub.subject_code "
					+ "WHERE e.student_id = ? AND e.status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			prep.setString(2, "Approved");
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				String subject = result.getString("subject_code") +" - "+ result.getString("subject_name");
				String schedule = result.getString("schedule");
				String[] parts = schedule.trim().split(" ", 2);
				String days = parts[0];
				
				if(!isScheduledToday(days)) continue;
				
				String[] times = parts[1].split("-");
				String startTime = times[0].trim();
				String endTime = times[1].trim();
	
				String meridian = String.valueOf(endTime.charAt(endTime.length()-2))  + endTime.charAt(endTime.length()-1) ;
				model.addRow(new Object[] {
						subject, startTime + meridian
				});
			}
			
			 DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
	         rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
			
			table.setModel(model);
			table.setRowHeight(40);
			table.getColumnModel().getColumn(1).setCellRenderer(rightRenderer);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public String getTodayCode() {
	    DayOfWeek today = LocalDate.now().getDayOfWeek();
	    switch(today) {
	        case MONDAY: return "M";
	        case TUESDAY: return "T";
	        case WEDNESDAY: return "W";
	        case THURSDAY: return "TH";
	        case FRIDAY: return "F";
	        case SATURDAY: return "S";
	        case SUNDAY: return "SU";
	        default: return "";
	    }
	}
	
	public boolean isScheduledToday(String days) {
	    Pattern pattern = Pattern.compile("TH|SU|M|T|W|F|S");
	    Matcher matcher = pattern.matcher(days);
	    String todayCode = getTodayCode();
	    while(matcher.find()) {
	        if(matcher.group().equals(todayCode)) {
	            return true;
	        }
	    }
	    return false;
	}
}
