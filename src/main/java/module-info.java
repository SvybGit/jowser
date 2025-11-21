module io.github.svybgit.jowser {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.github.svybgit.jowser to javafx.fxml;
    exports io.github.svybgit.jowser;
}