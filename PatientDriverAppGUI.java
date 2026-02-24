/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: this program collects patient's information and information about three procedures and displays the summary
 * Due: 02/23/2026
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Khachatur Kayayan
*/

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextArea;


public class PatientDriverAppGUI extends Application {
	VBox vbox1, vbox2, vbox3, boxP1, boxP2, boxP3, vboxMain; 
	HBox hbox1;
	Button savePt, savePr1, savePr2, savePr3, showOutput, exit;
	TextField iFname, iMname, iLname, iAdress, iCity, iState, iZip, iPhone, iEname, IEphone, pr1, date1, pract1, char1,  pr2, date2, pract2, char2, pr3, date3, pract3, char3;
	Label pInfo;

	TextArea textArea;
	Patient patient;
	Procedure newProcedure1, newProcedure2, newProcedure3;
	public static void main(String[] args) {
		
launch(args);
	}
	@Override
	public void start(Stage newStage) {
		Font font = Font.font("Areal",FontWeight.BOLD, 18);
		Font font2 = Font.font("Areal",FontWeight.BOLD, 14);
		textArea = new TextArea();		 
	//---Labels---
    pInfo = new Label("Patient Information");
	pInfo.setFont(font);
	Label fname	= new Label("First Name:");
	Label mname = new Label("Middle Name:");
	Label lname = new Label("Last Name:");
	Label address = new Label("Address");
	Label city = new Label("City:");
	Label state = new Label("State:");
	Label zip = new Label("ZIP:");
	Label phone = new Label("Phone:");
	Label ename = new Label("Emergency Name:");
	Label ephone = new Label("Emergency Phone:");	
	Label procedures = new Label("Procedures");
	procedures.setFont(font);
	Label procedure1 = new Label("Procedure 1");
	procedure1.setFont(font2);
	Label procedure2 = new Label("Procedure 2");
	procedure2.setFont(font2);
	Label procedure3 = new Label("Procedure 3");
	procedure3.setFont(font2);
	Label pname1 = new Label("Name:");
	Label pdate1 = new Label("Date:");
	Label practitioner1 = new Label("Practitioner:");
	Label charge1 = new Label("Charge($):");	
	Label pname2 = new Label("Name:");
	Label pdate2 = new Label("Date:");
	Label practitioner2 = new Label("Practitioner:");
	Label charge2 = new Label("Charge($):");	
	Label pname3 = new Label("Name:");
	Label pdate3 = new Label("Date:");
	Label practitioner3 = new Label("Practitioner:");
	Label charge3 = new Label("Charge($):");
	
	//---Buttons---
	savePt = new Button("Save Patient");
	savePt.setOnAction(new ButtonHandler());
	savePr1 = new Button("Save Procedure 1");
	savePr1.setOnAction(new ButtonHandler());
	savePr2 = new Button("Save Procedure 2");
	savePr2.setOnAction(new ButtonHandler());
	savePr3 = new Button("Save Procedure 3");
	savePr3.setOnAction(new ButtonHandler());	
	showOutput = new Button("Show Output");
	showOutput.setOnAction(new ButtonHandler());	
	exit = new Button("Exit");
	exit.setOnAction(new ButtonHandler());
	//---TextFields---
	iFname = new TextField ();
	iMname = new TextField ();
	iLname = new TextField ();
	iAdress = new TextField ();
	iCity = new TextField ();
	iState = new TextField ();
	iZip = new TextField ();
	iPhone = new TextField ();
	iEname = new TextField ();
	IEphone = new TextField ();	
	pr1 = new TextField ();
	date1 = new TextField ();
	pract1 = new TextField ();
	char1 = new TextField ();	
	pr2 = new TextField ();
	date2 = new TextField ();
	pract2 = new TextField ();
	char2 = new TextField ();	
	pr3 = new TextField ();
	date3 = new TextField ();
	pract3 = new TextField ();
	char3 = new TextField ();
	
	//---alignment--
	patient = new Patient();
	newProcedure1 = new Procedure();
	newProcedure2 = new Procedure();
	newProcedure3 = new Procedure();
	vbox1 = new VBox(10);
	vbox1.setPadding(new Insets(10));
	vbox1.setAlignment(Pos.TOP_LEFT);
	GridPane gridPane1 = new GridPane();
	gridPane1.setHgap(10);
	gridPane1.setVgap(10);
	gridPane1.add(vbox1, 0, 0);
	gridPane1.setGridLinesVisible(false);
	
	
	GridPane ptPane = new GridPane();	
	ptPane.setHgap(10);
	ptPane.setVgap(5);	
	ptPane.add(fname, 0, 0);
	ptPane.add(mname, 0, 1);
	ptPane.add(lname, 0, 2);
	ptPane.add(address, 0, 3);
	ptPane.add(city, 0, 4);
	ptPane.add(state, 0, 5);
	ptPane.add(zip, 0, 6);
	ptPane.add(phone, 0, 7);
	ptPane.add(ename, 0, 8);
	ptPane.add(ephone, 0, 9);
	
	ptPane.add(iFname, 1, 0);
	ptPane.add(iMname, 1, 1);
	ptPane.add(iLname, 1, 2);
	ptPane.add(iAdress, 1, 3);
	ptPane.add(iCity, 1, 4);
	ptPane.add(iState, 1, 5);
	ptPane.add(iZip, 1, 6);
	ptPane.add(iPhone, 1, 7);
	ptPane.add(iEname, 1, 8);
	ptPane.add(IEphone, 1, 9);

	vbox1.getChildren().addAll(pInfo, ptPane, savePt);
	
	
	vbox2 = new VBox(10);	
	vbox2.setPadding(new Insets(10));
	
	gridPane1.add(vbox2, 1, 0);
	
	GridPane ProcPane = new GridPane();
	ProcPane.setGridLinesVisible(false);

	boxP1 = new VBox(10);
	boxP1.setPadding(new Insets(10));
	gridPane1.setGridLinesVisible(false);
	GridPane ProcPane1 = new GridPane();
	
	ProcPane1.setHgap(10);
	ProcPane1.setVgap(10);
	ProcPane1.add(pname1, 0, 0);
	ProcPane1.add(pdate1, 0, 1);
	ProcPane1.add(practitioner1, 0, 2);
	ProcPane1.add(charge1, 0, 3);
	ProcPane1.add(pr1, 1,0 );
	ProcPane1.add(date1, 1, 1);
	ProcPane1.add(pract1, 1, 2);
	ProcPane1.add(char1, 1, 3);
	boxP1.getChildren().addAll(procedure1, ProcPane1, savePr1 );
	ProcPane.add(boxP1, 0, 0);
	
	boxP2 = new VBox(10);
	boxP2.setPadding(new Insets(10));
	GridPane ProcPane2 = new GridPane();
	ProcPane2.setHgap(10);
	ProcPane2.setVgap(10);
	ProcPane2.add(pname2, 0, 0);
	ProcPane2.add(pdate2, 0, 1);
	ProcPane2.add(practitioner2, 0, 2);
	ProcPane2.add(charge2, 0, 3);
	ProcPane2.add(pr2, 1,0 );
	ProcPane2.add(date2, 1, 1);
	ProcPane2.add(pract2, 1, 2);
	ProcPane2.add(char2, 1, 3);
	boxP2.getChildren().addAll(procedure2, ProcPane2, savePr2 );
	ProcPane.add(boxP2, 1, 0);
	
	boxP3 = new VBox(10);
	boxP3.setPadding(new Insets(10));
	GridPane ProcPane3 = new GridPane();
	ProcPane3.setHgap(10);
	ProcPane3.setVgap(10);
	ProcPane3.add(pname3, 0, 0);
	ProcPane3.add(pdate3, 0, 1);
	ProcPane3.add(practitioner3, 0, 2);
	ProcPane3.add(charge3, 0, 3);
	ProcPane3.add(pr3, 1,0 );
	ProcPane3.add(date3, 1, 1);
	ProcPane3.add(pract3, 1, 2);
	ProcPane3.add(char3, 1, 3);
	boxP3.getChildren().addAll(procedure3, ProcPane3, savePr3 );
	ProcPane.add(boxP3, 2, 0);	
	vbox2.getChildren().addAll(procedures, ProcPane);
	
	hbox1 = new HBox(10);
	hbox1.setPadding(new Insets(10));
	hbox1.getChildren().addAll(showOutput, exit);
	vbox3= new VBox(textArea);
	
	vboxMain = new VBox();
	vboxMain.setPadding(new Insets(10));
	vboxMain.getChildren().addAll(gridPane1, hbox1, vbox3);
	vboxMain.setAlignment(Pos.CENTER);
	Scene scene = new Scene(vboxMain, 1200, 900);
	newStage.setScene(scene);
	newStage.setTitle("Patient & Procedure Info");
	newStage.show();
	
	}
	public class ButtonHandler implements EventHandler<ActionEvent>{
		public void handle(ActionEvent event) {
			Object source =  event.getTarget();
			if (source==savePt) {
				patient.setFName(iFname.getText());
				patient.setMName(iMname.getText());
				patient.setLName(iLname.getText());
				patient.setAddress(iAdress.getText());
				patient.setCity(iCity.getText());
				patient.setState(iState.getText());
				patient.setPhone(iPhone.getText());
				patient.setEName(iEname.getText());
				patient.setEphone(IEphone.getText());
				patient.setZip(Integer.parseInt(iZip.getText()));
				Alert alert = new Alert(AlertType.INFORMATION); // creating Alert button 
				alert.setContentText("Patient Information Saved");
				alert.showAndWait();
			}
			else if (source ==savePr1) {
				newProcedure1.setProcedureName(pr1.getText());
				newProcedure1.setDateOfProcedure(date1.getText());
				newProcedure1.setPractitioner(pract1.getText());
				newProcedure1.setCharges((double) Double.parseDouble(char1.getText()));
				Alert alert = new Alert(AlertType.INFORMATION); // creating Alert button 
				alert.setContentText("Procedure 1 Saved");
				alert.showAndWait();
				
			}
			else if (source ==savePr2) {
				newProcedure2.setProcedureName(pr2.getText());
				newProcedure2.setDateOfProcedure(date2.getText());
				newProcedure2.setPractitioner(pract2.getText());
				newProcedure2.setCharges((double) Double.parseDouble(char2.getText()));
				Alert alert = new Alert(AlertType.INFORMATION); // creating Alert button 
				alert.setContentText("Procedure 2 Saved");
				alert.showAndWait();
				
			}
			else if (source ==savePr3) {
				
				newProcedure3.setProcedureName(pr3.getText());
				newProcedure3.setDateOfProcedure(date3.getText());
				newProcedure3.setPractitioner(pract3.getText());
				newProcedure3.setCharges((double) Double.parseDouble(char3.getText())); 
				{ System.out.println("Invalid Amount"); } 
				Alert alert = new Alert(AlertType.INFORMATION); // creating Alert button  
				alert.setContentText("Procedure 3 Saved");
				alert.showAndWait();
				
			}
	
			else if (source == showOutput) { 
				double totalCharge = newProcedure1.getCharges()+newProcedure2.getCharges()+newProcedure3.getCharges();
				String formattedTotal = String.format("%.2f", totalCharge); //formating the total charge output
				textArea.setText( "PATIENT INFORMATION:\n" + patient.toString() + "\n\n" + "PROCEDURE 1:\n" + newProcedure1.toString() + "\n\n" + "PROCEDURE 2:\n" + newProcedure2.toString() + "\n\n" + "PROCEDURE 3:\n" + newProcedure3.toString()+
						"\n\nTotal Charges: $"+totalCharge+"\n\nProgrammer: Khachatur Kayayan"); }
				
			else if(source==exit) {
				Platform.exit();
				System.exit(0);
			}
			
		}
	}
	
}
