import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
public class JavaFxTest extends Application {
    public static void main(String[] args) {
        launch();
    }
    @Override
    public void start(Stage stage){
        stage.setTitle("Video Player Test");
        //stage.show();
        StackPane root = new StackPane();
        Scene scene=new Scene(root,800,600);
        stage.setScene(scene);
        stage.show();

    }

}