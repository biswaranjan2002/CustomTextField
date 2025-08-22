module org.raymedis.customtextfield {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.raymedis.customtextfield to javafx.fxml;
    opens org.raymedis.customtextfield.utils to javafx.fxml; // <-- Add this line
    exports org.raymedis.customtextfield;
    exports org.raymedis.customtextfield.utils;
}