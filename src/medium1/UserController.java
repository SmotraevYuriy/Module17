package medium1;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserController {

    private UserModel model;
    private UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
        view.getSubmitButton()
                .addActionListener(submitListener);
    }

    ActionListener submitListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String viewUserName = view.getUserName();
            model.setName(viewUserName);

            String userName = model.getName();

            if (userName != null && !userName.trim().isEmpty()) {
                if (view.getLabel() != null) {
                    view.remove(view.getLabel());
                }

                JLabel label = new JLabel("Имя: " + userName);
                label.setBounds(10, 70, 80, 20);
                label.setBorder(new LineBorder(Color.BLACK));

                view.setLabel(label);
                view.add(label);

                view.revalidate();
                view.repaint();
            }
        }
    };

}
