module com.julian.qa.ecommerceautomation {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.julian.qa.ecommerceautomation to javafx.fxml;
    exports com.julian.qa.ecommerceautomation;
}