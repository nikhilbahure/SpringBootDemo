package in.nb.beans;

public class Address 
{ 
	 private int houseno;
	 private String city;
	 private int pin;
	public int getHouseno() {
		return houseno;
	}
	public String getCity() {
		return city;
	}
	public int getPin() {
		return pin;
	}
	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	@Override
	public String toString() {
		return "Houseno= " + houseno + ", city= " + city + ", pin= " + pin;
	}
	 
	 

}
