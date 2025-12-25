package application;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.stage.Stage;
//patientID	name	dateOfBirth	admissionDate	diagnosis

public class AddPatient extends StackPane {
	// private Stage stage;
	Pane pane = new Pane();
	Label labPatientID = new Label(" Patient ID : ");
	Label labPatientName = new Label(" Patient Name :");
	Label labDateOfBirth = new Label(" Date Of Birth : ");
	Label labAdmissionDate = new Label(" Admission Date : ");
	Label labDiagnosis = new Label(" Diagnosis : ");
	Label PatientInfo = new Label(" 💞 Here is Patient Infonrmation 💞 ");

	TextField txPatienId = new TextField();
	TextField txPtientName = new TextField();
	TextField txDateOfBirth = new TextField();
	TextField txAdimissionDate = new TextField();
	TextField txDiagnosis = new TextField();

	Button btBack = new Button();
	Button btAdd = new Button();
	Button btClear = new Button();

	Image imAddPatient = new Image(
			"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-07%20232008.png");
	ImageView ivAddPatient = new ImageView(imAddPatient);

	public AddPatient(Stage stage) {
		// super(stage);
		// this.stage=stage;
		stage.setMaximized(true);

		labPatientID.setStyle("-fx-font-weight: bold; -fx-font-size: 24px;");
		labPatientName.setStyle("-fx-font-weight: bold; -fx-font-size: 24px;");
		labDateOfBirth.setStyle("-fx-font-weight: bold; -fx-font-size: 24px;");
		labAdmissionDate.setStyle("-fx-font-weight: bold; -fx-font-size: 24px;");
		labDiagnosis.setStyle("-fx-font-weight: bold; -fx-font-size: 24px;");

		PatientInfo.setStyle("-fx-text-fill: hotpink;");
		PatientInfo.setFont(Font.font(" Time New Roman", FontPosture.ITALIC, 50));
		PatientInfo.setLayoutX(100);

		VBox vblabelInfo = new VBox(60);
		vblabelInfo.getChildren().addAll(labPatientID, labPatientName, labDateOfBirth, labAdmissionDate, labDiagnosis);

		VBox vbTextField = new VBox(55);
		vbTextField.getChildren().addAll(txPatienId, txPtientName, txDateOfBirth, txAdimissionDate, txDiagnosis);

		vbTextField.setStyle("-fx-font-size: 16px;");

		HBox hbatextLabel = new HBox(10);
		hbatextLabel.getChildren().addAll(vblabelInfo, vbTextField);
		hbatextLabel.setAlignment(Pos.CENTER_LEFT);
		hbatextLabel.setLayoutY(100);

		Image imBack = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot_2025-08-07_043707-removebg-preview.png");
		ImageView ivBack = new ImageView(imBack);
		ivBack.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");
		ivBack.setFitWidth(100.0);
		ivBack.setFitHeight(100.0);
		btBack.setGraphic(ivBack);
		btBack.setId("back");

		Image imClear = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot_2025-08-07_044339-removebg-preview.png");
		ImageView ivClear = new ImageView(imClear);
		ivClear.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");
		ivClear.setFitHeight(100.0);
		ivClear.setFitWidth(100.0);
		btClear.setGraphic(ivClear);
		btAdd.setId("add");

		Image imAdd = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot_2025-08-07_045201-removebg-preview.png");
		ImageView ivAdd = new ImageView(imAdd);
		ivAdd.setStyle("-fx-background-color: transparent;" + "-fx-padding: 0;" + "-fx-border-width: 0;");
		ivAdd.setFitHeight(100.0);
		ivAdd.setFitWidth(100.0);
		btAdd.setGraphic(ivAdd);
		btClear.setId("clear");

//		TextField txPatienId=new TextField();
//		TextField txPtientName=new TextField();
//		TextField txDateOfBirth=new TextField();
//		TextField txAdimissionDate=new TextField();
//		TextField txDiagnosis=new TextField();

		btAdd.setOnAction(a -> {
			int valid = 0;

			txPatienId.setText(Integer.valueOf(Main.patientNo).toString());
			if (txPatienId != null && !txPatienId.getText().trim().isEmpty()) {
				if (Patient.isValidPatientId(txPatienId.getText())) {
					Main.patientNo++;
					valid++;

				} else {
					alertType(" this ID NOT vALID !", " LOOK !!");
				}

			} else {
				alertType(" this cell is Empty or null", " look !! ");
			}

			if (txPtientName.getText() != null && !txPtientName.getText().trim().isEmpty()) {
				if (Patient.isValidPatientName(txPtientName.getText())) {
					valid++;
				} else {
					alertType(" In valid Name", "LOOK !");

				}

			} else {
				alertType(" Opps  :( it is empty or null  :(", "LOOK !");
			}

			if (txDateOfBirth.getText() != null && !txDateOfBirth.getText().trim().isEmpty()) {
				if (Patient.isValidDateOfBirth(txDateOfBirth.getText())) {
					valid++;

				} else {
					alertType(" Iv valid date of birth ", " Look ! ");
				}

			} else {
				alertType(" Opps  :( it is empty or null  :(", "LOOK !");
			}

			if (txAdimissionDate.getText() != null && !txAdimissionDate.getText().trim().isEmpty()) {
				if (Patient.isValidDateOfBirth(txAdimissionDate.getText())) {
					valid++;
				} else {
					alertType(" in valid admission date :(", " LOOK !");
				}

			} else {
				alertType(" Opps  :( it is empty or null  :(", "LOOK !");
			}

			if (txDiagnosis.getText() != null && !txDiagnosis.getText().trim().isEmpty()) {
				if (!Patient.isDianosis(txDiagnosis.getText())) {
					valid++;

				} else {
					alertType(" IN valid diagnosis Name :(", "Look !!");
				}
			} else {
				alertType(" Opps  :( it is empty or null  :(", "LOOK !");

			}

			if (valid == 5) {
				// String patientId, String patientName, String dateOfBirth, String
				// addmissionDate, String dianosis
				Main.patientList.add(new Patient(txPatienId.getText(), txPtientName.getText(), txDateOfBirth.getText(),
						txAdimissionDate.getText(), txDiagnosis.getText()));
				alertType(" the patient was added ", "woooooooow :)");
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
			}

			else {
				alertType(" one of this attrubutes is wrong :(", " look !");
			}
			txPatienId.clear();
			txPtientName.clear();
			txDateOfBirth.clear();
			txAdimissionDate.clear();
			txDiagnosis.clear();

		});

//		TextField txPatienId=new TextField();
//		TextField txPtientName=new TextField();
//		TextField txDateOfBirth=new TextField();
//		TextField txAdimissionDate=new TextField();
//		TextField txDiagnosis=new TextField();

		btClear.setOnAction(d -> {
			txPatienId.clear();
			txPtientName.clear();
			txDateOfBirth.clear();
			txAdimissionDate.clear();
			txDiagnosis.clear();

		});

		btBack.setOnAction(b -> {

			MainDashboard m = new MainDashboard(stage);
			Scene s = new Scene(m, 600, 600);
			m.putbackGroundToScene(s);
			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();

		});

		txPatienId.setEditable(false);

		txPatienId.setStyle("-fx-background-color: pink; -fx-border-color: pink; -fx-border-width: 2px;");
		txPtientName.setStyle("-fx-background-color: pink; -fx-border-color: pink; -fx-border-width: 2px;");
		txDateOfBirth.setStyle("-fx-background-color: pink; -fx-border-color: pink; -fx-border-width: 2px;");
		txAdimissionDate.setStyle("-fx-background-color: pink; -fx-border-color: pink; -fx-border-width: 2px;");
		txDiagnosis.setStyle("-fx-background-color: pink; -fx-border-color: pink; -fx-border-width: 2px;");

		HBox hbButton = new HBox(20);
		hbButton.getChildren().addAll(btBack, btAdd, btClear);
		hbButton.setAlignment(Pos.CENTER_RIGHT);
		hbButton.setLayoutY(600);

		pane.getChildren().addAll(ivAddPatient, PatientInfo, hbatextLabel, hbButton);

		this.getChildren().add(pane);

	}

	public static void alertType(String massege, String header) {

		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle(" LOOK !!! ");
		alert.setHeaderText(header);
		alert.setContentText(massege);
		alert.showAndWait();

	}

	public static void frontend(Node s) {
		s.toFront();
	}

	public void putAddPatientBackGrounf(Scene scene) {
		ivAddPatient.fitHeightProperty().bind(scene.widthProperty());
		ivAddPatient.fitWidthProperty().bind(scene.widthProperty());

	}

}
