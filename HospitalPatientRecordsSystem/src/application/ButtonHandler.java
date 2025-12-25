package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class ButtonHandler implements EventHandler<ActionEvent> {
	private Stage stage;

	public ButtonHandler(Stage stage) {
		stage = stage;

	}

	@Override
	public void handle(ActionEvent action) {
		Button setAct = (Button) action.getSource();
		int lineCounter = 1;
		if (setAct.getId().equalsIgnoreCase("Read File")) {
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
		}

		
		
		
		
		
		
		
		
		
		
		
		
	}

}
