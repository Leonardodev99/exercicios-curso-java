package entities;

public class Student {

    public String name;
    public double note1;
    public double note2;
    public double note3;

   public double finalGrade() {
     double mf =   (note1 + note2 + note3);
  
     if(mf >= 60) {
      System.out.printf("FINAL GRADE = %.2f%nPASS%n", mf );
     }
      else {
        double missing = 100 - mf;
        System.out.printf("FINAL GRADE = %.2f%nMISSING %.2f%nPOINTS%n", mf,missing);
      }
     return mf;
     
   }


}
