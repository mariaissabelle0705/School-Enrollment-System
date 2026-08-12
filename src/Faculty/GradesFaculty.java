package Faculty;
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
import java.util.ArrayList;

import javax.swing.DefaultCellEditor;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Main.DbConnect;
import variables.Users;

public class GradesFaculty extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	DbConnect con = new DbConnect();
	private JTable gradesTable;
	JComboBox<String> cbSection = new JComboBox<String>();
	private final String[] gradeCols = {"Student ID", "Student Name", "Prelims", "Midterm", "Prefinals", "Final", "CS", "Total Grade", "Status", "Enrollment ID"};

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GradesFaculty frame = new GradesFaculty(new Users());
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
	public GradesFaculty(Users user) {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		ViewProfile_Faculty profile = new ViewProfile_Faculty(user);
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
		
		
		JLabel lblFullName = new JLabel(profile.userFaculty(user.getUser_id()).getFirst_name() + " " + profile.userFaculty(user.getUser_id()).getLast_name());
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
				HomeFaculty main = new HomeFaculty(user);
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
				FacultySchedule facultySched = new FacultySchedule(user);
				facultySched.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblSchedule = new JLabel("Schedule");
		lblSchedule.setBounds(20, 6, 122, 34);
		schedulePanel.add(lblSchedule);
		lblSchedule.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-calendar-24.png"));
		lblSchedule.setHorizontalAlignment(SwingConstants.CENTER);
		lblSchedule.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
		JPanel gradePanel = new JPanel();
		gradePanel.setBackground(new Color(128, 128, 255));
		gradePanel.setLayout(null);
		gradePanel.setBounds(0, 124, 226, 47);
		panel_1.add(gradePanel);
		
		
		JLabel lblGrades = new JLabel("Grades");
		lblGrades.setBounds(-12, 3, 170, 41);
		gradePanel.add(lblGrades);
		lblGrades.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblGrades.setHorizontalAlignment(SwingConstants.CENTER);
		lblGrades.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel classlistPanel = new JPanel();
		classlistPanel.setBackground(new Color(240, 240, 240));
		classlistPanel.setLayout(null);
		classlistPanel.setBounds(0, 175, 226, 47);
		panel_1.add(classlistPanel);
		classlistPanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ClassList list = new ClassList(user);
				list.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblClassList = new JLabel("ClassList");
		lblClassList.setBounds(0, 3, 170, 41);
		classlistPanel.add(lblClassList);
		lblClassList.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-add-properties-24.png"));
		lblClassList.setHorizontalAlignment(SwingConstants.CENTER);
		lblClassList.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel profileFaculty = new JPanel();
		profileFaculty.setBackground(new Color(240, 240, 240));
		profileFaculty.setLayout(null);
		profileFaculty.setBounds(0, 226, 226, 47);
		panel_1.add(profileFaculty);
		profileFaculty.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				ViewProfile_Faculty profileFaculty = new ViewProfile_Faculty(user);
				profileFaculty.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblProfile = new JLabel("Profile");
		lblProfile.setBounds(-15, 3, 170, 41);
		profileFaculty.add(lblProfile);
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
		
		JLabel lblGiveGrades = new JLabel("Give Grades");
		lblGiveGrades.setFont(new Font("Arial", Font.BOLD, 28));
		lblGiveGrades.setBounds(28, 24, 219, 39);
		panel_3.add(lblGiveGrades);
		
		JScrollPane scrollPane = new JScrollPane(buildTable());
		scrollPane.setBounds(28, 88, 701, 337);
		panel_3.add(scrollPane);
		
		
		ArrayList<String> section = getSections(user.getUser_id());
		cbSection = new JComboBox<String>();
		cbSection.setBounds(396, 32, 333, 35);
		panel_3.add(cbSection);
		
		for(int i = 0; i < section.size(); i++) {
			cbSection.addItem(section.get(i));
		}
		cbSection.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				viewStudentPerSubject(user.getUser_id(), (String) cbSection.getSelectedItem());
			}
		});
		
		cbSection.setSelectedItem(0);
		viewStudentPerSubject(user.getUser_id(), (String) cbSection.getSelectedItem());
		
		attachGradeListener(user);

	}
	
	public JTable buildTable() {
		DefaultTableModel model = new DefaultTableModel(gradeCols, 0) {
			private static final long serialVersionUID = 1L;

	        public boolean isCellEditable(int row, int col) {
	            return col == 2 || col == 3 || col == 4 || col == 5 || col == 6 || col == 8; 
	        }
		};
		
		gradesTable = new JTable(model);
		gradesTable.setRowHeight(30);
		
		gradesTable.getColumnModel().getColumn(9).setMinWidth(0);
		gradesTable.getColumnModel().getColumn(9).setMaxWidth(0);
		
		JComboBox<String> statusCombo = new JComboBox<>(new String[] {"Passed", "Ongoing", "Failed"});
		gradesTable.getColumnModel().getColumn(8).setCellEditor(new DefaultCellEditor(statusCombo));
		
		return gradesTable;
	}
	
	public void viewStudentPerSubject(String faculty_id, String section_id) {
		DefaultTableModel model = (DefaultTableModel) gradesTable.getModel();
		model.setRowCount(0);
		try {
			con.connect();
			String select = "SELECT stud.student_id, stud.last_name, stud.first_name, g.preliminaries, g.midterms, "
					+ "g.prefinals, g.finals, g.cs,g.total_grade, g.enrollment_id, g.status FROM grades g JOIN enrollment e ON g.enrollment_id = e.enrollment_id "
					+ "JOIN student stud ON e.student_id = stud.student_id JOIN sections sec ON e.section_id = sec.section_id "
					+ "WHERE sec.faculty_id = ? AND e.section_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, faculty_id);
			prep.setString(2, section_id);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				model.addRow(new Object[] {
						result.getString("student_id"),
						result.getString("last_name") + ", " + result.getString("first_name"),
						result.getDouble("preliminaries"),
						result.getDouble("midterms"),
						result.getDouble("prefinals"),
						result.getDouble("finals"),
						result.getDouble("cs"),
						result.getDouble("total_grade"),
						result.getString("status"),
						result.getInt("enrollment_id"),
				});
			}
		
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public ArrayList<String> getSections(String faculty_id){
		ArrayList<String> sections = new ArrayList<String>();
		try {
			con.connect();
			String select = "SELECT * FROM sections WHERE faculty_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, faculty_id);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				sections.add(result.getString("section_id"));
			}
		} catch(Exception e){
			e.printStackTrace();
		}
		
		return sections;
	}
	
	public void attachGradeListener(Users user) {
	    DefaultTableModel model = (DefaultTableModel) gradesTable.getModel();

	    model.addTableModelListener(e -> {
	        if (e.getType() != javax.swing.event.TableModelEvent.UPDATE) return;

	        int row = e.getFirstRow();
	        int col = e.getColumn();
	        if (col < 2) return;
	        
	        int enrollmentId = (int) model.getValueAt(row, 9);
	        if (col == 8) {
	            String newStatus = model.getValueAt(row, col).toString();
	            updateStatus(enrollmentId, newStatus, user);
	            return;
	        }
	        
	        double newValue = Double.parseDouble(model.getValueAt(row, col).toString());

	        
	        
	        String columnName;
	        switch (col) {
	            case 2: columnName = "preliminaries"; break;
	            case 3: columnName = "midterms"; break;
	            case 4: columnName = "prefinals"; break;
	            case 5: columnName = "finals"; break;
	            case 6: columnName = "cs"; break;
	            default: return;
	        }

	        updateGrade(enrollmentId, columnName, newValue, user);
	    });
	}

	private void updateGrade(int enrollmentId, String columnName, double value, Users user) {
	    try {
	        con.connect();
	        String update = "UPDATE grades SET " + columnName + " = ? WHERE enrollment_id = ?";
	        PreparedStatement prep = con.con.prepareStatement(update);
	        prep.setDouble(1, value);
	        prep.setInt(2, enrollmentId);
	        prep.executeUpdate();
	        
	        String getAllGrades = "SELECT * FROM grades WHERE enrollment_id = ?";
	        PreparedStatement prepAll = con.con.prepareStatement(getAllGrades);
	        prepAll.setInt(1, enrollmentId);
	        ResultSet result = prepAll.executeQuery();
	        double totalGrade = 0;
	        if(result.next()) {
	        	double prelimsPercent = result.getDouble("preliminaries") * 0.175;
	        	double midtermsPercent = result.getDouble("midterms") * 0.20;
	        	double prefinalsPercent = result.getDouble("prefinals") * 0.175;
	        	double finalsPercent = result.getDouble("finals") * 0.30;
	        	double csPercent = result.getDouble("cs") * 0.15;
	        	totalGrade = (prelimsPercent + midtermsPercent + prefinalsPercent +  finalsPercent + csPercent);
	        }
	        
	        String updateTotal = "UPDATE grades SET total_grade = ? WHERE enrollment_id = ?";
	        PreparedStatement prepTotal = con.con.prepareStatement(updateTotal);
	        prepTotal.setDouble(1, totalGrade);
	        prepTotal.setInt(2, enrollmentId);
	        prepTotal.executeUpdate();
	        
	        GradesFaculty grades = new GradesFaculty(user);
	        grades.setVisible(true);
	        setVisible(false);
	        
	        
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	private void updateStatus(int enrollmentId, String status, Users user) {
	    try {
	        con.connect();
	        String update = "UPDATE grades SET status = ? WHERE enrollment_id = ?";
	        PreparedStatement prep = con.con.prepareStatement(update);
	        prep.setString(1, status);
	        prep.setInt(2, enrollmentId);
	        prep.executeUpdate();

	        GradesFaculty grades = new GradesFaculty(user);
	        grades.setVisible(true);
	        setVisible(false);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
