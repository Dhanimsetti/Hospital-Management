package HospitalManagementSystem;
public class PharmacyConsole extends Thread{
    private HospitalResources hospitalResources;
    public PharmacyConsole(HospitalResources hospitalResources){this.hospitalResources=hospitalResources;}
    @Override
    public void run(){
        hospitalResources.viewPatientRecord("PharmacyConsole");
        hospitalResources.processPrescription("PharmacyConsole");
    }
}
