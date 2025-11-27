package gui.guiSportverein;

import business.SportvereinModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.Observer;

public class SportvereinView implements Observer {

	
	private SportvereinModel sportvereinModel;
	private SportvereinControl sportvereinControl;
	public SportvereinView( SportvereinControl sportvereinControl,  SportvereinModel sportvereinModel,Stage primaryStage) {
		super();
		this.sportvereinModel = sportvereinModel;
		this.sportvereinControl = sportvereinControl;
		sportvereinModel.addObserver(this);
		
		Scene scene = new Scene(this.pane, 700, 340);
    	primaryStage.setScene(scene);
    	primaryStage.setTitle("Verwaltung von Sportvereinen");
    	primaryStage.show();
    	this.initKomponenten();
		this.initListener();
		
	}
	
	
	private Pane pane     					= new  Pane();
    private Label lblEingabe    	 		= new Label("Eingabe");
    private Label lblAnzeige   	 	    	= new Label("Anzeige");
    private Label lblName 					= new Label("Name:");
    private Label lblOrt   		 			= new Label("Ort:");
    private Label lblAnzahlMitglieder  	 	= new Label("Anzahl Mitglieder:");
    private Label lblAnzahlEhemaligerMitglieder   	
     										= new Label("Anzahl ehemaliger Mitgl.:");
    private Label lblSportarten  			= new Label("Sportarten:");
    private TextField txtName 	 			= new TextField();
    private TextField txtOrt				= new TextField();
    private TextField txtAnzahlMitglieder	= new TextField();
    private TextField txtAnzahlEhemaligerMitglieder	
    										= new TextField();
    private TextField txtSportarten	 		= new TextField();
    private TextArea txtAnzeige  			= new TextArea();
    private Button btnEingabe 		 		= new Button("Eingabe");
    private Button btnAnzeige 		 		= new Button("Anzeige");
    private MenuBar mnbrMenuLeiste  		= new MenuBar();
    private Menu mnDatei             		= new Menu("Datei");
    private MenuItem mnItmCsvImport 		= new MenuItem("csv-Import");
    private MenuItem mnItmTxtImport 		= new MenuItem("txt-Import");
    private MenuItem mnItmCsvExport 		= new MenuItem("csv-Export");    
	
    private void initKomponenten(){
       	// Labels
    	lblEingabe.setLayoutX(20);
    	lblEingabe.setLayoutY(40);
    	Font font = new Font("Arial", 24); 
    	lblEingabe.setFont(font);
    	lblEingabe.setStyle("-fx-font-weight: bold;"); 
    	lblAnzeige.setLayoutX(400);
    	lblAnzeige.setLayoutY(40);
      	lblAnzeige.setFont(font);
       	lblAnzeige.setStyle("-fx-font-weight: bold;"); 
       	lblName.setLayoutX(20);
    	lblName.setLayoutY(90);
    	lblOrt.setLayoutX(20);
    	lblOrt.setLayoutY(130);
    	lblAnzahlMitglieder.setLayoutX(20);
    	lblAnzahlMitglieder.setLayoutY(170);
    	lblAnzahlEhemaligerMitglieder.setLayoutX(20);
    	lblAnzahlEhemaligerMitglieder.setLayoutY(210);
    	lblSportarten.setLayoutX(20);
    	lblSportarten.setLayoutY(250);    	
       	pane.getChildren().addAll(lblEingabe, lblAnzeige, 
       		lblName, lblOrt, lblAnzahlMitglieder,
       		lblAnzahlEhemaligerMitglieder, lblSportarten);
    
    	// Textfelder
     	txtName.setLayoutX(170);
    	txtName.setLayoutY(90);
    	txtName.setPrefWidth(200);
    	txtOrt.setLayoutX(170);
    	txtOrt.setLayoutY(130);
    	txtOrt.setPrefWidth(200);
    	txtAnzahlMitglieder.setLayoutX(170);
    	txtAnzahlMitglieder.setLayoutY(170);
    	txtAnzahlMitglieder.setPrefWidth(200);
      	txtAnzahlEhemaligerMitglieder.setLayoutX(170);
    	txtAnzahlEhemaligerMitglieder.setLayoutY(210);
    	txtAnzahlEhemaligerMitglieder.setPrefWidth(200);
    	txtSportarten.setLayoutX(170);
    	txtSportarten.setLayoutY(250);
    	txtSportarten.setPrefWidth(200);
      	pane.getChildren().addAll( 
     		txtName, txtOrt, txtAnzahlMitglieder,
     		txtAnzahlEhemaligerMitglieder, txtSportarten);
     	
        // Textbereich	
        txtAnzeige.setEditable(false);
     	txtAnzeige.setLayoutX(400);
    	txtAnzeige.setLayoutY(90);
     	txtAnzeige.setPrefWidth(270);
    	txtAnzeige.setPrefHeight(185);
       	pane.getChildren().add(txtAnzeige); 
       	
        // Buttons
        btnEingabe.setLayoutX(20);
        btnEingabe.setLayoutY(290);
        btnAnzeige.setLayoutX(400);
        btnAnzeige.setLayoutY(290);
        pane.getChildren().addAll(btnEingabe, btnAnzeige); 
        
 		// Menue
  	    this.mnbrMenuLeiste.getMenus().add(mnDatei);
  	    this.mnDatei.getItems().add(mnItmCsvImport);
  	    this.mnDatei.getItems().add(mnItmTxtImport);
  	    this.mnDatei.getItems().add(new SeparatorMenuItem());
  	    this.mnDatei.getItems().add(mnItmCsvExport);
 	    pane.getChildren().add(mnbrMenuLeiste);
   }
   
