package view;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.GameLibraryManager;

/**
 * Initializes the shared GameLibraryManager, loads the main window and CSS stylesheet,
 * and shows the primary Stage.
 *
 * @author Yordan
 * @version 1.0
 */
public class StartGUI extends Application
{
  /**
   * Sets up the primary window and displays MainGUI.
   *
   * @param window the primary JavaFX Stage
   * @throws IOException if any FXML view file cannot be loaded
   */
  @Override
  public void start(Stage window) throws IOException
  {
    GameLibraryManager manager = new GameLibraryManager();
    MainGUI mainGUI = new MainGUI(manager);

    Scene scene = new Scene(mainGUI.getRoot(), 1024, 620);
    scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

    window.setTitle("Game Library System");
    window.setScene(scene);
    window.show();
  }
}