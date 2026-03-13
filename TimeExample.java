package module2programs;

import java.util.Date;

public class TimeExample {

	public static void main(String[] args) {
		Date d1=new Date();
		System.out.println("Current time is:" +d1);
		
		Date d2=new Date(d1.getTime()+(1000*60*60*24*301));
		System.out.println("future time is " +d2);

		Date d3=new Date(d1.getTime()-(1000*60*60*24*301));
		System.out.println("past time is " +d3);
	
	}

}
