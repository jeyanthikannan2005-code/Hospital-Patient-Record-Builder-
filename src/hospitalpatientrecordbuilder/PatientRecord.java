package hospitalpatientrecordbuilder;
public class PatientRecord {
    private String name;
    private int age;
    private String disease;
    private String doctorname;
    private String roomtype;
    private int billamount;
    private PatientRecord(Builder builder)
    {
        this.name=builder.name;
        this.age=builder.age;
        this.disease=builder.disease;
        this.doctorname=builder.doctorname;
        this.roomtype=builder.roomtype;
        this.billamount=builder.billamount;
    }
    public void display()
    {
        System.out.println("Name of the patient :"+name);
        System.out.println("Name of the patient :"+age);
        System.out.println("Name of the patient :"+disease);
        System.out.println("Name of the patient :"+doctorname);
        System.out.println("Name of the patient :"+roomtype);
        System.out.println("Name of the patient :"+billamount);        
    }
    public static class Builder
    {
    private String name;
    private int age;
    private String disease;
    private String doctorname;
    private String roomtype;
    private int billamount;
    public Builder setname(String name)
    {
        this.name=name;
        return this; 
    }
    public Builder setage(int age)
    {
        this.age=age;
        return this;
    }
    public Builder setdisease(String disease)
    {
       this.disease=disease;
        return this;
        
    }
    public Builder setdoctorname(String doctorname)
    {
       this.doctorname=doctorname;
        return this;
        
    }
    public Builder setroomtype(String roomtype)
    {
       this.roomtype=roomtype;
        return this;
        
    }
    public Builder setbillamount(int billamount)
    {
       this.billamount=billamount;
        return this;
        
    }
    public PatientRecord buit()
    {
        
        return new PatientRecord(this);
        
    }
    }
}
