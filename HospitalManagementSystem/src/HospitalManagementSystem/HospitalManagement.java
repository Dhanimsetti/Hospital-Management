package HospitalManagementSystem;
public class HospitalManagement{
    public static void main(String[] args){
        HospitalResources resources=new HospitalResources();
        DoctorConsole doctor=new DoctorConsole(resources);
        PharmacyConsole pharmacy=new PharmacyConsole(resources);
        LabSystem lab=new LabSystem(resources);
        doctor.start();
        pharmacy.start();
        lab.start();
    }
}
