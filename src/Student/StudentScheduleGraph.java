package Student;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import Main.DbConnect;
import variables.Students;
import variables.Users;

public class StudentScheduleGraph extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable scheduleTable;
	DbConnect con = new DbConnect();
	private Color[][] cellColors;
	private int startHour = 7;
	private int endHour = 20;
	private String[] dayCols = {"Time", "Mon", "Teu", "Wed", "Thu", "Fri", "Sat"};

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentScheduleGraph frame = new StudentScheduleGraph(new Users());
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
	public StudentScheduleGraph(Users user) {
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
		
		JPanel homePanel_1 = new JPanel();
		homePanel_1.setBackground(new Color(128, 128, 255));
		homePanel_1.setLayout(null);
		homePanel_1.setBounds(0, 73, 226, 47);
		panel_1.add(homePanel_1);
		
		JLabel lblSchedule = new JLabel("Schedule");
		lblSchedule.setBounds(20, 6, 122, 34);
		homePanel_1.add(lblSchedule);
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
		
		JLabel lblGrades = new JLabel("Grades");
		lblGrades.setBounds(-12, 3, 170, 41);
		gradePanel.add(lblGrades);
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
		
		JButton btnInsert = new JButton("Table");
		btnInsert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				StudentSchedule graph = new StudentSchedule(user);
				graph.setVisible(true);
				setVisible(false);
			}
		});
		btnInsert.setForeground(Color.WHITE);
		btnInsert.setFont(new Font("Arial", Font.BOLD, 15));
		btnInsert.setBackground(Color.BLUE);
		btnInsert.setBounds(626, 22, 112, 50);
		
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(233, 78, 791, 485);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 10, 759, 465);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		panel_3.add(btnInsert);
		JLabel lblEnrollSub = new JLabel("Enrolled Subjects");
		lblEnrollSub.setFont(new Font("Arial", Font.BOLD, 28));
		lblEnrollSub.setBounds(25, 22, 271, 39);
		panel_3.add(lblEnrollSub);
		
		JLabel lblstSemesterSchool = new JLabel("1st Semester, School Year 2025-2026");
		lblstSemesterSchool.setFont(new Font("Arial", Font.PLAIN, 15));
		lblstSemesterSchool.setBounds(25, 53, 271, 39);
		panel_3.add(lblstSemesterSchool);
		
		scheduleTable = buildSchedule();
		JScrollPane scrollPane = new JScrollPane(scheduleTable);
		scrollPane.setBounds(25, 112, 713, 323);
		panel_3.add(scrollPane);
		
		viewEnrolledSubjects(user.getUser_id());

	}
	
	public void viewEnrolledSubjects(String user_id) {
		try {
			Color[] palette = {
					new Color(255, 182, 193), new Color(173, 216, 230),
					new Color(144, 238, 144), new Color(255, 218, 128),
					new Color(216, 191, 216)
				};
			
			con.connect();
			String select = "SELECT e.section_id, sec.subject_code, sec.room, sec.schedule, "
					+ "f.first_name, f.last_name FROM enrollment e JOIN sections sec ON sec.section_id = e.section_id "
					+ "JOIN faculty f ON sec.faculty_id = f.faculty_id "
					+ "WHERE student_id = ? AND e.status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, user_id);
			prep.setString(2, "Approved");
			ResultSet result = prep.executeQuery();
			
			int i = 0;
			while (result.next()) {
				String schedule = result.getString("schedule");
				String[] parts = schedule.trim().split(" ", 2);
				String days = parts[0];
				String[] times = parts[1].split("-");
				String startTime = times[0].trim();
				String endTime = times[1].trim();

				int startH = convertTo24Hour(startTime, endTime);
				int endH = convertTo24Hour(endTime);

				markSlot(days, startH, endH, result.getString("subject_code"), palette[i % palette.length]);
				i++;
			}
			
			
		} catch(Exception e){
			e.printStackTrace();
		}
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
	
	public JTable buildSchedule() {
		int totalRows = endHour - startHour;
		cellColors = new Color[totalRows][dayCols.length];
		
		DefaultTableModel model = new DefaultTableModel(dayCols, 0) {
			private static final long serialVersionUID = 1L;
			public boolean isCellEditable(int row, int col) { return false; }
		};
		
		for(int h = 0; h<totalRows;h++) {
			int hour = startHour + h;
			String label = (hour < 12 ? hour : hour - 12) + (hour < 12 ? "AM" : "PM");
			model.addRow(new Object[] {label, "", "", "", "", "", ""});
		} 
		
		JTable t = new JTable(model);
		t.setRowHeight(35);
		t.setFont(new Font("Arial", Font.PLAIN, 11));
		t.setDefaultRenderer(Object.class, new ScheduleCellRenderer());
		return t;
		
	}
	
	private class ScheduleCellRenderer extends javax.swing.table.DefaultTableCellRenderer {
		private static final long serialVersionUID = 1L;

		@Override
		public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
				boolean isSelected, boolean hasFocus, int row, int column) {
			java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
			setHorizontalAlignment(SwingConstants.CENTER);

			if (column == 0) {
				setBackground(new Color(230, 230, 230));
				setFont(new Font("Arial", Font.BOLD, 11));
			} else if (row < cellColors.length && cellColors[row][column] != null) {
				setBackground(cellColors[row][column]);
				setFont(new Font("Arial", Font.PLAIN, 10));
			} else {
				setBackground(Color.WHITE);
				setFont(new Font("Arial", Font.PLAIN, 11));
			}
			return c;
		}
	}
	
	public void markSlot(String dayCodes, int startH, int endH, String label, Color color) {
		String[] codeOrder = {"M", "T", "W", "H", "F", "S"};
		for (int d = 0; d < codeOrder.length; d++) {
			if (!dayCodes.contains(codeOrder[d])) continue;
			int col = d + 1;
			for (int h = startH; h < endH; h++) {
				int row = h - startHour;
				if (row < 0 || row >= cellColors.length) continue;
				cellColors[row][col] = color;
				scheduleTable.getModel().setValueAt(label, row, col);
			}
		}
		scheduleTable.repaint();
	}
	
	private int convertTo24Hour(String time) {
	    time = time.trim().toUpperCase();

	    boolean isPM = time.endsWith("PM");
	    boolean isAM = time.endsWith("AM");

	    time = time.replace("AM", "").replace("PM", "").trim();

	    int hour = Integer.parseInt(time.split(":")[0]);

	    if (isPM && hour != 12) {
	        hour += 12;
	    }

	    if (isAM && hour == 12) {
	        hour = 0;
	    }

	    return hour;
	}

	private int convertTo24Hour(String startTime, String endTime) {
	    startTime = startTime.trim().toUpperCase();
	    endTime = endTime.trim().toUpperCase();

	    if (startTime.endsWith("AM") || startTime.endsWith("PM")) {
	        return convertTo24Hour(startTime);
	    }

	    if (endTime.endsWith("PM")) {
	        int hour = Integer.parseInt(startTime.split(":")[0]);

	        if (hour != 12) {
	            hour += 12;
	        }

	        return hour;
	    }

	    int hour = Integer.parseInt(startTime.split(":")[0]);

	    if (hour == 12) {
	        hour = 0;
	    }

	    return hour;
	}

	

}
