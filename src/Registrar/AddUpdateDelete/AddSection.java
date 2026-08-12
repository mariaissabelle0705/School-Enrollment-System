package Registrar.AddUpdateDelete;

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
import variables.Sections;
import variables.Users;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class AddSection extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtSectionCode;
	private JTextField txtCapacity;
	private ArrayList<String> facultyIds = new ArrayList<String>(); 
	private DbConnect con = new DbConnect();
	private JComboBox<String> cbSemester = new JComboBox<String>();
	private JComboBox<String> cbFaculty = new JComboBox<String>();
	private JComboBox<String> cbSchedule = new JComboBox<String>();
	private JComboBox<String> cbSubject = new JComboBox<String>();
	private JComboBox<String> cbSchoolYear = new JComboBox<String>();
	private JComboBox<String> cbBuilding = new JComboBox<String>();
	private JComboBox<String> cbRoom = new JComboBox<String>();
	private boolean isEditMode;
	private String editingCode;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddSection frame = new AddSection(new Users(), new String());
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
	public AddSection(Users user, String section_code) {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		HomeRegistrar home = new HomeRegistrar(user);
		isEditMode = section_code != null && !section_code.equals("None");
		editingCode = section_code;
		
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
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 1029, 76);
		panel.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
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
		sectionPanel.setBackground(new Color(128, 128, 255));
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
		
		JLabel lblAddSect = new JLabel(isEditMode? "Edit Section" : "Add Section");
		lblAddSect.setFont(new Font("Arial", Font.BOLD, 28));
		lblAddSect.setBounds(28, 24, 219, 39);
		panel_3.add(lblAddSect);
		
		txtSectionCode = new JTextField(isEditMode ? editingCode :(String) null);
		txtSectionCode.setFont(new Font("Arial", Font.PLAIN, 20));
		txtSectionCode.setColumns(10);
		txtSectionCode.setBounds(388, 103, 350, 39);
		panel_3.add(txtSectionCode);
		
		JLabel lblSectionId = new JLabel("Section ID");
		lblSectionId.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSectionId.setBounds(388, 78, 125, 26);
		panel_3.add(lblSectionId);
		
		JLabel lblFaculty = new JLabel("Faculty");
		lblFaculty.setFont(new Font("Arial", Font.PLAIN, 15));
		lblFaculty.setBounds(28, 152, 125, 26);
		panel_3.add(lblFaculty);
		
		JLabel lblSubject = new JLabel("Subject");
		lblSubject.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSubject.setBounds(28, 78, 125, 26);
		panel_3.add(lblSubject);
		
		JLabel lblSchedule = new JLabel("Schedule");
		lblSchedule.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSchedule.setBounds(388, 152, 125, 26);
		panel_3.add(lblSchedule);
		
		JLabel lblRoom = new JLabel("Room");
		lblRoom.setFont(new Font("Arial", Font.PLAIN, 15));
		lblRoom.setBounds(28, 226, 125, 26);
		panel_3.add(lblRoom);
		
		JLabel lblCapacity = new JLabel("Capacity");
		lblCapacity.setFont(new Font("Arial", Font.PLAIN, 15));
		lblCapacity.setBounds(388, 226, 125, 26);
		panel_3.add(lblCapacity);
		
		txtCapacity = new JTextField(isEditMode ? String.valueOf(getSectionInfo(editingCode).getCapacity()) : (String) null);
		txtCapacity.setFont(new Font("Arial", Font.PLAIN, 20));
		txtCapacity.setColumns(10);
		txtCapacity.setBounds(388, 251, 350, 39);
		panel_3.add(txtCapacity);
		
		JLabel lblSchoolYear = new JLabel("School Year");
		lblSchoolYear.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSchoolYear.setBounds(28, 300, 125, 26);
		panel_3.add(lblSchoolYear);
		
		JButton btnAddSection = new JButton(isEditMode ? "Edit Section":"Add Section");
		btnAddSection.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				if(isEditMode) {
					edit(user.getUser_id());
					ManageSections section  = new ManageSections(user);
					section.setVisible(true);
					setVisible(false);
				} else {
					create(user.getUser_id());
					ManageSections section  = new ManageSections(user);
					section.setVisible(true);
					setVisible(false);
				}
				
			}
		});
		btnAddSection.setForeground(Color.WHITE);
		btnAddSection.setFont(new Font("Arial", Font.BOLD, 18));
		btnAddSection.setBackground(Color.BLUE);
		btnAddSection.setBounds(567, 399, 169, 39);
		panel_3.add(btnAddSection);
		
		JLabel lblSubjectCode_2_1_1 = new JLabel("Semester");
		lblSubjectCode_2_1_1.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSubjectCode_2_1_1.setBounds(388, 300, 125, 26);
		panel_3.add(lblSubjectCode_2_1_1);
		
		cbSemester = new JComboBox<String>();
		cbSemester.setModel(new DefaultComboBoxModel(new String[] {"1st", "2nd"}));
		cbSemester.setFont(new Font("Arial", Font.PLAIN, 20));
		cbSemester.setBounds(388, 325, 350, 39);
		panel_3.add(cbSemester);
		if(isEditMode) {
			cbSemester.setSelectedItem(getSectionInfo(editingCode).getSemester());
		}
		
		cbFaculty = new JComboBox<String>();
		cbFaculty.setFont(new Font("Arial", Font.PLAIN, 20));
		cbFaculty.setBounds(28, 177, 350, 39);
		panel_3.add(cbFaculty);
		
		String[] schedules = {
			    "MWF 7:30-9:00 AM", "MWF 9:00-10:30 AM","MWF 10:30-12:00 PM", "MWF 12:00-1:30 PM","MWF 1:30-3:00 PM", "MWF 3:00-4:30 PM","MWF 4:30-6:00 PM",
			    "TTH 7:30-9:00 AM", "TTH 9:00-10:30 AM", "TTH 10:30-12:00 PM", "TTH 12:00-1:30 PM", "TTH 1:30-3:00 PM", "TTH 3:00-4:30 PM", "TTH 4:30-6:00 PM",
			    "SAT 7:30-9:00 AM", "SAT 9:00-10:30 AM", "SAT 10:30-12:00 PM","SAT 12:00-1:30 PM", "SAT 1:30-3:00 PM", "SAT 3:00-4:30 PM", "SAT 4:30-6:00 PM" 
			    };
		
		cbSchedule = new JComboBox<String>();
		cbSchedule.setFont(new Font("Arial", Font.PLAIN, 20));
		cbSchedule.setBounds(388, 177, 350, 39);
		panel_3.add(cbSchedule);
		if(isEditMode) {
			cbSchedule.setSelectedItem(getSectionInfo(editingCode).getSchedule());
		}
		
		for(int i = 0; i < schedules.length;i++) {
			cbSchedule.addItem(schedules[i]);
		}
		
		ArrayList<String> subject = getSubjects();
		
		cbSubject = new JComboBox<String>();
		cbSubject.setFont(new Font("Arial", Font.PLAIN, 20));
		cbSubject.setBounds(28, 103, 350, 39);
		panel_3.add(cbSubject);
		
		
		
		cbSchoolYear = new JComboBox<String>();
		cbSchoolYear.setModel(new DefaultComboBoxModel(new String[] {"2025-2026", "2026-2027", "2027-2028"}));
		cbSchoolYear.setFont(new Font("Arial", Font.PLAIN, 20));
		cbSchoolYear.setBounds(28, 325, 350, 39);
		panel_3.add(cbSchoolYear);
		if(isEditMode) {
			cbSchoolYear.setSelectedItem(getSectionInfo(editingCode).getSchool_year());
		}
		
		cbRoom = new JComboBox<String>();
		cbRoom.setFont(new Font("Arial", Font.PLAIN, 20));
		cbRoom.setBounds(202, 251, 176, 39);
		panel_3.add(cbRoom);
		
		cbBuilding = new JComboBox<String>();
		cbBuilding.setFont(new Font("Arial", Font.PLAIN, 20));
		cbBuilding.setBounds(28, 251, 164, 39);
		panel_3.add(cbBuilding);
		
		
		
		String[] buildings = {"Building A","Building B","Building C","Engineering Building","ICT Building","Science Building",
								"Nursing Building","Architecture Building","Business Building","General Education Building"};
		
		for(int i = 0; i < buildings.length; i++) {
			cbBuilding.addItem(buildings[i]);
		}
		cbBuilding.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cbRoom.removeAllItems();
				String selectedItem = (String) cbBuilding.getSelectedItem();
				String rooms[] = getRooms(selectedItem);
				
				if(rooms!=null) {
					for(int i = 0; i < rooms.length;i++) {
						cbRoom.addItem(rooms[i]);
					}
				}
			}
		
		});
			
		for(int i = 0; i < subject.size(); i++) {
			cbSubject.addItem(subject.get(i));
		}
		
		String subjectSelected = isEditMode ? getSectionInfo(editingCode).getSubject_code() : null;
		cbSubject.setSelectedItem(subjectSelected);
		
		cbSubject.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				ArrayList<String> faculty = new ArrayList<String>();
				cbFaculty.removeAllItems();
				String selectedItem = (String) cbSubject.getSelectedItem();
				faculty = getFacultyName(selectedItem);
				
				if(faculty!=null) {
					for(int i = 0; i < faculty.size();i++) {
						cbFaculty.addItem(faculty.get(i));
					}
				}
			}
		
		});
		
		String subjectSelect = isEditMode ? getSectionInfo(editingCode).getSubject_code() : null;
		cbSubject.setSelectedItem(subjectSelect);

		if (isEditMode) {
		    String currentFacultyId = getSectionInfo(editingCode).getFaculty_id();
		    selectFacultyById(currentFacultyId);
		}
		
		if(isEditMode) {
			 setRoomFields(getSectionInfo(editingCode).getRoom());
		}

	}
	
	public void create(String id) {
		String section_code = txtSectionCode.getText();
		int facultyIndex = cbFaculty.getSelectedIndex();
		String faculty = (facultyIndex >= 0 && facultyIndex < facultyIds.size())
		            ? facultyIds.get(facultyIndex)
		            : null;
		String subject = (String) cbSubject.getSelectedItem();
		String schedule = (String) cbSchedule.getSelectedItem();
		String room = (String) cbBuilding.getSelectedItem() + " " + (String) cbRoom.getSelectedItem();
		String capacity = txtCapacity.getText();
		String school_year = (String) cbSchoolYear.getSelectedItem();
		String semester = (String) cbSemester.getSelectedItem();
		String action = "Added new Section";
		
		
		try {
			con.connect();
			String insert = "INSERT INTO `sections`(`section_id`, `subject_code`, `faculty_id`, `schedule`, `room`, `capacity`, `school_year`, `semester`) "
					+ "VALUES (?,?,?,?,?,?,?,?)";
			PreparedStatement prep = con.con.prepareStatement(insert);
			prep.setString(1, section_code);
			prep.setString(2, subject);
			prep.setString(3, faculty);
			prep.setString(4, schedule);
			prep.setString(5, room);
			prep.setString(6, capacity);
			prep.setString(7, school_year);
			prep.setString(8, semester);
			prep.execute();
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action);
			prepLog.execute();
			
			JOptionPane.showMessageDialog(this, "You have successfully added " + section_code);
			
			
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public ArrayList<String> getFacultyName(String subject_code) {
		String program_code = "";
		String program_name = "";
		ArrayList<String> faculty_names = new ArrayList<String>();
	    facultyIds.clear(); 
		try {
			con.connect();
			String selectSubject = "SELECT * FROM subjects where subject_code = ?";
			PreparedStatement prep = con.con.prepareStatement(selectSubject);
			prep.setString(1, subject_code);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				program_code = result.getString("program_code");
				String selectPRogram = "SELECT * FROM program where program_code = ?";
				PreparedStatement prepProgram = con.con.prepareStatement(selectPRogram);
				prepProgram.setString(1, program_code);
				ResultSet resultProgram = prepProgram.executeQuery();
				if(resultProgram.next()) {
					program_name = resultProgram.getString("program_name");
					String select = "SELECT * FROM faculty where department = ?";
					PreparedStatement prepFaculty = con.con.prepareStatement(select);
					prepFaculty.setString(1, program_name);
					ResultSet resultFaculty = prepFaculty.executeQuery();
					while(resultFaculty.next()) {
						faculty_names.add(resultFaculty.getString("last_name") + ", " + resultFaculty.getString("first_name"));
						facultyIds.add(resultFaculty.getString("faculty_id")); 
					}
				}
			}
			return faculty_names;
		} catch (Exception e) {
			e.printStackTrace();
			facultyIds.clear(); 
			return null;
		}
	}
	
	public ArrayList<String> getSubjects() {
		ArrayList<String> subjects = new ArrayList<String>();
		try {
			con.connect();
			String select = "SELECT * FROM subjects";
			PreparedStatement prep = con.con.prepareStatement(select);
			ResultSet result = prep.executeQuery();
			while (result.next()) {
				subjects.add(result.getString("subject_code"));
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return subjects;
		
	}
	
	public String[] getRooms(String building) {
		switch (building) {
		 case "Building A":
			 String[] buildingARooms = {
					    "A101", "A102", "A103", "A104", "A105",
					    "A201", "A202", "A203", "A204", "A205",
					    "A301", "A302", "A303", "A304", "A305"
					};
			 	return buildingARooms;
		    case "Building B":
		    	String[] buildingBRooms = {
					    "B101", "B102", "B103", "B104", "B105",
					    "B201", "B202", "B203", "B204", "B205",
					    "B301", "B302", "B303", "B304", "B305"
					};
		    	return buildingBRooms;

		    case "Building C":
		    	String[] buildingCRooms = {
					    "C101", "C102", "C103", "C104", "C105",
					    "C201", "C202", "C203", "C204", "C205",
					    "C301", "C302", "C303", "C304", "C305"
					};
		        return buildingCRooms;

		    case "Engineering Building":
		    	String[] engineeringBuildingRooms = {
					    "ENG101", "ENG102", "ENG103","ENG201", "ENG202", "ENG203",
					    "Electronics Laboratory", "Electrical Laboratory", "Mechanical Laboratory",
					    "Civil Engineering Laboratory","Robotics Laboratory",  "Automation Laboratory"
					};
		        return engineeringBuildingRooms;

		    case "ICT Building":
		    	String[] ictBuildingRooms = {
					    "ICT101", "ICT102", "ICT103","ICT201", "ICT202", "ICT203",
					    "Programming Laboratory 1", "Programming Laboratory 2", "Database Laboratory",
					    "Networking Laboratory", "Cybersecurity Laboratory","Embedded Systems Laboratory"
					};
		        return ictBuildingRooms;

		    case "Science Building":
		    	String[] scienceBuildingRooms = {
					    "SCI101", "SCI102", "SCI103",  "SCI201", "SCI202", "SCI203","Physics Laboratory",
					    "Chemistry Laboratory","Biology Laboratory", "Microbiology Laboratory"
					};
		        return scienceBuildingRooms;

		    case "Nursing Building":
		    	String[] nursingBuildingRooms = {
					    "NUR101", "NUR102", "NUR103","NUR201", "NUR202", "NUR203",
					    "Nursing Skills Laboratory","Simulation Laboratory", "Medical Technology Laboratory"
					};
		        return nursingBuildingRooms;

		    case "Architecture Building":
		    	String[] architectureBuildingRooms = {
					    "ARC101", "ARC102", "ARC103","ARC201", "ARC202","Architecture Studio 1",
					    "Architecture Studio 2", "CAD Laboratory",  "Drafting Room"
					};
		        return architectureBuildingRooms;

		    case "Business Building":
		    	String[] businessBuildingRooms = {
					    "BUS101", "BUS102", "BUS103","BUS201", "BUS202", "BUS203",
					    "Seminar Room 1","Seminar Room 2", "Mini Auditorium"
					};
		        return businessBuildingRooms;

		    case "General Education Building":
		    	String[] generalEducationBuildingRooms = {
					    "GED101", "GED102", "GED103", "GED104", "GED201", "GED202", "GED203", "GED204", 
					    "Lecture Hall 1",  "Lecture Hall 2", "AVR 1","AVR 2",  "Speech Laboratory", "Language Laboratory"
					};
		        return generalEducationBuildingRooms;
		    default:
		    	return null;
		}
	}
	
	public void edit(String id) {
		String section_code = txtSectionCode.getText();
		int facultyIndex = cbFaculty.getSelectedIndex();
		String faculty = (facultyIndex >= 0 && facultyIndex < facultyIds.size())
		            ? facultyIds.get(facultyIndex)
		            : null;
		String subject = (String) cbSubject.getSelectedItem();
		String schedule = (String) cbSchedule.getSelectedItem();
		String room = (String) cbBuilding.getSelectedItem() + " " + (String) cbRoom.getSelectedItem();
		String capacity = txtCapacity.getText();
		String school_year = (String) cbSchoolYear.getSelectedItem();
		String semester = (String) cbSemester.getSelectedItem();
		String action = "Edit Section " + section_code;
		
		try {
			con.connect();
			String update = "UPDATE `sections` SET `subject_code`=?,`faculty_id`=?,"
					+ "`schedule`=?,`room`=?,`capacity`=?,`school_year`=?,`semester`=? WHERE section_id = ?";
			PreparedStatement prep = con.con.prepareStatement(update);
		
			prep.setString(1, subject);
			prep.setString(2, faculty);
			prep.setString(3, schedule);
			prep.setString(4, room);
			prep.setString(5, capacity);
			prep.setString(6, school_year);
			prep.setString(7, semester);
			prep.setString(8, section_code);
			prep.execute();
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action);
			prepLog.execute();
			
			JOptionPane.showMessageDialog(this, "You have successfully edited " + section_code);
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public Sections getSectionInfo(String section_code) {
		Sections section = new Sections();
		try {
			con.connect();
			String select = "SELECT * FROM sections where section_id = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, section_code);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				section.setSchedule(result.getString("schedule"));
				section.setCapacity(result.getInt("capacity"));
				section.setFaculty_id(result.getString("faculty_id"));
				section.setRoom(result.getString("room"));
				section.setSchool_year(result.getString("school_year"));
				section.setSemester(result.getString("semester"));
				section.setSubject_code(result.getString("subject_code"));
			}
			return section;
		} catch(Exception e){
			e.printStackTrace();	
			return null;
		}
	}
	
	private void selectFacultyById(String facultyId) {
	    if (facultyId == null) return;
	    int index = facultyIds.indexOf(facultyId);
	    if (index >= 0) {
	        cbFaculty.setSelectedIndex(index);
	    }
	}
	
	public void setRoomFields(String buildingRoom) {
		if(buildingRoom == null) return;
		
		String[] room = buildingRoom.split("(?<=Building) ");
		//if(room.length < 3) return;
		cbBuilding.setSelectedItem(room[0]);
		cbRoom.setSelectedItem(room[1]);
		System.out.print(room[0]);
		System.out.print(room[1]);
		
		
	}
}