   private void initListener() {
	    btnEingabe.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
            	sportvereinControl.nehmeSportvereinAuf();
            	sportvereinModel.notifyObservers();
            }
	    });
	    btnAnzeige.setOnAction(new EventHandler<ActionEvent>() {
	    	@Override
	        public void handle(ActionEvent e) {
	            zeigeSportvereineAn();
	            sportvereinModel.notifyObservers();
	        } 
   	    });
	    mnItmCsvImport.setOnAction(new EventHandler<ActionEvent>() {
	    	@Override
	        public void handle(ActionEvent e) {
	    		sportvereinControl.leseAusDatei("csv");
	    		//sportvereinModel.notifyObservers();
	    	}
	    });
	    mnItmTxtImport.setOnAction(new EventHandler<ActionEvent>() {
		    @Override
		    public void handle(ActionEvent e) {
		    	sportvereinControl.leseAusDatei("txt");
		    	//sportvereinModel.notifyObservers();
		    }
    	});
	    mnItmCsvExport.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				//sportvereinControl.schreibeSportvereineInCsvDatei();
			}	
	    });
    }
   
   public void zeigeSportvereineAn(){
   	if(this.sportvereinModel.getSportverein() != null){
   		txtAnzeige.setText(
   			this.sportvereinModel.getSportverein().gibSportvereinZurueck(' '));
   	}
   	else{
   		zeigeInformationsfensterAn("Bisher wurde keine Sportverein aufgenommen!");
   	}
   }
   
   public void zeigeInformationsfensterAn(String meldung){
   	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
   		"Information", meldung).zeigeMeldungsfensterAn();
   }	
   
   void zeigeFehlermeldungsfensterAn(String meldung){
      	new MeldungsfensterAnzeiger(AlertType.ERROR,
       	"Fehler", meldung).zeigeMeldungsfensterAn();
   }

public TextField getTxtName() {
	return txtName;
}

public void setTxtName(TextField txtName) {
	this.txtName = txtName;
}

public TextField getTxtOrt() {
	return txtOrt;
}

public void setTxtOrt(TextField txtOrt) {
	this.txtOrt = txtOrt;
}

public TextField getTxtAnzahlMitglieder() {
	return txtAnzahlMitglieder;
}

public void setTxtAnzahlMitglieder(TextField txtAnzahlMitglieder) {
	this.txtAnzahlMitglieder = txtAnzahlMitglieder;
}

public TextField getTxtAnzahlEhemaligerMitglieder() {
	return txtAnzahlEhemaligerMitglieder;
}

public void setTxtAnzahlEhemaligerMitglieder(TextField txtAnzahlEhemaligerMitglieder) {
	this.txtAnzahlEhemaligerMitglieder = txtAnzahlEhemaligerMitglieder;
}

public TextField getTxtSportarten() {
	return txtSportarten;
}

public void setTxtSportarten(TextField txtSportarten) {
	this.txtSportarten = txtSportarten;
}

@Override
public void update() {
	// TODO Auto-generated method stub
	zeigeSportvereineAn();
}
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
	
   
	
	
	
}
