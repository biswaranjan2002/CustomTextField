package org.raymedis.customtextfield;

import javafx.event.ActionEvent;
import org.raymedis.customtextfield.utils.CustomTextField;

public class HelloController {

    public CustomTextField textfield1;
    public CustomTextField textfield2;

    public void click(ActionEvent actionEvent) {
        System.out.println("User Entered: " +textfield1.getTextField().getText());
        System.out.println("User Entered: " +textfield2.getTextField().getText());

    }
}
