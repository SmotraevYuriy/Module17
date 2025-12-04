package medium2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserController {

    private UserModel model;
    private UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
        view.getSubmitButton()
                .addActionListener(submitListener);
        view.getCancelButton().addActionListener(e -> view.dispose());
    }

    ActionListener submitListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String viewUserName = view.getUserName();
            model.setName(viewUserName);
            String viewPassword = view.getPassword();
            model.setPassword(viewPassword);
            if (match()) {
                JOptionPane.showMessageDialog(view, "Здравствуйте " + model.getName());
                view.dispose();
            }


        }
    };

    private boolean match() {
        boolean a = false;

        try (BufferedReader reader = new BufferedReader(new FileReader("passwords.txt"))) {
            List<String> words = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                words.addAll(Arrays.asList(parts));
                if (words.get(0).equals(model.getName()) && words.get(1).equals(model.getPassword())) {
                    a = true;
                    break;
                }
                words.clear();
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return a;
    }
}
