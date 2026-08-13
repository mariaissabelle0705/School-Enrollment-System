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
import java.sql.Statement;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import Main.DbConnect;
import variables.Students;
import variables.Users;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;

public class EnrollSubjects extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	DbConnect con = new DbConnect();
	private JTextField txtSearch;
	private JTable table;
	private javax.swing.table.TableRowSorter<DefaultTableModel> sorter;
	JComboBox<String> cbFilterYear = new JComboBox<String>();
	private JComboBox<String> cbPrograms;
	JComboBox<String> cbFilterYears = new JComboBox<String>();
	private JLabel lblUnits;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EnrollSubjects frame = new EnrollSubjects(new Users());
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
	public EnrollSubjects(Users user) {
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
		lblSchoolName.setFont(new Font("Arial", Font.BOLD, 25));
		lblSchoolName.setBounds(29, 23, 312, 30);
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
		
		JLabel picture = new JLabel("");
		picture.setBounds(0, 0, 1029, 76);
		panel.add(picture);
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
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
		
		JLabel lblGrades = new JLabel("Grades");
		lblGrades.setBounds(-12, 3, 170, 41);
		gradePanel.add(lblGrades);
		lblGrades.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-report-card-24.png"));
		lblGrades.setHorizontalAlignment(SwingConstants.CENTER);
		lblGrades.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel homePanel_1_1_1 = new JPanel();
		homePanel_1_1_1.setBackground(new Color(128, 128, 255));
		homePanel_1_1_1.setLayout(null);
		homePanel_1_1_1.setBounds(0, 175, 226, 47);
		panel_1.add(homePanel_1_1_1);
		
		JLabel lblEnroll = new JLabel("Enroll");
		lblEnroll.setBounds(-19, 3, 170, 41);
		homePanel_1_1_1.add(lblEnroll);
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
		
		JLabel lblEnrollSub = new JLabel("Enroll Subjects");
		lblEnrollSub.setFont(new Font("Arial", Font.BOLD, 28));
		lblEnrollSub.setBounds(25, 22, 219, 39);
		panel_3.add(lblEnrollSub);
		
		JLabel lblstSemesterSchool = new JLabel("1st Semester, School Year 2025-2026");
		lblstSemesterSchool.setFont(new Font("Arial", Font.PLAIN, 15));
		lblstSemesterSchool.setBounds(25, 53, 271, 39);
		panel_3.add(lblstSemesterSchool);
		
		ArrayList<String> program = getProgram();
		cbPrograms = new JComboBox<String>();
		cbPrograms.setFont(new Font("Arial", Font.PLAIN, 18));
		cbPrograms.setBounds(25, 102, 157, 30);
		panel_3.add(cbPrograms);
		cbPrograms.addItem("All Programs");
		for(int i = 0; i < program.size();i++) {
			cbPrograms.addItem(program.get(i));
		}
		cbPrograms.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				refreshSections(user.getUser_id());
			}
		});
		
		

		
		cbFilterYears = new JComboBox<String>();
		cbFilterYears.setModel(new DefaultComboBoxModel(new String[] {"All Years", "1", "2", "3", "4", "5"}));
		cbFilterYears.setFont(new Font("Arial", Font.PLAIN, 18));
		cbFilterYears.setBounds(192, 102, 137, 30);
		panel_3.add(cbFilterYears);
		cbFilterYears.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				refreshSections(user.getUser_id());
			}
		
		});
		
		txtSearch = new JTextField();
		txtSearch.setFont(new Font("Arial", Font.PLAIN, 18));
		txtSearch.setBounds(339, 102, 399, 30);
		panel_3.add(txtSearch);
		txtSearch.setColumns(10);
		txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
		    @Override
		    public void insertUpdate(javax.swing.event.DocumentEvent e) { search(); }
		    @Override
		    public void removeUpdate(javax.swing.event.DocumentEvent e) { search(); }
		    @Override
		    public void changedUpdate(javax.swing.event.DocumentEvent e) { search(); }

		    private void search() {
		        String query = txtSearch.getText().trim();
		        if (query.isEmpty()) {
		            sorter.setRowFilter(null);
		        } else {
		        	sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(query), 1, 2, 3, 4, 5, 6, 7));
		        }
		    }
		});
		
		table = new JTable();
		table.setColumnSelectionAllowed(true);
		table.setCellSelectionEnabled(true);
		table.setFont(new Font("Arial", Font.PLAIN, 15));
		table.setBounds(25, 144, 713, 249);
		panel_3.add(table);
		
		lblUnits = new JLabel("Total Units Seclected: 0");
		lblUnits.setFont(new Font("Arial", Font.PLAIN, 12));
		lblUnits.setBounds(25, 403, 148, 20);
		panel_3.add(lblUnits);
		
		loadAvailableSections("All Programs", "All Years", user.getUser_id());
		
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(25, 142, 713, 251);
		panel_3.add(scrollPane);
		
		
		JButton btnNewButton = new JButton("Submit Enrollment");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				enroll(user.getUser_id());
			}
		});
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(0, 0, 255));
		btnNewButton.setFont(new Font("Arial", Font.BOLD, 18));
		btnNewButton.setBounds(541, 403, 197, 39);
		panel_3.add(btnNewButton);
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
	
	
	public void loadAvailableSections(String sections, String year, String id) {
		
		
		String select = "SELECT s.section_id, sub.subject_code, sub.subject_name, sub.units, s.school_year, s.semester, "
		        + "f.first_name, f.last_name, s.schedule, s.room, "
		        + "(s.capacity - (SELECT COUNT(*) FROM enrollment e2 WHERE e2.section_id = s.section_id  AND e2.status <> 'Dropped')) AS remaining_capacity "
		        + "FROM sections s JOIN subjects sub ON s.subject_code = sub.subject_code JOIN faculty f ON s.faculty_id = f.faculty_id "
		        + "WHERE 1=1 AND NOT EXISTS ( SELECT 1 FROM enrollment e JOIN sections s2 ON e.section_id = s2.section_id WHERE s2.subject_code = sub.subject_code AND e.student_id = ? AND e.status <> 'Dropped') "
		        + "AND NOT EXISTS ( SELECT 1 FROM enrollment e JOIN sections s3 ON e.section_id = s3.section_id WHERE s3.schedule = s.schedule "
		        + " AND e.student_id = ?  AND e.status <> 'Dropped')";
		
//		String select = "SELECT s.section_id, sub.subject_code, sub.subject_name, sub.units, s.school_year, s.semester, "
//		        + "f.first_name, f.last_name, s.schedule, s.room, s.capacity "
//		        + "FROM sections s JOIN subjects sub ON s.subject_code = sub.subject_code JOIN faculty f ON s.faculty_id = f.faculty_id "
//		        + "WHERE 1=1 AND NOT EXISTS ( SELECT 1 FROM enrollment e JOIN sections s2 ON e.section_id = s2.section_id WHERE s2.subject_code = sub.subject_code AND e.student_id = ? AND e.status <> 'Dropped') "
//		        + "AND NOT EXISTS ( SELECT 1 FROM enrollment e JOIN sections s3 ON e.section_id = s3.section_id WHERE s3.schedule = s.schedule "
//		        + " AND e.student_id = ?  AND e.status <> 'Dropped')";
//				
		
		PreparedStatement prep;
	    try {
	    	con.connect();
	    	if(sections.equals("All Programs") && year.equals("All Years")) {
		        prep = con.con.prepareStatement(select);
		        prep.setString(1, id);
		        prep.setString(2, id);
			} else if(sections.equals("All Programs")){
				select += " AND sub.year_level = ?";
			    prep = con.con.prepareStatement(select);
			    prep.setString(1, id);
			    prep.setString(2, id);
			    prep.setInt(3, Integer.valueOf(year));
			} else if(year.equals("All Years")) {
				select += " AND sub.program_code = ?";
			    prep = con.con.prepareStatement(select);
			    prep.setString(1, id);
			    prep.setString(2, id);
			    prep.setString(3, sections);
			} else {
				select += " AND sub.year_level = ? AND sub.program_code = ?";
			    prep = con.con.prepareStatement(select);
			    prep.setString(1, id);
			    prep.setString(2, id);
			    prep.setString(3, year);
			    prep.setString(4, sections);
			}
	    	ResultSet result = prep.executeQuery();
	        
	        DefaultTableModel model = new DefaultTableModel() {
				public Class<?> getColumnClass(int columnIndex){
					if(columnIndex==0) return Boolean.class;
					return String.class;
				}
				
				public boolean isCellEditable(int row, int column){
					return column==0;
				}
			};
			
	        model.addColumn("");
	        model.addColumn("Section ID");
	        model.addColumn("Subject Code");
	        model.addColumn("Subject Name");
	        model.addColumn("Units");
	        model.addColumn("Faculty");
	        model.addColumn("Schedule");
	        model.addColumn("Room");
	        model.addColumn("Slots Left");
	        model.addColumn("School Year");
	        model.addColumn("Semester");

	        while (result.next()) {
	            model.addRow(new Object[] {
	            	false,
	                result.getString("section_id"),
	                result.getString("subject_code"),
	                result.getString("subject_name"),
	                result.getInt("units"),
	                result.getString("last_name") + ", " + result.getString("first_name"),
	                result.getString("schedule"),
	                result.getString("room"),
	                result.getInt("remaining_capacity"),
	                result.getString("school_year"),
	                result.getString("semester")
	            });
	        }
	        table.setModel(model);
	        table.setRowHeight(30);
	        table.getColumnModel().getColumn(9).setMinWidth(0);
	        table.getColumnModel().getColumn(9).setMaxWidth(0);
	        table.getColumnModel().getColumn(10).setMinWidth(0);
	        table.getColumnModel().getColumn(10).setMaxWidth(0);
	        sorter = new javax.swing.table.TableRowSorter<DefaultTableModel>(model);
	        table.setRowSorter(sorter);
	        model.addTableModelListener(e -> updateUnitsLabel());
	        updateUnitsLabel();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public ArrayList<String> getProgram(){
		ArrayList<String> program = new ArrayList<String>();
		try {
			con.connect();
			String select = "SELECT program_code FROM program";
			PreparedStatement prep = con.con.prepareStatement(select);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				program.add(result.getString("program_code"));
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return program;
	}
	
	private void refreshSections(String id) {
	    String selectedProgram = (String) cbPrograms.getSelectedItem();
	    String selectedYear = (String) cbFilterYears.getSelectedItem();
	    loadAvailableSections(selectedProgram, selectedYear, id);
	}
	
	public void enroll(String student_id) {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		ArrayList<String[]> enroll = new ArrayList<String[]>();
		for(int i = 0; i < model.getRowCount(); i++) {
			boolean checked = (boolean) model.getValueAt(i, 0);
			if(checked) {
				enroll.add(new String[] {(String) model.getValueAt(i, 1), 
						(String) model.getValueAt(i, 9), (String) model.getValueAt(i, 10)});
			}
		}
		
		try {
			con.connect();
			String insert = "INSERT INTO `enrollment`(`student_id`, `section_id`, `status`, `school_year`, `semester`) "
					+ "VALUES (?,?,?,?,?)";
			PreparedStatement prep = con.con.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS);
			for(String[] e:enroll) {
				prep.setString(1, student_id);
				prep.setString(2, e[0]);
				prep.setString(3, "Pending Approval");
				prep.setString(4, e[1]);
				prep.setString(5, e[2]);
				prep.execute();
				
				ResultSet generatedKeys = prep.getGeneratedKeys();
	            int enrollmentId = -1;
	            if (generatedKeys.next()) {
	                enrollmentId = generatedKeys.getInt(1);
	            }
	            
	            String createGrade = "INSERT INTO grades(enrollment_id, status) VALUES (?, ?)";
		        PreparedStatement prepGrade = con.con.prepareStatement(createGrade);
		        prepGrade.setInt(1, enrollmentId);
		        prepGrade.setString(2, "Ongoing");
		        prepGrade.execute();
			}
			
			
			String insertLog = "INSERT INTO logs(user_id, action) VALUES (?,?)";
	        PreparedStatement prepLog = con.con.prepareStatement(insertLog);
	        prepLog.setString(1, student_id);
	        prepLog.setString(2, "Enrolled Sections: " + String.join(", " + enroll));
	        prepLog.execute();
	        
	        
	        JOptionPane.showMessageDialog(this, "Enrolled successfully. \nWait for Registrar Approval");
	        loadAvailableSections("All Programs", "All Years", student_id); // refresh table
		} catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void checkConflicts() {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		ArrayList<String> schedule = new ArrayList<String>();
		for(int i = 0; i < model.getRowCount(); i++) {
			boolean checked = (boolean) model.getValueAt(i, 0);
			if(checked) {
				if(schedule.contains(model.getValueAt(i, 5))) {
					//
				}
				schedule.add((String) model.getValueAt(i, 5));
			}
		}
	}
	
	public int getUnits() {
		int units = 0;
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		for(int i=0; i<model.getRowCount();i++) {
			boolean checked = (boolean) model.getValueAt(i, 0);
			if(checked) {
				units += (int) model.getValueAt(i, 4);
			}
		}
		
		return units;
	}
	
	public void updateUnitsLabel() {
		lblUnits.setText("Total units selected: " + getUnits());
	}
	
}
