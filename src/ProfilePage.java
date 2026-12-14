import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.sql.*;

public class ProfilePage {

    public ProfilePage(String email) {
        // --- FRAME ---
        JFrame frame = new JFrame("Student Profile");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());

        // --- COLORS ---
        Color bg = Color.decode("#ffe6e6");
        Color boxBg = Color.decode("#ffc4c4");
        Color btnColor = Color.decode("#ff7f7f");
        Color inputBg = Color.decode("#ffe0e0");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;

        // --- CARD PANEL ---
        JPanel card = new JPanel();
        card.setBackground(boxBg);
        card.setPreferredSize(new Dimension(500, 650));
        card.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        gbc.gridy = 1;

        // --- TITLE ---
        JLabel title = new JLabel("STUDENT PROFILE");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(btnColor);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(0,0,20,0));
        card.add(title);

        // --- FETCH STUDENT DATA ---
        String fullName = "", gender = "", dob = "", mail = "", address = "", roll = "", reg = "";
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/student_portal",
                "root", "Nisemang1!"
        )) {
            String query = "SELECT * FROM student_accounts WHERE email=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                fullName = rs.getString("name");
                gender = rs.getString("gender");
                dob = rs.getString("date_of_birth");
                mail = rs.getString("email");
                address = rs.getString("address");
                roll = rs.getString("roll_number");
                reg = rs.getString("registration_number");
            }
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage());
        }

        // --- DETAIL PANEL ---
        JPanel detailPanel = new JPanel(new GridBagLayout());
        detailPanel.setBackground(boxBg);
        GridBagConstraints dgbc = new GridBagConstraints();
        dgbc.insets = new Insets(10,10,10,10);
        dgbc.anchor = GridBagConstraints.WEST;
        dgbc.fill = GridBagConstraints.HORIZONTAL;

        // --- ROWS ---
        JLabel lblName = new JLabel("Full Name");
        lblName.setForeground(btnColor);
        lblName.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtName = new JLabel(fullName);
        txtName.setOpaque(true); txtName.setBackground(inputBg);
        txtName.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 0; detailPanel.add(lblName, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtName, dgbc);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setForeground(btnColor);
        lblGender.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtGender = new JLabel(gender);
        txtGender.setOpaque(true);
        txtGender.setBackground(inputBg);
        txtGender.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 1; detailPanel.add(lblGender, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtGender, dgbc);

        JLabel lblDOB = new JLabel("Date of Birth");
        lblDOB.setForeground(btnColor);
        lblDOB.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtDOB = new JLabel(dob);
        txtDOB.setOpaque(true);
        txtDOB.setBackground(inputBg);
        txtDOB.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 2; detailPanel.add(lblDOB, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtDOB, dgbc);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setForeground(btnColor);
        lblEmail.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtEmail = new JLabel(mail);
        txtEmail.setOpaque(true);
        txtEmail.setBackground(inputBg);
        txtEmail.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 3; detailPanel.add(lblEmail, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtEmail, dgbc);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setForeground(btnColor);
        lblAddress.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtAddress = new JLabel(address);
        txtAddress.setOpaque(true);
        txtAddress.setBackground(inputBg);
        txtAddress.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 4; detailPanel.add(lblAddress, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtAddress, dgbc);

        JLabel lblRoll = new JLabel("CRN");
        lblRoll.setForeground(btnColor);
        lblRoll.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtRoll = new JLabel(roll);
        txtRoll.setOpaque(true);
        txtRoll.setBackground(inputBg);
        txtRoll.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 5; detailPanel.add(lblRoll, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtRoll, dgbc);

        JLabel lblReg = new JLabel("Registration Number");
        lblReg.setForeground(btnColor);
        lblReg.setFont(new Font("Arial", Font.BOLD, 14));
        JLabel txtReg = new JLabel(reg);
        txtReg.setOpaque(true); txtReg.setBackground(inputBg); txtReg.setBorder(new LineBorder(btnColor, 1, true));
        dgbc.gridx = 0; dgbc.gridy = 6; detailPanel.add(lblReg, dgbc);
        dgbc.gridx = 1; detailPanel.add(txtReg, dgbc);

        // --- BUTTON PANEL ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(boxBg);
        JButton backBtn = new JButton("Back to Login");
        backBtn.setPreferredSize(new Dimension(150,40));
        backBtn.setBackground(btnColor); backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Arial", Font.BOLD, 16)); backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> {
            new LoginPage();
            frame.dispose(); });
        buttonPanel.add(backBtn);

        // --- ADD TO CARD ---
        card.add(detailPanel);
        card.add(Box.createRigidArea(new Dimension(0,20)));
        card.add(buttonPanel);

        frame.add(card, gbc);
        frame.getContentPane().setBackground(bg);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new ProfilePage("test@gmail.com");
    }
}
