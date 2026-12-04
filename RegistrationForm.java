
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends Frame {

    RegistrationForm() {

        setTitle("Registration Form");
        setSize(400, 500);
        setLayout(null);

        // Title
        Label title = new Label("Registration Form");
        title.setBounds(120, 40, 180, 30);
        add(title);

        // Name
        Label name = new Label("Name:");
        name.setBounds(50, 100, 100, 25);
        add(name);

        TextField tfname = new TextField();
        tfname.setBounds(160, 100, 180, 25);
        add(tfname);

        // Email
        Label email = new Label("Email:");
        email.setBounds(50, 140, 100, 25);
        add(email);

        TextField tfemail = new TextField();
        tfemail.setBounds(160, 140, 180, 25);
        add(tfemail);

        // Password
        Label password = new Label("Password:");
        password.setBounds(50, 180, 100, 25);
        add(password);

        TextField tfpassword = new TextField();
        tfpassword.setEchoChar('*');
        tfpassword.setBounds(160, 180, 180, 25);
        add(tfpassword);

        // Gender
        Label gender = new Label("Gender:");
        gender.setBounds(50, 220, 100, 25);
        add(gender);

        CheckboxGroup cg = new CheckboxGroup();

        Checkbox male = new Checkbox("Male", cg, false);
        male.setBounds(160, 220, 60, 25);
        add(male);

        Checkbox female = new Checkbox("Female", cg, false);
        female.setBounds(230, 220, 80, 25);
        add(female);

        // Hobbies
        Label hobbies = new Label("Hobbies:");
        hobbies.setBounds(50, 260, 100, 25);
        add(hobbies);

        Checkbox cricket = new Checkbox("Cricket");
        cricket.setBounds(160, 260, 80, 25);
        add(cricket);

        Checkbox music = new Checkbox("Music");
        music.setBounds(250, 260, 80, 25);
        add(music);

        // City
        Label city = new Label("City:");
        city.setBounds(50, 300, 100, 25);
        add(city);

        Choice choice = new Choice();
        choice.add("Nagpur");
        choice.add("Pune");
        choice.add("Mumbai");
        choice.add("Delhi");

        choice.setBounds(160, 300, 180, 25);
        add(choice);

        // Submit Button
        Button submit = new Button("Submit");
        submit.setBounds(100, 370, 80, 30);
        add(submit);

        // Reset Button
        Button reset = new Button("Reset");
        reset.setBounds(210, 370, 80, 30);
        add(reset);

        // Submit Action
        submit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String n = tfname.getText();
                String em = tfemail.getText();
                String p = tfpassword.getText();

                String g = cg.getSelectedCheckbox() == null
                        ? "Not selected"
                        : cg.getSelectedCheckbox().getLabel();

                System.out.println("----- Registration Details -----");

                System.out.println("Name: " + n);
                System.out.println("Email: " + em);
                System.out.println("Password: " + p);
                System.out.println("Gender: " + g);

                System.out.println("Cricket: " + cricket.getState());
                System.out.println("Music: " + music.getState());

                System.out.println("City: " + choice.getSelectedItem());

                System.out.println("Registration Successful!");
            }
        });

        // Reset Action
        reset.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                tfname.setText("");
                tfemail.setText("");
                tfpassword.setText("");

                cg.setSelectedCheckbox(null);

                cricket.setState(false);
                music.setState(false);

                choice.select(0);

                System.out.println("Form Reset Successfully!");
            }
        });

        // Close Window
        addWindowListener(new WindowAdapter() {

            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    // Main Method
    public static void main(String[] args) {

        new RegistrationForm();
    }
}
