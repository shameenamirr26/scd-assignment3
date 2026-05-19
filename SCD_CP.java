package scd1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SpringLayout;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ButtonGroup;

// ==========================================
// CUSTOM EXCEPTION CLASSES
// ==========================================
class EmptyFieldException extends Exception {
    public EmptyFieldException(String message) { super(message); }
}

class InvalidRollNumberException extends Exception {
    public InvalidRollNumberException(String message) { super(message); }
}

class InvalidDateException extends Exception {
    public InvalidDateException(String message) { super(message); }
}

class NullSelectionException extends Exception {
    public NullSelectionException(String message) { super(message); }
}

public class SCD_CP extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_sName;
	private JTextField txtEg;
	private JTextField textField_bTitle;
	private JTextField textField_issueDate;
	private JTextField textField_returnDate;
	private JTextArea textArea_bRemarks;
	private JComboBox<String> comboBox_bCategory;
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SCD_CP frame = new SCD_CP();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

		public SCD_CP() {
		
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 520);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(30, 144, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblRollNumber = new JLabel("Roll number:");
		lblRollNumber.setBounds(34, 86, 89, 14);
		lblRollNumber.setForeground(Color.WHITE);
		contentPane.add(lblRollNumber);
		
		JLabel lblStudentName = new JLabel("Student Name:");
		lblStudentName.setBounds(34, 53, 89, 14);
		lblStudentName.setForeground(Color.WHITE);
		contentPane.add(lblStudentName);
		
		JLabel label_guiName = new JLabel("LIBRARY MANAGEMENT SYSTEM");
		label_guiName.setBounds(195, -11, 244, 66);
		label_guiName.setForeground(Color.WHITE);
		label_guiName.setBackground(Color.WHITE);
		contentPane.add(label_guiName);
		
		textField_sName = new JTextField();
		textField_sName.setForeground(new Color(100, 149, 237));
		textField_sName.setBounds(120, 50, 134, 25);
		contentPane.add(textField_sName);
		textField_sName.setColumns(10);
		
		txtEg = new JTextField();
		txtEg.setText("e.g L1f23bsse0118");
		txtEg.setForeground(new Color(100, 149, 237));
		txtEg.setBounds(120, 81, 134, 25);
		contentPane.add(txtEg);
		txtEg.setColumns(10);
		
		JLabel label_bType = new JLabel("Book Type:");
		label_bType.setBounds(34, 246, 134, 25);
		label_bType.setForeground(Color.WHITE);
		contentPane.add(label_bType);
		
		JRadioButton rdbtn_oldEdition = new JRadioButton("Old Edition");
		rdbtn_oldEdition.setForeground(new Color(30, 144, 255));
		rdbtn_oldEdition.setBounds(120, 247, 134, 25);
		contentPane.add(rdbtn_oldEdition);

		JRadioButton rdbtn_newEddition = new JRadioButton("New Edition");
		rdbtn_newEddition.setForeground(new Color(30, 144, 255));
		rdbtn_newEddition.setBounds(256, 247, 134, 25);
		contentPane.add(rdbtn_newEddition);

		// Button Group
		ButtonGroup bg = new ButtonGroup();

		bg.add(rdbtn_oldEdition);
		bg.add(rdbtn_newEddition);	
		
		
		JButton btn_issueBook = new JButton("Submit");
		btn_issueBook.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// added now 
				try {
					String studentName = textField_sName.getText().trim();
					String rollNumberStr = txtEg.getText().trim().toLowerCase();
					String bookTitle = textField_bTitle.getText().trim();
					String issueDateStr = textField_issueDate.getText().trim();
					String returnDateStr = textField_returnDate.getText().trim();
					String category = (String) comboBox_bCategory.getSelectedItem();

					// 1. Check for empty fields
					if (studentName.isEmpty() || rollNumberStr.isEmpty() || bookTitle.isEmpty() || 
						issueDateStr.isEmpty() || returnDateStr.isEmpty() ||
						issueDateStr.equals("DD/MM/YYYY") || returnDateStr.equals("DD/MM/YYYY") ||
						rollNumberStr.equals("e.g 1")) {
						throw new EmptyFieldException("All text fields are mandatory. Please fill out the complete form.");
					}

					// 1b. Validate Student Name (Must only contain alphabets and spaces)
					// ^[a-zA-Z\\s]+$ means only letters (uppercase/lowercase) and spaces are allowed from start to end
					if (!studentName.matches("^[a-zA-Z\\s]+$")) {
						throw new EmptyFieldException("Invalid Name! The student name can only contain alphabets and spaces.");
					}

					// 2. Validate Alphanumeric University Roll Number (e.g., l1f23bsse0118)
					String rollNoPattern = "^[a-z][0-9][a-z][0-9]{2}[a-z]{2,4}[0-9]{3,4}$";
					if (!rollNumberStr.matches(rollNoPattern)) {
						throw new InvalidRollNumberException("Invalid Roll Number Format!\nMust match university format (e.g., l1f23bsse0118).");
					}

					// 3. Check selection values
					if (category == null || category.isEmpty()) {
						throw new NullSelectionException("Please select a Book Category.");
					}
					if (!rdbtn_oldEdition.isSelected() && !rdbtn_newEddition.isSelected()) {
						throw new NullSelectionException("Please select a Book Type (Old or New Edition).");
					}

					// 4. Validate dates chronological order
					java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
					java.time.LocalDate issueDate;
					java.time.LocalDate dateReturn;
					try {
						issueDate = java.time.LocalDate.parse(issueDateStr, dtf);
						dateReturn = java.time.LocalDate.parse(returnDateStr, dtf);
					} catch (java.time.format.DateTimeParseException dtpe) {
						throw new InvalidDateException("Invalid Date format! Please use DD/MM/YYYY.");
					}

					if (dateReturn.isBefore(issueDate)) {
						throw new InvalidDateException("Error: Return Date cannot be earlier than the Issue Date!");
					}

					// Success tracking output
					String message = "Form submitted for " + studentName + " holding roll Number " + rollNumberStr.toUpperCase();
					JOptionPane.showMessageDialog(btn_issueBook, message, "Success", JOptionPane.INFORMATION_MESSAGE);

				} catch (EmptyFieldException | InvalidRollNumberException | InvalidDateException | NullSelectionException ex) {
					JOptionPane.showMessageDialog(btn_issueBook, ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(btn_issueBook, "An error occurred: " + ex.getMessage(), "System Error", JOptionPane.ERROR_MESSAGE);
				} finally {
					JOptionPane.showMessageDialog(btn_issueBook, "Operation Completed.", "System Status", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		
		btn_issueBook.setForeground(Color.WHITE);
		btn_issueBook.setBackground(new Color(173, 255, 47));
		btn_issueBook.setBounds(86, 434, 89, 23);
		contentPane.add(btn_issueBook);
		
		JButton btn_reset = new JButton("Reset");
		btn_reset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{

				textField_sName.setText(" ");
				txtEg.setText(" ");
				textField_bTitle.setText(" ");
				textField_returnDate.setText(" ");
				textField_issueDate.setText(" ");
				bg.clearSelection();
				textArea_bRemarks.setText(" ");
				comboBox_bCategory.setSelectedIndex(0);
				
			}
		});

		
		btn_reset.setBackground(new Color(112, 128, 144));
		btn_reset.setForeground(Color.WHITE);
		btn_reset.setBounds(221, 434, 89, 23);
		contentPane.add(btn_reset);
		
		JButton btn_exit = new JButton("Exit");
		btn_exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				
				System.exit(0);
			}
		});
		
		btn_exit.setBackground(new Color(255, 0, 0));
		btn_exit.setForeground(Color.WHITE);
		btn_exit.setBounds(350, 434, 89, 23);
		contentPane.add(btn_exit);
		
		JLabel lblBookRemarks = new JLabel("Remarks:");
		lblBookRemarks.setForeground(Color.WHITE);
		lblBookRemarks.setBounds(37, 352, 170, 20);
		contentPane.add(lblBookRemarks);
		
		textArea_bRemarks = new JTextArea();
		textArea_bRemarks.setForeground(new Color(100, 149, 237));
		textArea_bRemarks.setBounds(120, 350, 190, 55);
		contentPane.add(textArea_bRemarks);
		
		JLabel label_bCategory = new JLabel("Book Category: ");
		label_bCategory.setForeground(Color.WHITE);
		label_bCategory.setBounds(34, 152, 91, 14);
		contentPane.add(label_bCategory);
		
		comboBox_bCategory = new JComboBox<String>();
		comboBox_bCategory.setModel(new DefaultComboBoxModel<String>(new String[] {
			"Programming Fundamentals", 
			"Artificial Intelligence", 
			"Databases", 
			"Computer Networks", 
			"Software Architecture", 
			"Probability and Statistics"
		}));
		
		comboBox_bCategory.setBounds(120, 147, 134, 25);
		contentPane.add(comboBox_bCategory);
		
		JLabel lblBookTitle = new JLabel("Book Title:");
		lblBookTitle.setForeground(Color.WHITE);
		lblBookTitle.setBounds(34, 198, 76, 14);
		contentPane.add(lblBookTitle);
		
		textField_bTitle = new JTextField();
		textField_bTitle.setForeground(new Color(100, 149, 237));
		textField_bTitle.setBounds(120, 195, 134, 25);
		contentPane.add(textField_bTitle);
		textField_bTitle.setColumns(10);
		
		JLabel lblIssueDate = new JLabel("Issue Date:");
		lblIssueDate.setForeground(Color.WHITE);
		lblIssueDate.setBounds(34, 294, 89, 14);
		contentPane.add(lblIssueDate);
		
		textField_issueDate = new JTextField();
		textField_issueDate.setForeground(new Color(30, 144, 255));
		textField_issueDate.setText("DD/MM/YYYY\r\n");
		textField_issueDate.setBounds(120, 291, 134, 25);
		contentPane.add(textField_issueDate);
		textField_issueDate.setColumns(10);
		
		textField_returnDate = new JTextField();
		textField_returnDate.setForeground(new Color(30, 144, 255));
		textField_returnDate.setText("DD/MM/YYYY\r\n");
		textField_returnDate.setColumns(10);
		textField_returnDate.setBounds(346, 289, 134, 25);
		contentPane.add(textField_returnDate);
		
		JLabel lblReturnDate = new JLabel("Return Date:");
		lblReturnDate.setForeground(Color.WHITE);
		lblReturnDate.setBounds(270, 294, 73, 14);
		contentPane.add(lblReturnDate);
	}
}