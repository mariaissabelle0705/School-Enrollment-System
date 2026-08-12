package Registrar;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Main.DbConnect;
import Registrar.AddUpdateDelete.RegisterFaculty;
import variables.Users;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ApproveEnrollment extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField textField;
	DbConnect con = new DbConnect();
	private javax.swing.table.TableRowSorter<DefaultTableModel> sorter;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ApproveEnrollment frame = new ApproveEnrollment(new Users());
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
	public ApproveEnrollment(Users user) {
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
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 1029, 76);
		panel.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\headerrrr.jpg"));
		
		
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
		approvePanel.setBackground(new Color(128, 128, 255));
		approvePanel.setLayout(null);
		approvePanel.setBounds(0, 175, 226, 47);
		panel_1.add(approvePanel);
		
		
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
		
		JLabel picture = new JLabel("");
		picture.setIcon(new ImageIcon("C:\\Users\\user\\eclipse-workspace\\SchoolEnrollment\\src\\assets\\icons8-search-24.png"));
		picture.setBounds(481, 31, 24, 27);
		panel_3.add(picture);
		
		JLabel lblEnrollment = new JLabel("Enrollment");
		lblEnrollment.setFont(new Font("Arial", Font.BOLD, 28));
		lblEnrollment.setBounds(28, 24, 219, 39);
		panel_3.add(lblEnrollment);
		
		table = new JTable();
		table.setBounds(28, 77, 699, 277);
		panel_3.add(table);
		
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(28, 77, 699, 277);
		panel_3.add(scrollPane);
		viewApproval();
		
		textField = new JTextField();
		textField.setBounds(515, 31, 212, 27);
		panel_3.add(textField);
		textField.setColumns(10);
		textField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
		    @Override
		    public void insertUpdate(javax.swing.event.DocumentEvent e) { search(); }
		    @Override
		    public void removeUpdate(javax.swing.event.DocumentEvent e) { search(); }
		    @Override
		    public void changedUpdate(javax.swing.event.DocumentEvent e) { search(); }

		    private void search() {
		        String query = textField.getText().trim();
		        if (query.isEmpty()) {
		            sorter.setRowFilter(null);
		        } else {
		        	sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(query), 1, 2, 3, 4, 5));
		        }
		    }
		});
		
		JButton btnInsert = new JButton("Approve");
		btnInsert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				approveEnrollment(user.getUser_id());
			}
		});
		btnInsert.setForeground(Color.WHITE);
		btnInsert.setFont(new Font("Arial", Font.BOLD, 15));
		btnInsert.setBackground(Color.BLUE);
		btnInsert.setBounds(615, 377, 112, 50);
		panel_3.add(btnInsert);
		
		JButton btnDrop = new JButton("Drop");
		btnDrop.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dropEnrollment(user.getUser_id());
			}
		});
		btnDrop.setForeground(Color.WHITE);
		btnDrop.setFont(new Font("Arial", Font.BOLD, 15));
		btnDrop.setBackground(Color.BLUE);
		btnDrop.setBounds(481, 377, 112, 50);
		panel_3.add(btnDrop);

	}
	
	
	public void viewApproval() {
		try {
			con.connect();
			 String select = "SELECT e.enrollment_id, e.student_id, s.department, sec.subject_code, sec.schedule, e.status, "
			 		+ "e.date_enrolled FROM enrollment e JOIN sections sec ON sec.section_id = e.section_id"
			 		+ " JOIN student s ON e.student_id = s.student_id WHERE e.status = ?";
			 PreparedStatement prep = con.con.prepareStatement(select);
			 prep.setString(1, "Pending Approval");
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
			 model.addColumn(" ");
			 model.addColumn("Student ID");
			 model.addColumn("Department");
			 model.addColumn("Subject Code");
			 model.addColumn("Status");
			 model.addColumn("Date Enrolled");
			 model.addColumn("Enrollment ID");
			 
			 while(result.next()) {
				 model.addRow(new Object[] {
						 false, result.getString("student_id"), result.getString("department"),
						 result.getString("subject_code"), result.getString("status"), result.getString("date_enrolled"), result.getInt("enrollment_id"),
				 });
			 }
			 table.setModel(model);
			 table.setRowHeight(30);
			 table.getColumnModel().getColumn(0).setMaxWidth(30);
			 table.getColumnModel().getColumn(0).setMinWidth(30);
			 table.getColumnModel().getColumn(6).setMaxWidth(0);
			 table.getColumnModel().getColumn(6).setMinWidth(0);
			 table.getColumnModel().getColumn(2).setMaxWidth(250);
			 table.getColumnModel().getColumn(2).setMinWidth(250);
			 table.getColumnModel().getColumn(4).setMaxWidth(150);
			 table.getColumnModel().getColumn(4).setMinWidth(150);
			 table.removeColumn(table.getColumnModel().getColumn(6));
			 
			 
			 sorter = new javax.swing.table.TableRowSorter<DefaultTableModel>(model);
		        table.setRowSorter(sorter);
		} catch(Exception e) {
			e.printStackTrace();		}
	}
	
	public void approveEnrollment(String userId) {
		String action = "Approved Enrollment";
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		ArrayList<Integer> forApproval = new ArrayList<Integer>();
		for(int i = 0; i < model.getRowCount(); i++) {
			boolean checked = (boolean) model.getValueAt(i, 0);
			if(checked) {
				forApproval.add((int) model.getValueAt(i, 6));
			}
		}
		
		try {
			con.connect();
			String update = "UPDATE `enrollment` SET `status`=? WHERE enrollment_id = ?";
			PreparedStatement prep = con.con.prepareStatement(update);
			for(int approval:forApproval) {
				prep.setString(1, "Approved");
				prep.setInt(2, approval);
				prep.execute();
			}
			
			String insertLog = "INSERT INTO logs(user_id, action) VALUES (?,?)";
	        PreparedStatement prepLog = con.con.prepareStatement(insertLog);
	        prepLog.setString(1, userId);
	        prepLog.setString(2, "Approved enrollments with id: " + action);
	        prepLog.execute();
	        
	        JOptionPane.showMessageDialog(this, "Approved successfully.");
	        viewApproval();
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void dropEnrollment(String userId) {
		String action = "Dropped Enrollment";
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		ArrayList<Integer> forApproval = new ArrayList<Integer>();
		for(int i = 0; i < model.getRowCount(); i++) {
			boolean checked = (boolean) model.getValueAt(i, 0);
			if(checked) {
				forApproval.add((int) model.getValueAt(i, 6));
			}
		}
		
		try {
			con.connect();
			String update = "UPDATE `enrollment` SET `status`=? WHERE enrollment_id = ?";
			PreparedStatement prep = con.con.prepareStatement(update);
			for(int approval:forApproval) {
				prep.setString(1, "Dropped");
				prep.setInt(2, approval);
				prep.execute();
			}
			
			String insertLog = "INSERT INTO logs(user_id, action) VALUES (?,?)";
	        PreparedStatement prepLog = con.con.prepareStatement(insertLog);
	        prepLog.setString(1, userId);
	        prepLog.setString(2, action);
	        prepLog.execute();
	        
	        JOptionPane.showMessageDialog(this, "Dropped successfully.");
	        viewApproval();
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
