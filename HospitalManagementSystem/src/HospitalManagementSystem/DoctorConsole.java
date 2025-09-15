package HospitalManagementSystem;
public class DoctorConsole extends Thread {
    private HospitalResources hospitalResources;

    public DoctorConsole(HospitalResources hospitalResources) {
        this.hospitalResources = hospitalResources;
    }
    @Override
    public void run() {
        hospitalResources.updatePatientRecord("DoctorConsole");
        hospitalResources.updatePrescription("Paracetamol 500mg - 2 per day", "DoctorConsole");
    }
}
