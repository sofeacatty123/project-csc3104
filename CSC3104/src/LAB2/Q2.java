package LAB2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class Q2 extends Application{
		//fields for user input 
	    private TextField nameField;
	    private TextField ProductCodeField;
	    private TextField PriceField;
	    private TextField qtyField;
	    private Label resultLabel;
	    
	public void start(Stage primaryStage) {
		 VBox parentVBox = getVBox();// Main container holding title and form layout
	        // Create the scene and set it on the stage
	        Scene scene = new Scene(parentVBox, 400, 350);
	        primaryStage.setScene(scene);
	        primaryStage.setTitle("Price Calculator");
	        primaryStage.show();
	}   
	  // Method to create the layout in a VBox
	  private VBox getVBox() {
	    	
		GridPane pane=new GridPane();
		pane.setPadding(new Insets(12,14,13,14)); //set padding around the pane
		pane.setHgap(6); //horizontal gap between element
		pane.setVgap(5);
		
		// Title text at top
        Text title = new Text("Product Calculator");
        title.setFont(Font.font(18));
        title.setUnderline(true);

        // Add fields to GridPane in (column, row) format
	    pane.add(new Label("Product code: "), 0, 0);
	    ProductCodeField = new TextField();
	    pane.add(ProductCodeField, 1, 0);
	    
        pane.add(new Label("Name:"), 0, 1);
        nameField = new TextField();
        pane.add(nameField, 1, 1);

        pane.add(new Label("Price(unit): RM "), 0, 2);
        PriceField = new TextField();
        pane.add(PriceField, 1, 2);

        pane.add(new Label("Quantity: "), 0, 3);
        qtyField = new TextField();
        pane.add(qtyField, 1, 3);

        //calculate total
		Button calcButton=new Button("Calculate Total"); //button to calculate total
		pane.add(calcButton, 1, 4);// add button for third row,second column
		
	    // Label to display the result (total price)
        resultLabel = new Label();
        pane.add(resultLabel, 1, 5);
		
		
		//set an action to calculate button
		calcButton.setOnAction(e->{
			try {
				 // Parsing price and quantity input from the text fields
				double price=Double.parseDouble(PriceField.getText());
				int quantity=Integer.parseInt(qtyField.getText());
				
				// Getting product code and name
				String productCode= ProductCodeField.getText();
				String name = nameField.getText();
				
				// Calculating total and discount
				double total= price*quantity;
				double discount=0;;
				double totalAfterDiscount;
				
				if(total<=500) {
					discount=0.03;
				}else if(total<=5000) {
					discount=0.075;
				}else if(total<=10000) {
					discount=0.1;
				}else if (total<=15000) {
					discount=0.15;
				}
				
				//calculate final price after discount
				totalAfterDiscount= total-(total*discount);
				resultLabel.setText(String.format("Product code :%s\nName:%s\nPrice(UNIT): RM%.2f\nQuantity:%s\nTotal Price: RM%.2f\nDiscount:%.0f%% \nTotal after discount: RM%.2f ",
				         productCode,name,price,quantity,total,discount*100,totalAfterDiscount));
				
			}catch(NumberFormatException ex) {
				resultLabel.setText("Invalid input. Please enter numbers");
			}
		});
		 // VBox to arrange title and form vertically
        VBox parentVBox = new VBox(10, title, pane);
        parentVBox.setAlignment(Pos.CENTER);

        return parentVBox;
    }
		
		 

public static void main(String[]args) {
	launch(args);
}

}



