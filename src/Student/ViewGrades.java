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
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Main.DbConnect;
import variables.Students;
import variables.Users;

public class ViewGrades extends JFrame {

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
					ViewGrades frame = new ViewGrades(new Users());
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
	public ViewGrades(Users user) {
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
		
		JPanel homePanel_1_1 = new JPanel();
		homePanel_1_1.setBackground(new Color(128, 128, 255));
		homePanel_1_1.setLayout(null);
		homePanel_1_1.setBounds(0, 124, 226, 47);
		panel_1.add(homePanel_1_1);
		
		JLabel lblGrades = new JLabel("Grades");
		lblGrades.setBounds(-12, 3, 170, 41);
		homePanel_1_1.add(lblGrades);
		lblGrades.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblGrades.setHorizontalAlignment(SwingConstants.CENTER);
		lblGrades.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
		JPanel enrollPane = new JPanel();
		enrollPane.setBackground(new Color(240, 240, 240));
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
		
		JLabel lblGrd = new JLabel("Grades");
		lblGrd.setFont(new Font("Arial", Font.BOLD, 28));
		lblGrd.setBounds(25, 22, 219, 39);
		panel_3.add(lblGrd);
		
		table = new JTable();
		table.setBounds(25, 78, 713, 356);
		panel_3.add(table);
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(25, 78, 713, 356);
		panel_3.add(scrollPane);
		
		
		
		
		getGrades(user.getUser_id());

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
	
	public void getGrades(String id) {
		try {
			DefaultTableModel model = new DefaultTableModel();
			con.connect();
			String select = "SELECT e.section_id, g.preliminaries, g.midterms, g.prefinals, g.finals, g.total_grade, g.status "
					+ "FROM grades g JOIN enrollment e ON g.enrollment_id = e.enrollment_id WHERE e.student_id = ? AND e.status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			prep.setString(2, "Approved");
			ResultSet result = prep.executeQuery();
			
			model.addColumn("Section");
			model.addColumn("Prelims");
			model.addColumn("Midterms");
			model.addColumn("Prefinals");
			model.addColumn("Finals");
			model.addColumn("Total Grade");
			model.addColumn("Status");
			
			while(result.next()) {
				model.addRow(new Object[] {
						result.getString("section_id"),
						result.getInt("preliminaries"),
						result.getInt("midterms"),
						result.getInt("prefinals"),
						result.getInt("finals"),
						result.getInt("total_grade"),
						result.getString("status"),
						
				});
			}
			
			table.setModel(model);
			table.setRowHeight(30);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
}
