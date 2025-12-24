package application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import java.io.File;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;


public class Controller implements Initializable{

	@FXML
	private MenuItem newFile;
	
	@FXML
	private MenuItem newFolder;
	
	@FXML
    private void handleNewFile(ActionEvent event) {
        System.out.println("New File option selected.");
	}
	
	@FXML
    private void handleNewFolder(ActionEvent event) {
        System.out.println("New Folder option selected.");
	}
	
	@FXML
	private VBox fileDisplayPane; // This is the VBox where files will be shown

	public void loadDirectoryContent(String path) {
	    File directory = new File(path);
	    if (directory.isDirectory()) {
	        fileDisplayPane.getChildren().clear(); // Clear the current view
	        File[] files = directory.listFiles();  // Get the list of files and folders
	        if (files != null) {
	            for (File file : files) {
	                Label fileLabel = new Label(file.getName()); // Create a label for each file/folder

	                // Handle folder clicks
	                fileLabel.setOnMouseClicked((MouseEvent e) -> {
	                    if (file.isDirectory()) {
	                        loadDirectoryContent(file.getAbsolutePath()); // If folder, load its contents
	                    } else {
	                        openFile(file); // If file, handle opening it
	                    }
	                });

	                // Add the file/folder label to the VBox
	                fileDisplayPane.getChildren().add(fileLabel);
	            }
	        }
	    }
	}

	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		
	}
	
}