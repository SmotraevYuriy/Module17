package medium2;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class UserView extends JFrame {

    private JTextField userNameField;
    private JTextField passwordField;
    private JButton submitButton;
    private JLabel labelName;
    private JLabel labelPassword;
    private JButton cancelButton;

    public UserView() {
        userNameField = new JTextField();
        userNameField.setBounds(70, 10, 160, 20);

        passwordField = new JTextField();
        passwordField.setBounds(70, 40, 160, 20);

        labelName = new JLabel("Имя:");
        labelName.setBounds(10, 10, 60, 20);

        labelPassword = new JLabel("Пароль:");
        labelPassword.setBounds(10, 40, 60, 20);

        submitButton = new JButton("Ок");
        submitButton.setBorder(new LineBorder(Color.BLACK));
        submitButton.setBounds(70, 70, 70, 20);

        cancelButton = new JButton("Отмена");
        cancelButton.setBorder(new LineBorder(Color.BLACK));
        cancelButton.setBounds(150, 70, 70, 20);


        add(userNameField);
        add(submitButton);
        add(passwordField);
        add(labelName);
        add(labelPassword);
        add(cancelButton);
        setTitle("Окно авторизации");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
    }



    public JButton getSubmitButton() {
        return submitButton;
    }

    public String getUserName() {
        return userNameField.getText();
    }

    public JButton getCancelButton() {
        return cancelButton;
    }

    public String getPassword() {
        return passwordField.getText();
    }
}
