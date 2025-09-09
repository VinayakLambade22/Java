import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EmployeeApp extends JFrame implements ActionListener {

    Connection conn;
    PreparedStatement pst;
    ResultSet rs;

    JLabel lblID, lblName, lblDept;
    JTextField txtID, txtName, txtDept;
    JButton btnAdd, btnUpdate, btnDelete;

    EmployeeApp() {
        setTitle("Employee Management");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        lblID = new JLabel("Employee ID:");
        lblName = new JLabel("Employee Name:");
        lblDept = new JLabel("Department Location:");
        txtID = new JTextField();
        txtName = new JTextField();
        txtDept = new JTextField();

        formPanel.add(lblID);
        formPanel.add(txtID);
        formPanel.add(lblName);
        formPanel.add(txtName);
        formPanel.add(lblDept);
        formPanel.add(txtDept);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);

        connect();

        setVisible(true);
    }

    public void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/EmployeeDB", "root", "vinayak");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnAdd) {
                pst = conn.prepareStatement("INSERT INTO Employee(EmpID, EmpName, DeptLocation) VALUES(?, ?, ?)");
                pst.setInt(1, Integer.parseInt(txtID.getText()));
                pst.setString(2, txtName.getText());
                pst.setString(3, txtDept.getText());
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Added Successfully");
                clearFields();
            } else if (e.getSource() == btnUpdate) {
                pst = conn.prepareStatement("UPDATE Employee SET EmpName=?, DeptLocation=? WHERE EmpID=?");
                pst.setString(1, txtName.getText());
                pst.setString(2, txtDept.getText());
                pst.setInt(3, Integer.parseInt(txtID.getText()));
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Updated Successfully");
                clearFields();
            } else if (e.getSource() == btnDelete) {
                pst = conn.prepareStatement("DELETE FROM Employee WHERE EmpID=?");
                pst.setInt(1, Integer.parseInt(txtID.getText()));
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record Deleted Successfully");
                clearFields();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        txtID.setText("");
        txtName.setText("");
        txtDept.setText("");
        txtID.requestFocus();
    }

    public static void main(String[] args) {
        new EmployeeApp();
    }
}
