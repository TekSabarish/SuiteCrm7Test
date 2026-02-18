package WebDriverUtility;

//import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class javaUtility {
	
	public int getRandomNumber() {
		
		
		Random r=new Random();
		int randomnumber=r.nextInt(18900);
		return randomnumber;
		
	}
	
	public String getSystemDateYYYYDDMM() {
		
		
	Date dateobj=new Date();
	
	SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	
	String date=sdf.format(dateobj);
	return date;
	}
	
	public String getRequriedDateYYYYDDMM(int days) {
	SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
	Calendar cal=sim.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH, days);
	String reqDate=sim.format(cal.getTime());
	return reqDate;
	
		
		
		
	}

}
