import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentForm extends JFrame {
    JTextField tfRollNo, tfName, tfAddress, tfEmail;
    JButton btnAdd, btnModify, btnDelete;

    Connection con;
    PreparedStatement pst;

    StudentForm() {
        setTitle("Student Management");
        setSize(400, 300);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Roll No:"));
        tfRollNo = new JTextField(); add(tfRollNo);

        add(new JLabel("Name:"));
        tfName = new JTextField(); add(tfName);

        add(new JLabel("Address:"));
        tfAddress = new JTextField(); add(tfAddress);

        add(new JLabel("Email:"));
        tfEmail = new JTextField(); add(tfEmail);

        btnAdd = new JButton("Add");
        btnModify = new JButton("Modify");
        btnDelete = new JButton("Delete");

        add(btnAdd); add(btnModify); add(btnDelete);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        connectDB();

        btnAdd.addActionListener(_ -> {
            try {
                pst = con.prepareStatement("INSERT INTO student (rollno, name, address, email) VALUES (?, ?, ?, ?)");
                pst.setInt(1, Integer.parseInt(tfRollNo.getText()));
                pst.setString(2, tfName.getText());
                pst.setString(3, tfAddress.getText());
                pst.setString(4, tfEmail.getText());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Added");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnModify.addActionListener(_ -> {
            try {
                pst = con.prepareStatement("UPDATE student SET name=?, address=?, email=? WHERE rollno=?");
                pst.setString(1, tfName.getText());
                pst.setString(2, tfAddress.getText());
                pst.setString(3, tfEmail.getText());
                pst.setInt(4, Integer.parseInt(tfRollNo.getText()));
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Modified");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnDelete.addActionListener(_ -> {
            try {
                pst = con.prepareStatement("DELETE FROM student WHERE rollno=?");
                pst.setInt(1, Integer.parseInt(tfRollNo.getText()));
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Deleted");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/studentdb", "root", "vinayak");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}
