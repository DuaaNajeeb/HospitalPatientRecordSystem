package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class MainDashboard extends StackPane {
	private ImageView IVBG;
	private Main m = new Main();

	public MainDashboard(Stage stage) {
		Label labStudentName = new Label(" student Name : Doaa Badwan ");
		Label labStudentId = new Label(" student ID :1230915 ");
		Label ladreadFile = new Label("Read File");
		Label labInsertPatient = new Label(" Insert Patient ");
		labInsertPatient.setFont(Font.font(" Time New Roman", FontPosture.ITALIC, 30));

		Image imInsertPatient = new Image(
				"file:/C:/Users/HP/Pictures/Screenshots/Screenshot_2025-08-05_125148-removebg-preview.png");
		ImageView ivIntsertPatient = new ImageView(imInsertPatient);
		ivIntsertPatient.setFitHeight(200);
		ivIntsertPatient.setFitWidth(200);
		Button btInsertPatient = new Button("", ivIntsertPatient);
		btInsertPatient.setId("Insert Patient");
		/////////////////////////////////////////

		btInsertPatient.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");

		VBox vbInsertPatient = new VBox(5);
		vbInsertPatient.getChildren().addAll(btInsertPatient, labInsertPatient);

		Label lbViewPatient = new Label(" View Patient ");
		lbViewPatient.setFont(Font.font(" Time New Roman", FontPosture.ITALIC, 30));
		Image imViewPatient = new Image(
				"file:/C:/Users/HP/Pictures/Screenshots/Screenshot_2025-08-05_131926-removebg-preview.png");
		ImageView ivViewPaitent = new ImageView(imViewPatient);
		ivViewPaitent.setFitHeight(200);
		ivViewPaitent.setFitWidth(200);
		Button btViewPatient = new Button("", ivViewPaitent);
		btViewPatient.setId(" View Patient");
		///////////////////////////

		btViewPatient.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");
		VBox vbViewPatient = new VBox(5);
		vbViewPatient.getChildren().addAll(btViewPatient, lbViewPatient);

		Label labSaveFile = new Label(" Save File ");
		labSaveFile.setFont(Font.font(" Time New Roman", FontPosture.ITALIC, 30));
		Image imSaveFile = new Image(
				"file:/C:/Users/HP/Pictures/Screenshots/Screenshot_2025-08-05_065826-removebg-preview.png");
		ImageView ivSaveFile = new ImageView(imSaveFile);
		ivSaveFile.setFitHeight(200);
		ivSaveFile.setFitWidth(200);
		Button btSaveFile = new Button("", ivSaveFile);
		btSaveFile.setId(" save File");

		btSaveFile.setOnAction(c -> {
			if (Main.patientList.size() != 0) {
				try (PrintWriter write = new PrintWriter(new File("patient.txt"))) {
					for (int i = 0; i < Main.patientList.size(); i++) {
						write.println(Main.patientList.get(i));

					}
					AddPatient.alertType(" The storage process was successful :) ", " Sve File");
				} catch (IOException e) {
					e.printStackTrace();
				}

			} else {
				AddPatient.alertType(
						" there is no Patient to svae them in the file :( \n  use the button read from the file ",
						" NO PATIEN !!");

			}

		});

		///////////////////////////////
		///
		///
		btSaveFile.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");
		VBox vbSaveFile = new VBox(5);
		vbSaveFile.getChildren().addAll(btSaveFile, labSaveFile);

		Image drImage = new Image(
				"file:/C:/Users/HP/Pictures/Screenshots/Screenshot_2025-08-05_090016-removebg-preview.png");
		ImageView ivDr = new ImageView(drImage);
		ivDr.setFitWidth(500);
		ivDr.setFitHeight(500);
		HBox drHB = new HBox(5);
		drHB.getChildren().addAll(ivDr);

		ladreadFile.setStyle("-fx-text-fill: darkblue;");
		ladreadFile.setFont(Font.font(" Time New Roman", FontPosture.REGULAR, 30));

		Label ladHospital = new Label(" 💞 Healing begins with a touch of kindness 💞");
		ladHospital.setFont(Font.font(" Time New Roman", FontPosture.ITALIC, 50));
		// ladHospital.setFont(Font.font(FontPosture.ITALIC));
		ladHospital.setStyle("-fx-text-fill: darkblue;");

		Image readFileImage = new Image(
				"file:/C:/Users/HP/Pictures/Screenshots/Screenshot_2025-08-05_052051-removebg-preview.png");
		ImageView IVreadFileImage = new ImageView(readFileImage);
		IVreadFileImage.setFitWidth(200);
		IVreadFileImage.setFitHeight(200);
		Button btReadFile = new Button("", IVreadFileImage);
		btReadFile.setId("Read File");

		btReadFile.setOnAction(r -> {
			int lineCounter = 1;

			int countPatient = 0;
			File file = new File("patient.txt");
			try (Scanner scan = new Scanner(file);) {
				while (scan.hasNextLine()) {
					int errorCounter = 0;
					String line = scan.nextLine();
					String[] input = line.split(",");
					if (input[0].equalsIgnoreCase("patientID")) {
						lineCounter++;
						continue;

					}

					if (!Patient.isValidPatientId(input[0])) {
						errorCounter++;
						System.out.println(input[0]);
						AddPatient.alertType("ID should just contain number ! \n at line :" + lineCounter,
								" InValid Patient ID !");

					}
					if (!Patient.isValidPatientName(input[1])) {
						errorCounter++;
						AddPatient.alertType(" patient Name should contain only charactre ! \n at line :" + lineCounter,
								" InValid Patient Name !");

					}

					if (!Patient.isValidDateOfBirth(input[2])) {
						errorCounter++;
						AddPatient.alertType(
								" the date Of birth should contain Only number : \n at line :" + lineCounter,
								"InValid Date Of Birth");

					}

					if (!Patient.isValidDateOfBirth(input[3])) {
						errorCounter++;
						AddPatient.alertType(
								" the date Of admission should contain Only number : \n at line :" + lineCounter,
								"InValid Date Of admission ");

					}
					if (!Patient.isDianosis(input[4])) {
						errorCounter++;
						AddPatient.alertType(
								" the Diagnosis name should only contain a CHARACTRE \n at line :" + lineCounter,
								" The Name if Diagnosis is InValid ");
					}

					lineCounter++;

					// patientID,name,dateOfBirth,admissionDate,diagnosis
					if (errorCounter == 0) {
						Patient pat = new Patient(input[0], input[1], input[2], input[3], input[4]);
						boolean cheack = false;

						for (int i = 0; i < Main.patientList.size(); i++) {
							Patient patient = Main.patientList.get(i);
							if (patient.equals(pat)) {
								cheack = true;
								break;
							}
						}
						if (!cheack) {
							Main.patientList.add(pat);
							Main.patientNo++;
							countPatient++;

						}
						
							

					}

				}

			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			//////////////////////////
			///
			AddPatient.alertType(
					" the number of Patient that stores is :" + countPatient + "\n         GOOD JOD :)    /n  ",
					" DONE ");
			for (int i = 0; i < Main.patientList.size(); i++) {
				System.out.println(Main.patientList.get(i));

			}

		});

		///////////////////////////////////
		///
		///
		btReadFile.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");

		HBox hb = new HBox(20);
		hb.getChildren().add(ladHospital);
		hb.setAlignment(Pos.CENTER_LEFT);

		labStudentName.setFont(Font.font("Time New Roman", FontPosture.ITALIC, 20));
		labStudentName.setStyle("-fx-text-fill: darkblue;");

		labStudentId.setFont(Font.font("Times New Roman", FontPosture.ITALIC, 20));
		labStudentId.setStyle("-fx-text-fill: darkblue;");

		Image backGround = new Image("file:/C:/Users/HP/Pictures/Screenshots/Screenshot 2025-08-04 131257.png");
		IVBG = new ImageView(backGround);

		Image defImage = new Image("file:/C:/Users/HP/Pictures/Screenshots/Screenshot 2025-08-04 131444.png");
		ImageView img = new ImageView(defImage);
		img.setFitWidth(500);
		img.setFitHeight(200);
		VBox vbreadImageAndButton = new VBox(5);
		vbreadImageAndButton.getChildren().addAll(btReadFile, ladreadFile);

		VBox vb = new VBox(20);
		
		vb.getChildren().addAll(labStudentName, labStudentId);
		
		Image imImage=new Image("file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-08%20104437.png");
		ImageView ivClose=new ImageView(imImage );
		ivClose.setFitHeight(100);
		ivClose.setFitWidth(200);
		
		
		Button close=new Button("",ivClose);
		
		HBox hbox = new HBox(close);
       // hbox.setAlignment(Pos.BOTTOM_RIGHT); 
     
		close.setOnAction(d->{
			System.exit(0);
		});
		
		Image inLine=new Image("file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-08%20114645.png");
		ImageView ivLine=new ImageView(inLine);
		ivLine.setFitHeight(30);
		ivLine.setFitWidth(30);
		Button line=new Button("",ivLine );
		
		line.setOnAction(i->{
			LineChartPart l =new LineChartPart(stage);
			Scene s=new Scene(l, 600 , 600);
			stage.setScene(s);
			
			
		});
		AnchorPane pane = new AnchorPane(img, vb, hb, vbreadImageAndButton, vbSaveFile, drHB, vbInsertPatient,

				vbViewPatient , hbox  , line);
		
		
//		Image imLineChart=new Image();
//		ImageView ivLinechart=new ImageView(imLineChart);
	
		
		
		
		pane.setTopAnchor(img, 0.70);
		pane.setRightAnchor(img, 0.20);

		pane.setTopAnchor(vb, 20.0);
		pane.setRightAnchor(vb, 200.0);

		pane.setLeftAnchor(hb, 30.0);
		pane.setTopAnchor(hb, 20.0);

		pane.setLeftAnchor(vbreadImageAndButton, 200.0);
		pane.setTopAnchor(vbreadImageAndButton, 200.0);

		pane.setLeftAnchor(vbSaveFile, 200.0);
		pane.setTopAnchor(vbSaveFile, 500.0);

		pane.setRightAnchor(drHB, 100.0);
		pane.setTopAnchor(drHB, 300.0);

		pane.setRightAnchor(vbInsertPatient, 600.0);
		pane.setTopAnchor(vbInsertPatient, 200.0);

		pane.setRightAnchor(vbViewPatient, 600.0);
		pane.setTopAnchor(vbViewPatient, 500.0);
         
		pane.setRightAnchor(hbox, 10.0);
		pane.setTopAnchor(hbox, 700.0);
		
		pane.setTopAnchor(line, 400.0);
		pane.setRightAnchor(line, 400.0);
		
		
		this.getChildren().addAll(IVBG, pane  );

		btInsertPatient.setOnAction(c -> {
			try {
				AddPatient addPatient = new AddPatient(stage);
				Scene newScene = new Scene(addPatient, 600, 600);
				addPatient.putAddPatientBackGrounf(newScene);
				stage.setScene(newScene);
				stage.setFullScreen(true);
			} catch (Exception e) {
				e.printStackTrace();
			}

		});

		btViewPatient.setOnAction(o -> {
			try {
				ViewPatient v = new ViewPatient(stage);
				Scene s = new Scene(v, 600, 600);
				v.putbachGroundViewPatient(s);
				stage.setScene(s);
				stage.setFullScreen(true);
			}

			catch (Exception e) {
				e.printStackTrace();
			}

		});
		
		

	}

	public void putbackGroundToScene(Scene scene) {
		IVBG.fitHeightProperty().bind(scene.widthProperty());
		IVBG.fitWidthProperty().bind(scene.widthProperty());

	}

}
