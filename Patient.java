
public class Patient {

	private String firstName; 
	private String middleName; 
	private String lastName;
	private String address;
	private String city;
	private String state; 
	private String phone; 
	private String emergencyName; 
	private String emergencyPhone;
	private int zip; 
	
	//constructor
	Patient(){
		firstName = ""; 
		middleName = ""; 
		lastName = "";
		address = "";
		city = "";
		state = ""; 
		phone = ""; 
		emergencyName = ""; 
		emergencyPhone = "";
		zip = 0; 
	}
	
	//setters
	
	public void setFName (String fName) {
		firstName = fName;		
	}
	public void setMName (String mName) {
		middleName = mName;
	}
	public void setLName (String lName) {
		lastName = lName;
	}
	public void setAddress (String uAdress) {
		address = uAdress;
	}
	public void setCity (String uCity) {
		city = uCity;
	}
	public void setState (String uState) {
		state = uState;
	}
	public void setPhone (String uPhone) {
		phone = uPhone;
	}
	public void setEName (String eName) {
		emergencyName = eName;
	}
	public void setEphone (String ePhone) {
		emergencyPhone = ePhone;
	}
	
public void setZip (int uZip) {
	zip = uZip;
	}

// accessors
public String getFName () {
	return firstName;		
}
public String getMName () {
	return middleName;
}
public String setLName () {
	return lastName;
}
public String setAddress () {
	return address;
}
public String setCity () {
	return city;
}
public String setState () {
	return state;
}
public String setPhone () {
	return phone;
}
public String setEName () {
	return emergencyName;
}
public String setEphone () {
	return emergencyPhone;
}

public int setZip () {
	return zip;
}
public String buildFullName () {
	return firstName + " " + middleName + " " + lastName;
}
public String buildAddress() {
	return address + " " + city + " " + state + " " + zip;
}
public String buildEmergencyContact() {
	return emergencyName + " " + emergencyPhone;
}
public String toString() {
	return "Patiient info: \nName: " + buildFullName() + "\n" + "Address: " + buildAddress() + "\n" + "Emergency Contact: " + buildEmergencyContact();
	
	
	
}
}


