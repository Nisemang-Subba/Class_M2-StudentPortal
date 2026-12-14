import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.sql.*;

public class SignUp {

    public SignUp() {
        JFrame frame = new JFrame("Signup Page");
        frame.setSize(900, 700);
        //frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());

        // COLORS
        Color bg = Color.decode("#ffe6e6");
        Color boxBg = Color.decode("#ffc4c4");
        Color btnColor = Color.decode("#ff7f7f");
        Color inputBg = Color.decode("#ffe0e0");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;

        // CARD PANEL
        JPanel card = new JPanel();
        card.setBackground(boxBg);
        card.setPreferredSize(new Dimension(500, 650));
        card.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        gbc.gridy = 1;
        gbc.insets = new Insets(0,0,0,0);

        // TITLE
        JLabel title = new JLabel("CREATE YOUR STUDENT ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(btnColor);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(0,0,20,0));
        card.add(title);

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(boxBg);
        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.insets = new Insets(10, 10, 10, 10);
        fgbc.anchor = GridBagConstraints.WEST;
        fgbc.fill = GridBagConstraints.HORIZONTAL;


        // Full Name
        JLabel lblFullName = new JLabel("Full Name");
        lblFullName.setForeground(btnColor);
        lblFullName.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 0;
        formPanel.add(lblFullName, fgbc);

        JTextField txtFullName = new JTextField(20);
        txtFullName.setBackground(inputBg);
        txtFullName.setForeground(Color.BLACK);
        txtFullName.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 0;
        formPanel.add(txtFullName, fgbc);

        // Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setForeground(btnColor);
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 1;
        formPanel.add(lblPassword, fgbc);

        JPasswordField txtPassword = new JPasswordField(20);
        txtPassword.setBackground(inputBg);
        txtPassword.setForeground(Color.BLACK);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 1;
        formPanel.add(txtPassword, fgbc);

        // Gender
        JLabel lblGender = new JLabel("Gender");
        lblGender.setForeground(btnColor);
        lblGender.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 2;
        formPanel.add(lblGender, fgbc);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        genderPanel.setBackground(boxBg);
        JRadioButton rbMale = new JRadioButton("Male");
        JRadioButton rbFemale = new JRadioButton("Female");
        rbMale.setBackground(boxBg); rbFemale.setBackground(boxBg);
        rbMale.setForeground(btnColor); rbFemale.setForeground(btnColor);
        rbMale.setFocusPainted(false); rbFemale.setFocusPainted(false);
        ButtonGroup bgGroup = new ButtonGroup();
        bgGroup.add(rbMale); bgGroup.add(rbFemale);
        genderPanel.add(rbMale); genderPanel.add(rbFemale);
        fgbc.gridx = 1; fgbc.gridy = 2;
        formPanel.add(genderPanel, fgbc);

        // Date of Birth
        JLabel lblDOB = new JLabel("Date of Birth");
        lblDOB.setForeground(btnColor); lblDOB.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 3;
        formPanel.add(lblDOB, fgbc);

        JTextField txtDOB = new JTextField(20);
        txtDOB.setBackground(inputBg); txtDOB.setForeground(Color.BLACK);
        txtDOB.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 3;
        formPanel.add(txtDOB, fgbc);

        // Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setForeground(btnColor); lblEmail.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 4;
        formPanel.add(lblEmail, fgbc);

        JTextField txtEmail = new JTextField(20);
        txtEmail.setBackground(inputBg); txtEmail.setForeground(Color.BLACK);
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 4;
        formPanel.add(txtEmail, fgbc);

        // Address
        JLabel lblAddress = new JLabel("Address");
        lblAddress.setForeground(btnColor); lblAddress.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 5;
        formPanel.add(lblAddress, fgbc);

        JTextField txtAddress = new JTextField(20);
        txtAddress.setBackground(inputBg); txtAddress.setForeground(Color.BLACK);
        txtAddress.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 5;
        formPanel.add(txtAddress, fgbc);

        // Roll Number
        JLabel lblRoll = new JLabel("CRN");
        lblRoll.setForeground(btnColor); lblRoll.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 6;
        formPanel.add(lblRoll, fgbc);

        JTextField txtRoll = new JTextField(20);
        txtRoll.setBackground(inputBg); txtRoll.setForeground(Color.BLACK);
        txtRoll.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 6;
        formPanel.add(txtRoll, fgbc);

        // Registration Number
        JLabel lblReg = new JLabel("Registration Number");
        lblReg.setForeground(btnColor); lblReg.setFont(new Font("Arial", Font.BOLD, 14));
        fgbc.gridx = 0; fgbc.gridy = 7;
        formPanel.add(lblReg, fgbc);

        JTextField txtReg = new JTextField(20);
        txtReg.setBackground(inputBg); txtReg.setForeground(Color.BLACK);
        txtReg.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5,10,5,10)
        ));
        fgbc.gridx = 1; fgbc.gridy = 7;
        formPanel.add(txtReg, fgbc);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(boxBg);

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setPreferredSize(new Dimension(150, 40));
        signupBtn.setMaximumSize(new Dimension(150, 40));
        signupBtn.setBackground(btnColor); signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false); signupBtn.setFont(new Font("Arial", Font.BOLD, 16));

        JButton backBtn = new JButton("Back to Login");
        backBtn.setPreferredSize(new Dimension(150, 40));
        backBtn.setMaximumSize(new Dimension(150, 40));
        backBtn.setBackground(btnColor); backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false); backBtn.setFont(new Font("Arial", Font.BOLD, 16));

        buttonPanel.add(signupBtn); buttonPanel.add(backBtn);

        // ADD TO CARD
        card.add(formPanel); card.add(Box.createRigidArea(new Dimension(0,20))); card.add(buttonPanel);
        frame.add(card, gbc); frame.getContentPane().setBackground(bg); frame.setVisible(true);

        // SIGNUP LOGIC
        signupBtn.addActionListener(e -> {
            String name = txtFullName.getText();
            String password = new String(txtPassword.getPassword());
            String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "";
            String dob = txtDOB.getText();
            String email = txtEmail.getText();
            String address = txtAddress.getText();
            String roll = txtRoll.getText();
            String reg = txtReg.getText();

            if(name.isEmpty() || password.isEmpty() || gender.isEmpty() || dob.isEmpty() || email.isEmpty() || address.isEmpty() ||
                    roll.isEmpty() || reg.isEmpty()){
                JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                return;
            }

            try (
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://127.0.0.1:3306/student_portal",
                            "root", "Nisemang1!"
                );
            ){

                String query = "INSERT INTO student_accounts(name, gender, date_of_birth, email, password, address, roll_number, registration_number) VALUES(?,?,?,?,?,?,?,?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, name);
                pst.setString(2, gender);
                pst.setString(3, dob);
                pst.setString(4, email);
                pst.setString(5, password);
                pst.setString(6, address);
                pst.setString(7, roll);
                pst.setString(8, reg);

                pst.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Account created successfully!");

                new LoginPage();
                frame.dispose();

            } catch(SQLException ex){
                JOptionPane.showMessageDialog(frame, "Database error: "+ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> {
            new LoginPage();
            frame.dispose();
        });
    }

    public static void main(String[] args){
        new SignUp();
    }
}
