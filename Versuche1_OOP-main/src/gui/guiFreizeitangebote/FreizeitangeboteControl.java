package gui.guiFreizeitangebote;



import business.SportvereinModel;
import javafx.stage.Stage;




public class FreizeitangeboteControl {	
	
	
	
	private FreizeitangeboteView freizeitangeboteView;

	private SportvereinModel sportvereinModel;
	
	
	public FreizeitangeboteControl(Stage primaryStage){
 		this.sportvereinModel = sportvereinModel.getInstnace();		
		this.freizeitangeboteView = new FreizeitangeboteView(this, primaryStage,sportvereinModel);
	}
}

