package application;

import javafx.scene.Group;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class LineChartPart extends StackPane{
	
	
	public LineChartPart(Stage stage) {
		 NumberAxis xAxis=new NumberAxis(1948 ,2025 ,10  );
		 xAxis.setLabel("YEAR");
		
		 NumberAxis YAxis=new NumberAxis(0 ,350 ,50  );
		 YAxis.setLabel("Number Of Patient :)");
		 
		 LineChart lineChart=new LineChart( xAxis , YAxis);
		 
		 XYChart.Series series=new  XYChart.Series();
		 series.setName(" number Of Patient ");
		 
		 for(int i=0;i<Main.patientList.size();i++) {
			String[] year=Main.patientList.get(i).getAddmissionDate().trim().split("/");
			 int years=Integer.parseInt(year[2]);
			 int month=Integer.parseInt(year[1]);
			 series.getData().add( new XYChart.Data(years ,month ));
		 }
		 
		 
		 lineChart.getData().add(series);
		 Group root=new Group(lineChart);
		 this.getChildren().add(root);
	}

}
