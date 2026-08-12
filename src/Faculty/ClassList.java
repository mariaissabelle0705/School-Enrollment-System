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

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Main.DbConnect;
import variables.Users;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JComboBox;

public class ClassList extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	DbConnect con = new DbConnect();
	private JTable table;
	JComboBox<String> comboBox = new JComboBox<String>();
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ClassList frame = new ClassList(new Users());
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
	public ClassList(Users user) {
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
		
		JPanel gradePanel = new JPanel();
		gradePanel.setLayout(null);
		gradePanel.setBounds(0, 124, 226, 47);
		panel_1.add(gradePanel);
		gradePanel.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				GradesFaculty grade = new GradesFaculty(user);
				grade.setVisible(true);
				setVisible(false);
			}
		});
		
		JLabel lblGrades = new JLabel("Grades");
		lblGrades.setBounds(-12, 3, 170, 41);
		gradePanel.add(lblGrades);
		lblGrades.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblGrades.setHorizontalAlignment(SwingConstants.CENTER);
		lblGrades.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel classlistPanel = new JPanel();
		classlistPanel.setBackground(new Color(128, 128, 255));
		classlistPanel.setLayout(null);
		classlistPanel.setBounds(0, 175, 226, 47);
		panel_1.add(classlistPanel);
		
		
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
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(233, 78, 791, 485);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 10, 759, 465);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblClassListTag = new JLabel("Class List");
		lblClassListTag.setFont(new Font("Arial", Font.BOLD, 28));
		lblClassListTag.setBounds(28, 24, 219, 39);
		panel_3.add(lblClassListTag);
		
		table = new JTable();
		table.setFont(new Font("Arial", Font.PLAIN, 15));
		table.setBounds(28, 85, 701, 346);
		panel_3.add(table);
		
		
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(28, 85, 701, 346);
		panel_3.add(scrollPane);
		
		ArrayList<String> sections = getSections(user.getUser_id());
		comboBox = new JComboBox<String>();
		comboBox.setBounds(431, 24, 298, 35);
		panel_3.add(comboBox);
		for(int i = 0; i < sections.size(); i++) {
			comboBox.addItem(sections.get(i));
		}
		
		comboBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				viewClassList((String) comboBox.getSelectedItem());
			}
		
		});
		
		comboBox.setSelectedIndex(0);
		
		JLabel lblNewLabel = new JLabel("Section: ");
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 15));
		lblNewLabel.setBounds(365, 30, 64, 23);
		panel_3.add(lblNewLabel);
		


	}
	
	public void viewClassList(String section) {
		try {
			con.connect();
			String select = "SELECT e.student_id, s.first_name, s.last_name, s.middle_name "
					+ "FROM enrollment e JOIN student s ON e.student_id = s.student_id "
					+ "WHERE e.section_id = ? AND e.status = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, section);
			prep.setString(2, "Approved");
			ResultSet result = prep.executeQuery();
			
			DefaultTableModel model = (DefaultTableModel) table.getModel();
			model.setRowCount(0);
			model.setColumnCount(0);
			model.addColumn("ID");
			model.addColumn("Name");
			
			while(result.next()) {
				model.addRow(new Object[] {
						result.getString("student_id"),
						result.getString("last_name") + " " + result.getString("first_name") + " "
				});
			}
			
			table.setModel(model);
			table.setRowHeight(30);
			
			
		} catch(Exception e) {
			
		}
	}
	
	public ArrayList<String> getSections(String id) {
		ArrayList<String> sections = new ArrayList<String>();
		try {
			con.connect();
			String select = "SELECT * FROM sections where faculty_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, id);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				sections.add(result.getString("section_id"));
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return sections;
	}

}
