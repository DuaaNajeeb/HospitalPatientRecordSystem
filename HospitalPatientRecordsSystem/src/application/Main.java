package application;
	
import java.util.ArrayList;
import java.util.Observable;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;


public class Main extends Application {
	static ArrayList<Patient>patientList=new ArrayList<Patient>();
	ObservableList<Patient> patients = FXCollections.observableArrayList(patientList);
	static int patientNo=0;
	@Override
	
	
	public void start(Stage primaryStage) {
	
		MainDashboard main=new MainDashboard(primaryStage);
		Scene scene=new Scene(main , 600 , 600);
		main.putbackGroundToScene(scene);
		
		primaryStage.setTitle("Main Dashboard ");
		primaryStage.setScene(scene);
		primaryStage.show();
		
		
		
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
     


//patientID,name,dateOfBirth,admissionDate,diagnosis
//1,JohnSmith,3/12/1985,6/1/2025,Flu
//2,EmilyDavis,7/22/1990,6/3/2025,Bronchitis
//3,MichaelJohnson,11/8/1975,6/5/2025,Pneumonia
//4,SarahLee,1/15/2002,6/6/2025,Asthma
//5,DavidKim,9/23/1968,6/7/2025,Fracture
//6,LindaGarcia,4/18/1988,6/8/2025,COVID-19
//7,RobertBrown,2/9/1995,6/9/2025,Appendicitis
//8,JessicaWilson,6/29/2000,6/10/2025,Migraine
//9,JamesTaylor,12/30/1983,6/11/2025,Diabetes
//10,LauraMartinez,8/17/1979,6/12/2025,High Blood Pressure
//11,DanielAnderson,5/3/1998,6/13/2025,Fracture
//12,NancyThomas,10/14/1992,6/14/2025,Pneumonia
//13,ChrisMoore,7/19/1986,6/15/2025,Heart Disease
//14,BettyMartin,3/26/1993,6/16/2025,Allergy
//15,StevenJackson,4/1/1971,6/17/2025,Back Pain
//16,AmyWhite,1/21/1989,6/18/2025,COVID-19
//17,JoshuaHarris,11/25/1997,6/19/2025,Flu
//18,KarenClark,9/5/1965,6/20/2025,High Cholesterol
//19,BrianLewis,12/11/1981,6/21/2025,Asthma
//20,DonnaRobinson,2/6/1994,6/22/2025,Anxiety
//21,KevinWalker,6/2/1976,6/23/2025,Depression
//22,SandraYoung,3/17/2001,6/24/2025,Ulcer
//23,MarkHall,10/9/1987,6/25/2025,Fracture
//24,AshleyAllen,7/27/1991,6/26/2025,Sinus Infection
//25,PaulWright,11/3/1980,6/27/2025,Diabetes
//26,MaryScott,12/29/1969,6/28/2025,Hypertension
//27,AndrewGreen,8/12/2003,6/29/2025,Infection
//28,RebeccaAdams,4/30/1996,6/30/2025,Asthma
//29,EdwardBaker,5/25/1982,7/1/2025,Heart Disease
//30,OliviaNelson,9/13/1999,7/2/2025,Migraine
