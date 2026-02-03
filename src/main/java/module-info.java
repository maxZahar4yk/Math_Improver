module math.imprvr.math_improver {
    requires javafx.controls;
    requires javafx.fxml;
            
                            
    opens math.imprvr.math_improver to javafx.fxml;
    exports math.imprvr.math_improver;
    exports math.imprvr.math_improver.math;
    opens math.imprvr.math_improver.math to javafx.fxml;
}