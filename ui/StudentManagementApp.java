package ui;

import model.Student;
import service.StudentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementApp extends JFrame implements ActionListener {
    private JTextField nameField, rollField, marksField;
    private JButton addButton, clearButton;
    private JTable table;
    private DefaultTableModel model;
    private StudentService studentService;

    public StudentManagementApp() {
        studentService = new StudentService();

        setTitle("Student Management System");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Title label
        JLabel title = new JLabel("Student Management System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        // Input panel
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        form.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        form.add(nameField);

        form.add(new JLabel("Roll Number:"));
        rollField = new JTextField();
        form.add(rollField);

        form.add(new JLabel("Marks:"));
        marksField = new JTextField();
        form.add(marksField);

        addButton = new JButton("Add Student");
        clearButton = new JButton("Clear All");

        form.add(addButton);
        form.add(clearButton);

        add(form, BorderLayout.WEST);

        // Table section
        String[] columns = {"Name", "Roll No", "Marks"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Action listeners
        addButton.addActionListener(this);
        clearButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();
            String marks = marksField.getText().trim();

            if (name.isEmpty() || roll.isEmpty() || marks.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Student s = new Student(name, roll, marks);
            studentService.addStudent(s);
            model.addRow(new Object[]{s.getName(), s.getRollNo(), s.getMarks()});

            clearFields();
        } else if (e.getSource() == clearButton) {
            model.setRowCount(0);
            studentService.clearAll();
            JOptionPane.showMessageDialog(this, "All records cleared.");
        }
    }

    private void clearFields() {
        nameField.setText("");
        rollField.setText("");
        marksField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementApp().setVisible(true));
    }
}
