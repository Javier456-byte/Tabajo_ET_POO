module cl.duoc.proyectoet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires java.sql;


    opens cl.duoc.proyectoet to javafx.fxml;
    exports cl.duoc.proyectoet;
    exports cl.duoc.proyectoet.controller;
    opens cl.duoc.proyectoet.controller to javafx.fxml;
}