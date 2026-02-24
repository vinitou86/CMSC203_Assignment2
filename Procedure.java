
public class Procedure {

private String procedureName;
private String dateOfProcedure;
private String practitioner;
private double charges;
//constructor
Procedure(){
	procedureName = "";
	dateOfProcedure = "";
	practitioner = "";
	charges = 0;
	}
	//getters
public String getProcedureName() {
return procedureName;
}
public String getDateOfProcedure() {
return dateOfProcedure;
}
public String getPractitioner() {
	return practitioner;
}

public double getCharges() {
	return charges;
}
	// setters
public void setProcedureName(String procedure)
{
	procedureName=procedure;
}	
public void setDateOfProcedure (String date) {
	dateOfProcedure=date;
}
public void setPractitioner (String pract) {
	practitioner=pract;
	}
public void setCharges(double cha) {
	charges = cha;
}
//Displaying info of a procedure
public String toString() {
return "\tProcedure: " + getProcedureName()+ "\n\tProcedure Date: "+getDateOfProcedure() + "\n\tPractitioner: " + getPractitioner() + "\n\tCharge: "+ getCharges() ;
}
}
