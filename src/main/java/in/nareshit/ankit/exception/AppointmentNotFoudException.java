package in.nareshit.ankit.exception;

public class AppointmentNotFoudException extends RuntimeException {
  public AppointmentNotFoudException() {
	  super();
  }
public AppointmentNotFoudException(String message) {
	  super(message);
  }
}
