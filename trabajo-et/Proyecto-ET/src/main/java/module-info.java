module cl.duoc.proyectoet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;


    opens cl.duoc.proyectoet to javafx.fxml;
    exports cl.duoc.proyectoet;
    exports cl.duoc.proyectoet.controller;
    opens cl.duoc.proyectoet.controller to javafx.fxml;
}