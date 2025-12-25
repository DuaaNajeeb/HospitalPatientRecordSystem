package application;

import java.util.Objects;

public class Patient {
	private String patientId;
	private String patientName;
	private String dateOfBirth;
	private String addmissionDate;
	private String dianosis;

	public Patient(String patientId, String patientName, String dateOfBirth, String addmissionDate, String dianosis) {
		setPatientId(patientId);
		setPatientName(patientName);
		setDateOfBirth(dateOfBirth);
		setAddmissionDate(addmissionDate);
		setDianosis(dianosis);

	}

	public Patient() {

	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		if (isValidPatientId(patientId.trim())) {
			this.patientId = patientId;
		}

	}

	public static boolean isValidPatientId(String patientId) {
		for (int i = 0; i < patientId.length(); i++) {
			if (!Character.isDigit(patientId.charAt(i))) {
				return false;
			}

		}
		return true;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		if (isValidPatientName(patientName.trim())) {
			this.patientName = patientName;

		}

	}

	public static boolean isValidPatientName(String patientName) {
		for (int i = 0; i < patientName.length(); i++) {
			if (!Character.isLetter(patientName.charAt(i)) ) {
				return false;
			}

		}
		return true;

	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) { /////// check in the file that the dr send
		if (isValidDateOfBirth(dateOfBirth.trim())) {
			String[] date = dateOfBirth.split("/");
			String day = String.format("%02d", Integer.parseInt(date[0]));
			;
			String month = String.format("%02d", Integer.parseInt(date[1]));
			String year = String.format("%02d", Integer.parseInt(date[2]));
			this.dateOfBirth = day + "/" + month + "/" + year;
		}

	}

	public static boolean isValidDateOfBirth(String dateOfBirth) {
		String[] date = dateOfBirth.split("/");
		for (int i = 0; i < date.length; i++) {
			for (int j = 0; j < date[i].length(); j++) {
				if (!Character.isDigit(date[i].charAt(j))) {
					return false;
				}
			}
		}

		return true;

	}

	public String getAddmissionDate() {
		return addmissionDate;
	}

	public void setAddmissionDate(String addmissionDate) {
		if (isValidDateOfBirth(addmissionDate.trim())) {

			String[] date = dateOfBirth.split("/");
			String day = String.format("%02d", Integer.parseInt(date[0]));

			String month = String.format("%02d", Integer.parseInt(date[1]));
			String year = String.format("%02d", Integer.parseInt(date[2]));

			this.addmissionDate = day + "/" + month + "/" + year;

		}

	}

	public String getDianosis() {
		return dianosis;
	}

	public void setDianosis(String dianosis) {
        if(isDianosis( dianosis)) {
        	this.dianosis = dianosis;
        }
		

	}

	public static boolean isDianosis(String dianosis) {
		boolean upperCase = false;
		boolean lawerCase = false;
		boolean isDigits = false;
		boolean isSymble = false;
		for (int i = 0; i < dianosis.length(); i++) {

			if (Character.isLowerCase(dianosis.charAt(i))) {
				lawerCase = true;

			} else if (Character.isUpperCase(dianosis.charAt(i))) {
				upperCase = true;
			} else if (Character.isDigit(dianosis.charAt(i))) {
				isDigits = true;
			} else {
				isSymble = false;
			}

		}
		return isSymble || upperCase || isDigits || isSymble;

	}
	//1,JohnSmith,3/12/1985,6/1/2025,Flu

	@Override
	public String toString() {
		return patientId+","+patientName+","+dateOfBirth+","+addmissionDate+","+dianosis;
	}

	@Override
	// String patientId, String patientName, String dateOfBirth, String
	// addmissionDate, String dianosis
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;

		Patient p = (Patient) obj;
		return patientId != null && p.getPatientName().equalsIgnoreCase(patientName)
				&& p.getPatientId().equalsIgnoreCase(patientId) && patientId != null
				&& p.getDateOfBirth().equalsIgnoreCase(dateOfBirth) && dateOfBirth != null
				&& p.getAddmissionDate().equalsIgnoreCase(addmissionDate) && addmissionDate != null
				&& p.getDianosis().equalsIgnoreCase(dianosis) && dianosis != null;

	}
}
