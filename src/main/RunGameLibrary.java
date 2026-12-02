package main;

import javafx.application.Application;
import view.StartGUI;

/**
 * Entry point for launching the Game Library System desktop application.
 *
 * @author Yordan
 * @version 1.0
 */
public class RunGameLibrary
{
  /**
   * Main method starting the JavaFX application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args)
  {
    Application.launch(StartGUI.class);
  }
}