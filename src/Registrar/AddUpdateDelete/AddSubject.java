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
import variables.Subjects;
import variables.Users;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.security.auth.Subject;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JSpinner;

public class AddSubject extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtSubjectCode;
	private JTextField txtSubjectName;
	DbConnect con = new DbConnect();
	JComboBox<String> cbProgram = new JComboBox<String>();
	JComboBox<String> cbPrereq = new JComboBox<String>();
	private JSpinner spYear = new JSpinner();
	private JSpinner spUnits = new JSpinner();
	private boolean isEditMode;
	private String editingCode;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddSubject frame = new AddSubject(new Users(), new String());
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
	public AddSubject(Users user, String subjectCode) {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-school-24.png"));
		setTitle("School Enrollment System - Programming Java NCIII");
		setResizable(false);
		HomeRegistrar home = new HomeRegistrar(user);
		isEditMode = subjectCode != null && !subjectCode.equals("None");
		editingCode = subjectCode;
		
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
		
		
		JLabel lblStudents = new JLabel("Students");
		lblStudents.setBounds(20, 6, 122, 34);
		studentsPanel.add(lblStudents);
		lblStudents.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-students-24.png"));
		lblStudents.setHorizontalAlignment(SwingConstants.CENTER);
		lblStudents.setFont(new Font("Arial", Font.PLAIN, 20));
		
		JPanel subjectsPanel = new JPanel();
		subjectsPanel.setBackground(new Color(128, 128, 255));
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
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(233, 78, 791, 485);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBounds(10, 10, 759, 465);
		panel_2.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblAddSubj = new JLabel(isEditMode ? "Edit Subject" : "Add Subject");
		lblAddSubj.setFont(new Font("Arial", Font.BOLD, 28));
		lblAddSubj.setBounds(28, 24, 219, 39);
		panel_3.add(lblAddSubj);
		
		txtSubjectCode = new JTextField(isEditMode ? editingCode : (String) null);
		txtSubjectCode.setFont(new Font("Arial", Font.PLAIN, 20));
		txtSubjectCode.setColumns(10);
		txtSubjectCode.setBounds(28, 114, 350, 39);
		panel_3.add(txtSubjectCode);
		
		txtSubjectName = new JTextField(isEditMode ? getSubjectInfo(editingCode).getSubject_name() : (String) null);
		txtSubjectName.setFont(new Font("Arial", Font.PLAIN, 20));
		txtSubjectName.setColumns(10);
		txtSubjectName.setBounds(388, 114, 350, 39);
		panel_3.add(txtSubjectName);
		
		cbProgram = new JComboBox<String>();
		cbProgram.setFont(new Font("Arial", Font.PLAIN, 20));
		cbProgram.setBounds(388, 266, 350, 39);
		panel_3.add(cbProgram);
		String programName = isEditMode ? getProgramName(getSubjectInfo(editingCode).getProgram_code()) : null;
		
		ArrayList<String> program = getProgram();
		for(String p:program) {
			cbProgram.addItem(p);
		}
		cbProgram.setSelectedItem(programName);
		
		cbProgram.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cbPrereq.removeAllItems();
				String selectedProgram = (String) cbProgram.getSelectedItem();
				String subjectCode = getProgramCode(selectedProgram);
				
				ArrayList<String> subjects = getSubjects(subjectCode);
				for(String s:subjects) {
					cbPrereq.addItem(s);
				}
				cbPrereq.addItem("None");
			}
		});
		
		JLabel lblSubjectCode = new JLabel("Subject Code");
		lblSubjectCode.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSubjectCode.setBounds(28, 89, 125, 26);
		panel_3.add(lblSubjectCode);
		
		JLabel lblSubjectName = new JLabel("Subject Name");
		lblSubjectName.setFont(new Font("Arial", Font.PLAIN, 15));
		lblSubjectName.setBounds(388, 89, 125, 26);
		panel_3.add(lblSubjectName);
		
		JLabel lblUnits = new JLabel("Units");
		lblUnits.setFont(new Font("Arial", Font.PLAIN, 15));
		lblUnits.setBounds(28, 166, 125, 26);
		panel_3.add(lblUnits);
		
		JLabel lblYearLevel = new JLabel("Year Level");
		lblYearLevel.setFont(new Font("Arial", Font.PLAIN, 15));
		lblYearLevel.setBounds(388, 166, 125, 26);
		panel_3.add(lblYearLevel);
		
		JLabel lblPrerequisite = new JLabel("Pre-Requisite");
		lblPrerequisite.setFont(new Font("Arial", Font.PLAIN, 15));
		lblPrerequisite.setBounds(28, 240, 125, 26);
		panel_3.add(lblPrerequisite);
		
		JLabel lblProgram = new JLabel("Program");
		lblProgram.setFont(new Font("Arial", Font.PLAIN, 15));
		lblProgram.setBounds(388, 241, 125, 26);
		panel_3.add(lblProgram);
		
		
		JButton btnAddSubject = new JButton(isEditMode ? "Update" : "Add Subject");
		btnAddSubject.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ManageSubjects subject = new ManageSubjects(user);
				if(isEditMode) {
					edit(user.getUser_id());
					subject.viewSubjects();
					subject.setVisible(true);
					setVisible(false);
					
				} else {
					create(user.getUser_id());
					subject.setVisible(true);
					setVisible(false);
				}
				
			}
		});
		btnAddSubject.setForeground(Color.WHITE);
		btnAddSubject.setFont(new Font("Arial", Font.BOLD, 18));
		btnAddSubject.setBackground(Color.BLUE);
		btnAddSubject.setBounds(569, 398, 169, 39);
		panel_3.add(btnAddSubject);
		
		cbPrereq = new JComboBox<String>();
		cbPrereq.setFont(new Font("Arial", Font.PLAIN, 20));
		cbPrereq.setBounds(28, 266, 350, 39);
		panel_3.add(cbPrereq);
		String prereq = isEditMode ? getSubjectInfo(editingCode).getPrerequisite_code() : (String) null;
		cbPrereq.setSelectedItem(prereq);
		
		int year = isEditMode ? getSubjectInfo(editingCode).getYear_level() : 0;
		spYear = new JSpinner();
		spYear.setBounds(388, 190, 350, 39);
		panel_3.add(spYear);
		spYear.setValue(year);
		
		int units = isEditMode ? getSubjectInfo(editingCode).getUnits() : 0;
		spUnits = new JSpinner();
		spUnits.setBounds(28, 190, 350, 39);
		panel_3.add(spUnits);
		spUnits.setValue(units);
		
	}
	
	public ArrayList<String> getProgram() {
		ArrayList<String> programList = new ArrayList<String>();
		try {
			con.connect();
			String select = "SELECT * FROM program";
			PreparedStatement prep = con.con.prepareStatement(select);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				programList.add(result.getString("program_name"));
			}
			return programList;
		}
		catch (Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	public ArrayList<String> getSubjects(String code) {
		ArrayList<String> subjectList = new ArrayList<String>();
		try {
			con.connect();
			String select = "SELECT * FROM subjects WHERE program_code = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, code);
			ResultSet result = prep.executeQuery();
			while(result.next()) {
				subjectList.add(result.getString("subject_code"));
			}
			return subjectList;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	public String getProgramCode(String name) {
		String code = null;
		try {
			con.connect();
			String select = "SELECT * FROM program WHERE program_name = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, name);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				code =  result.getString("program_code");
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		return code;
	}
	
	public String getProgramName(String code) {
		String name = null;
		try {
			con.connect();
			String select = "SELECT * FROM program WHERE program_code = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, code);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				name =  result.getString("program_name");
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		return name;
		
	}
	
	public void create(String id) {
		String subjectCode = txtSubjectCode.getText();
		String subjectName = txtSubjectName.getText();
		int units = (int) spUnits.getValue();
		int year = (int) spYear.getValue();
		String preRequisite = ((String) cbPrereq.getSelectedItem()).equals("None") ? null : (String) cbPrereq.getSelectedItem();
		String program = getProgramCode((String) cbProgram.getSelectedItem());
		String action = "Add new Subject";
		
		try {
			con.connect();
			String insert = "INSERT INTO `subjects`(`subject_code`, `subject_name`, `units`, `year_level`, `prerequisite_code`, `program_code`) "
							+ "VALUES (?,?,?,?,?,?)";
			PreparedStatement prep = con.con.prepareStatement(insert);
			prep.setString(1, subjectCode);
			prep.setString(2, subjectName);
			prep.setInt(3, units);
			prep.setInt(4, year);
			prep.setString(5, preRequisite);
			prep.setString(6, program);
			prep.execute();
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action);
			prepLog.execute();
			
			JOptionPane.showMessageDialog(this, "You have successfully added " + subjectName);
			clearFields();
			
			
		} catch(Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Failed editing " + subjectName);
		}
		
		
	}
	
	public void clearFields() {
		txtSubjectCode.setText("");
		txtSubjectName.setText("");
		spUnits.setValue(0);
		spYear.setValue(0);
		cbProgram.setSelectedIndex(0);
	}
	
	public Subjects getSubjectInfo(String code) {
		Subjects subject = new Subjects();
		try {
			con.connect();
			String select = "SELECT * FROM subjects where subject_code = ?";
			PreparedStatement prep = con.con.prepareStatement(select);
			prep.setString(1, code);
			ResultSet result = prep.executeQuery();
			if(result.next()) {
				subject.setSubject_name(result.getString("subject_name"));
				subject.setPrerequisite_code(result.getString("prerequisite_code"));
				subject.setUnits(result.getInt("units"));
				subject.setYear_level(result.getInt("year_level"));
				subject.setProgram_code(result.getString("program_code"));
			}
			return subject;
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	public void edit(String id) {
		String subjectCode = txtSubjectCode.getText();
		String subjectName = txtSubjectName.getText();
		int units = (int) spUnits.getValue();
		int year = (int) spYear.getValue();
		String preRequisite = ((String) cbPrereq.getSelectedItem()).equals("None") ? null : (String) cbPrereq.getSelectedItem();
		String program = getProgramCode((String) cbProgram.getSelectedItem());
		String action = "Edited Subject " + subjectName;
		
		try {
			con.connect();
			String update = "UPDATE `subjects` SET `subject_name`=?,`units`=?,"
							+ "`year_level`=?,`prerequisite_code`=?,`program_code`=? WHERE `subject_code` = ?";
			PreparedStatement prep = con.con.prepareStatement(update);
			prep.setString(1, subjectName);
			prep.setInt(2, units);
			prep.setInt(3, year);
			prep.setString(4, preRequisite);
			prep.setString(5, program);
			prep.setString(6, subjectCode);
			prep.execute();
			
			String insertLog = "INSERT INTO `logs`(`user_id`, `action`) "
					+ "VALUES (?,?)";
			
			PreparedStatement prepLog = con.con.prepareStatement(insertLog);
			prepLog.setString(1, id);
			prepLog.setString(2, action);
			prepLog.execute();
			
			JOptionPane.showMessageDialog(this, "You have successfully edited " + subjectName);
			
			clearFields();
			
			
		} catch(Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Failed editing " + subjectName);
		}
		
		
	}
}
