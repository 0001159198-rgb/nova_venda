module com.senai.nova_venda {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.senai.nova_venda to javafx.fxml;
    exports com.senai.nova_venda;
}