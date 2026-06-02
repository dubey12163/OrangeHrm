package Utilies;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extendManager {

	    public static ExtentReports extent;

	    public static ExtentReports getInstance() {

	        if (extent == null) {

	            ExtentSparkReporter spark =
	                    new ExtentSparkReporter("target/ExtentReport.html");

	            spark.config().setReportName("OrangeHRM Automation");
	            spark.config().setDocumentTitle("Test Report");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);
	        }

	        return extent;
	    }
	}


