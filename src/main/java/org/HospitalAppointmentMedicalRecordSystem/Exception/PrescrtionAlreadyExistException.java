package org.HospitalAppointmentMedicalRecordSystem.Exception;

//import org.HospitalAppointmentMedicalRecordSystem.Dao.PrescrtionAlreadyExistException;

public class PrescrtionAlreadyExistException extends RuntimeException{

	public PrescrtionAlreadyExistException(String msg) {
		super(msg);
	}
}
