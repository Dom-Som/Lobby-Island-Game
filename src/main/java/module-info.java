module org.example.psp {
    requires javafx.controls;
    requires javafx.fxml;
    requires junit;
    requires org.junit.jupiter.api; // jei naudojiesi JUnit 5
    exports org.example.psp; // jei turi viešus paketus
    exports org.example.psp.gameFiles to junit; // čia svarbiausia

    opens org.example.psp.gameFiles to junit; // reikia reflection testams
    opens org.example.psp.tileFiles to junit;
    exports org.example.psp.tests to junit;
    opens org.example.psp.tests to junit;
}
