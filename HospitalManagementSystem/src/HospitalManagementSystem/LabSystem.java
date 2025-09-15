package HospitalManagementSystem;
public class LabSystem extends Thread{
    private HospitalResources hospitalResources;
    public LabSystem(HospitalResources hospitalResources){this.hospitalResources=hospitalResources;}
    @Override
    public void run(){
        hospitalResources.updateLabResults("Blood Test","LabSystem");
        hospitalResources.viewPatientRecord("LabSystem");
    }
}
