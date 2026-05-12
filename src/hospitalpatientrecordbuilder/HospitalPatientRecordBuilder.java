
package hospitalpatientrecordbuilder;
public class HospitalPatientRecordBuilder {
    public static void main(String[] args) {
        PatientRecord a=new PatientRecord.Builder().setname("Sri").setage(21).setdisease("Fever").setdoctorname("Dr.Kumar").setroomtype("Deluxe").setbillamount(15000).buit();
        a.display();
    }
    
}
