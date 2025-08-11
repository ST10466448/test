import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String stdName;
        String stdSurname;
        String stdNumber;
        String stdEmail;
        short Mark1;
        short Mark2;
        short assignmentMark;
        short examMark;
        double DpMark;
        double FinalMark;


        System.out.println("Enter stdName:");
        stdName= scanner.nextLine();

        System.out.println("Enter stdSurname:");
        stdSurname= scanner.nextLine();

        System.out.println("Enter stdNumber:");
        stdNumber= scanner.nextLine();

        System.out.println("Enter stdEmail:");
        stdEmail= scanner.nextLine();

        System.out.println("Enter Mark1:");
        Mark1= scanner.nextShort();

        System.out.println("Mark2:");
        Mark2= scanner.nextShort();
        System.out.println("Enter assignmentMark:");
        assignmentMark= scanner.nextShort();

        System.out.println("Enter examMark:");
        examMark= scanner.nextShort();



        DpMark = (double) CalculateDpMark(Mark1 ,Mark2,assignmentMark);
        System.out.println("DpMark:"+DpMark);

        FinalMark=(double) CalculateFinalMark(DpMark,examMark);
        System.out.println("FinalMark:" + FinalMark);

        if(FinalMark>=0& FinalMark<=46)
        {
            System.out.println("The student FinalMark is;"+ FinalMark);
            System.out.println("failed");
        }
        else if (FinalMark>=47&FinalMark<=49)
        {
            System.out.println("The student FinalMark is;"+ FinalMark);
            System.out.println("Supp pass");
        }
        else if(FinalMark>=50&FinalMark<=74)
        {
            System.out.println("The student FinalMark is;"+ FinalMark);
            System.out.println("Pass");
        }
        else if(FinalMark>=75)
        {
            System.out.println("The student FinalMark is;"+ FinalMark);
            System.out.println("Pass with distinction");
        }




    }
    public static double CalculateDpMark(short Mark1, short Mark2, short assignmentMark){
return((double) (Mark1 + Mark2 + (assignmentMark / 3)));
}
public static double CalculateFinalMark(double DpMark, short examMark){
return((double) (DpMark*0.4+examMark*0.6));
}








        }

