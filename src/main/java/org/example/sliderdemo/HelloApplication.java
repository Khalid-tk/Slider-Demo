package org.example.sliderdemo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private Slider slider1, slider2, slider3;

    private Label label;


    public void start(Stage stage) throws IOException {
        label = new Label("Try dragging the knobs on the sliders! ");
        label.setFont(Font.font(18));

        slider1 = new Slider(0,10,5);

        slider2 = new Slider();
        slider2.setMajorTickUnit(25);
        slider2.setMinorTickCount(5);
        slider2.setSnapToTicks(true);

        slider3 = new Slider(2000, 2100,2022);
        slider3.setMajorTickUnit(50);
        slider3.setMinorTickCount(49);
        slider3.setShowTickLabels(true);
        slider3.setSnapToTicks(true);

        slider1.valueProperty().addListener( e -> sliderValueChanged(slider1));
        slider2.valueProperty().addListener( e -> sliderValueChanged(slider2));
        slider3.valueProperty().addListener( e -> sliderValueChanged(slider3));

        VBox root = new VBox(12, label, slider1, slider2, slider3);
        root.setStyle("-fx-background-color: white, -fx-border-color: black;");
        root.setPadding(new Insets(15));
        Scene scene = new Scene(root);
        stage.setTitle("Slider Demo");
        stage.setScene(scene);
        stage.show();
    }

    private void sliderValueChanged(Slider whichSlider) {
        String str;
        if (whichSlider == slider1)
            str = String.format("First slider value is now %1.2f", slider1.getValue());
        else if(whichSlider == slider2)
            str = String.format("Second slider value is now %1.2f", slider2.getValue());
        else
            str = String.format("Third slider value is now %1.2f", slider3.getValue());
        label.setText(str);
    }
}
