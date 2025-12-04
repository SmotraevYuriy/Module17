package medium1;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class UserView extends JFrame {

    private JTextField userNameField; //поле для ввода
    private JButton submitButton; //кнопка
    private JLabel label;

    public UserView() {
        userNameField = new JTextField();
        userNameField.setBounds(10, 10, 80, 20);//позиционирование

        submitButton = new JButton("Submit");
        submitButton.setBorder(new LineBorder(Color.BLACK)); //указание цвета кнопки
        submitButton.setBounds(10, 40, 50, 20);//позиционирование


        add(userNameField); //добавляем объекты на фрейм
        add(submitButton);
        setTitle("User Information");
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

    public JLabel getLabel() {
        return label;
    }

    public void setLabel(JLabel label) {
        this.label = label;
    }
}
