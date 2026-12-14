import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.sql.*;

public class LoginPage {

    public LoginPage() {
        // --- FRAME ---
        JFrame frame = new JFrame("Login Page");
        //frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900,800);
        frame.setLayout(new GridBagLayout());

        // --- COLORS ---
        Color bg = Color.decode("#ffe6e6");        // soft background
        Color boxBg = Color.decode("#ffc4c4");     // pastel pink for card
        Color btnColor = Color.decode("#ff7f7f");  // button color & text inside card
        Color inputBg = Color.decode("#ffe0e0");   // subtle input background

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;

        // --- INFORMATION LABEL ABOVE CARD ---
        JLabel infoLabel = new JLabel(
                "<html><center>This is the official website for the current M2 third-semester students<br>" +
                        "of the 2024 intake to log in to their accounts.</center></html>"
        );
        infoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoLabel.setForeground(btnColor); // match button color
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 0, 20, 0);
        frame.add(infoLabel, gbc);

        // --- MAIN CARD PANEL ---
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(boxBg);
        card.setPreferredSize(new Dimension(380, 420));
        card.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);

        // --- TITLE ---
        JLabel title = new JLabel("WELCOME BACK!");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(btnColor); // button color
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        card.add(title);

        // --- EMAIL FIELD ---
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setForeground(btnColor);
        lblEmail.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField txtEmail = new JTextField(20);
        txtEmail.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txtEmail.setBackground(inputBg);
        txtEmail.setForeground(Color.darkGray); // text input black
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        lblEmail.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtEmail.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(lblEmail);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(txtEmail);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- PASSWORD FIELD ---
        JLabel lblPass = new JLabel("Password");
        lblPass.setForeground(btnColor);
        lblPass.setFont(new Font("Arial", Font.BOLD, 14));
        JPasswordField txtPass = new JPasswordField(20);
        txtPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txtPass.setBackground(inputBg);
        txtPass.setForeground(Color.DARK_GRAY); // text input black
        txtPass.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(btnColor, 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(lblPass);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(txtPass);
        card.add(Box.createRigidArea(new Dimension(0, 25)));

        // --- LOGIN BUTTON ---
        JButton loginBtn = new JButton("Login");
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setPreferredSize(new Dimension(150, 40));
        loginBtn.setMaximumSize(new Dimension(150, 40));
        loginBtn.setBackground(btnColor);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        card.add(loginBtn);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        // --- SEPARATOR ---
        JSeparator separator = new JSeparator();
        separator.setPreferredSize(new Dimension(300, 2));
        separator.setForeground(Color.WHITE);
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(separator);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        // --- SIGN-UP LABEL ---
        JLabel signUpLabel = new JLabel("New user?");
        signUpLabel.setForeground(btnColor);
        signUpLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        signUpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(signUpLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        // --- SIGN-UP BUTTON ---
        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        signupBtn.setPreferredSize(new Dimension(150, 40));
        signupBtn.setMaximumSize(new Dimension(150, 40));
        signupBtn.setBackground(btnColor);
        signupBtn.setForeground(Color.WHITE);
        signupBtn.setFocusPainted(false);
        signupBtn.setFont(new Font("Arial", Font.BOLD, 16));
        card.add(signupBtn);

        // --- ADD CARD TO FRAME ---
        frame.add(card, gbc);
        frame.getContentPane().setBackground(bg);
        frame.setVisible(true);

        // --- LOGIN BUTTON ACTION ---
        loginBtn.addActionListener(e -> {
            String email = txtEmail.getText().trim();
            String password = new String(txtPass.getPassword());

            if(email.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(frame, "Please enter email and password!");
                return;
            }

            try (
                    Connection con = DriverManager.getConnection(
                            "jdbc:mysql://127.0.0.1:3306/student_portal", "root", "Nisemang1!"
                    );
            ){


                String query = "SELECT * FROM student_accounts WHERE email=? AND password=?";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setString(1, email);
                pst.setString(2, password);
                ResultSet rs = pst.executeQuery();

                if(rs.next()){
                    JOptionPane.showMessageDialog(frame, "Login Successful!");
                    new ProfilePage(email); // open profile page
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid email or password!");
                }
            } catch(SQLException ex){
                JOptionPane.showMessageDialog(frame, "Database error: " + ex.getMessage());
            }
        });

        // --- SIGN-UP BUTTON ACTION ---
        signupBtn.addActionListener(e -> {
            new SignUp();
            frame.dispose();
        });
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
