module cl.duoc.proyectoet {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.proyectoet to javafx.fxml;
    exports cl.duoc.proyectoet;
}