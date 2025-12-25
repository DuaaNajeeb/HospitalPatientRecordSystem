package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ViewPatient extends StackPane {
	Pane p = new Pane();

	Image imbackGround = new Image(
			"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-08%20043000.png");
	ImageView ivBackGround = new ImageView(imbackGround);

	Label labPatientNumber = new Label(" Patient id : ");
	TextField txPatientNumber = new TextField();

	Main m = new Main();

	public ViewPatient(Stage stage) {
		// super(stage);
		stage.setMaximized(true);
		Button btReset = new Button(" reset");

				TableView<Patient> tableView = new TableView<Patient>();
		
		TableColumn<Patient, String> patientId = new TableColumn<>("patientId");
		
		TableColumn<Patient, String> patientName = new TableColumn<>("patientName");
		TableColumn<Patient, String> dateOfBirth = new TableColumn<>("dateOfBirth");
		TableColumn<Patient, String> addmissionDate = new TableColumn<>("addmissionDate");
		TableColumn<Patient, String> dianosis = new TableColumn<>("dianosis");

		patientId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
		
		patientName.setCellValueFactory(new PropertyValueFactory<>("patientName"));
		dateOfBirth.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
		addmissionDate.setCellValueFactory(new PropertyValueFactory<>("addmissionDate"));
		dianosis.setCellValueFactory(new PropertyValueFactory<>("dianosis"));
		tableView.getColumns().addAll(patientId, patientName, dateOfBirth, addmissionDate, dianosis);

		for (int i = 0; i < m.patients.size(); i++) {
			System.out.println("==========" + m.patients.get(i));

		}

		tableView.setItems(m.patients);
		
//		for() {
//			
//		}

		Image imback = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot_2025-08-07_043707-removebg-preview.png");
		ImageView ivback = new ImageView(imback);
		ivback.setFitWidth(100);
		ivback.setFitHeight(100);
		Button btback = new Button("", ivback);

		btback.setOnAction(q -> {

			MainDashboard m = new MainDashboard(stage);
			Scene s = new Scene(m, 600, 600);
			m.putbackGroundToScene(s);
			stage.setScene(s);

			stage.setMaximized(true);
			stage.setFullScreen(true);
			stage.show();

		});

		Image imUpdate = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-08%20044003.png");
		ImageView ivUpdate = new ImageView(imUpdate);
		ivUpdate.setFitHeight(100);
		ivUpdate.setFitWidth(100);
		Button btupdate = new Button("", ivUpdate);

		Image imDelete = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-08%20044213.png");
		ImageView ivDelete = new ImageView(imDelete);
		ivDelete.setFitHeight(100);
		ivDelete.setFitWidth(100);
		Button btdelete = new Button("", ivDelete);

		btdelete.setOnAction(s -> {
			boolean valid = false;
			if (!txPatientNumber.getText().isEmpty()) {
				for (int i = 0; i < Main.patientList.size(); i++) {
					if (Main.patientList.get(i).getPatientId().equals(txPatientNumber.getText().trim())) {
						AddPatient.alertType(" are sure od delete this patient ", " delet");
						Main.patientList.remove(i);
						i--;
						valid = true;
						break;

					}

				}
				if (!valid) {
					AddPatient.alertType(" theis id patient not valid ", " sooory :(");

				}

			} else {
				AddPatient.alertType(" this cell is empty cell", "Look !");
			}
		});

		Image imSearch = new Image(
				"file:///C:/Users/HP/eclipse-workspace/HospitalPatientRecordsSystem/src/Screenshot%202025-08-08%20052209.png");
		ImageView ivSearch = new ImageView(imSearch);
		ivSearch.setFitHeight(100);
		ivSearch.setFitWidth(100);
		Button btsearch = new Button("", ivSearch);

		btsearch.setOnAction(t -> {
			String patientIdNumber = txPatientNumber.getText().trim();
			if (!patientIdNumber.isEmpty()) {
				ObservableList<Patient> searchResult = FXCollections.observableArrayList();

				for (Patient p : Main.patientList) {
					if (p.getPatientId().equals(patientIdNumber)) {
						searchResult.add(p);
						break;
					}
				}

				if (searchResult.isEmpty()) {
					AddPatient.alertType("There is no patient with this ID", "Look!");
				} else {
					tableView.setItems(searchResult);
					btupdate.setDisable(false);
					btdelete.setDisable(false);
				}
			} else {
				AddPatient.alertType("This field is empty :(", "LOOK!");
			}
		});

		btReset.setOnAction(i -> {

			tableView.setItems(FXCollections.observableArrayList(Main.patientList));

		});

		HBox vbCotrol = new HBox(10);
		vbCotrol.setAlignment(Pos.CENTER_LEFT);
		vbCotrol.setLayoutX(50);
		vbCotrol.setLayoutY(700);
		vbCotrol.getChildren().addAll(btback, btupdate, btdelete, btsearch, btReset);

		txPatientNumber.setLayoutX(300);
		txPatientNumber.setLayoutY(620);

		labPatientNumber.setLayoutX(200);
		labPatientNumber.setLayoutY(620);

		tableView.setLayoutX(100);
		tableView.setLayoutY(100);
		tableView.setPrefWidth(1200);
		tableView.setPrefHeight(500);

		p.getChildren().addAll(ivBackGround, vbCotrol, txPatientNumber, labPatientNumber, tableView);
		this.getChildren().add(p);

	}

	public void putbachGroundViewPatient(Scene scene) {
		ivBackGround.fitHeightProperty().bind(scene.widthProperty());
		ivBackGround.fitWidthProperty().bind(scene.widthProperty());

	}

}
