package HospitalManagementSystem;

public class HospitalResources{
    private String patientInfo="Initial Record";
    private String prescriptionNote="No Prescription";
    private int stockCount=10;

    public synchronized void updatePatientRecord(String systemName){
        System.out.println(systemName+" is updating patient record...");
        try{Thread.sleep(1000);}catch(InterruptedException e){e.printStackTrace();}
        patientInfo="Updated record by "+systemName;
        System.out.println("Patient record updated: "+patientInfo);
    }

    public synchronized void viewPatientRecord(String systemName){
        System.out.println(systemName+" is viewing patient record: "+patientInfo);
    }

    public synchronized void updatePrescription(String prescriptionText,String systemName){
        System.out.println(systemName+" is writing prescription...");
        try{Thread.sleep(1000);}catch(InterruptedException e){e.printStackTrace();}
        prescriptionNote=prescriptionText;
        System.out.println("Prescription updated: "+prescriptionNote);
    }

    public synchronized void processPrescription(String systemName){
        System.out.println(systemName+" is processing prescription: "+prescriptionNote);
        if(stockCount>0){
            stockCount--;
            System.out.println("Medicine dispensed. Remaining stock: "+stockCount);
        } else{
            System.out.println("No stock available for prescription!");
        }
    }

    public synchronized void updateLabResults(String testName,String systemName){
        System.out.println(systemName+" is updating lab results: "+testName);
        try{Thread.sleep(1000);}catch(InterruptedException e){e.printStackTrace();}
        System.out.println(systemName+" finished updating lab results.");
    }
}
