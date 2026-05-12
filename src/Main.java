import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

import ui.LoginPage;

public class Main {

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    new FlatDarkLaf()
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        new LoginPage();
    }
}
