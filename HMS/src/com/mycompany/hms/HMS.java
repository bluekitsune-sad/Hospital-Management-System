package com.mycompany.hms;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.*;
import java.lang.*;
import java.lang.String;

public class HMS{
    public static void main(String[] args) throws IOException {
       Start pg = new Start();
       pg.Show();
    }
}
class Start {
    Scanner sc = new Scanner(System.in);
    Patients obj1 = new Patients();
    Doctors obj2 = new Doctors();
    Medicines obj3 = new Medicines();
    Facilities obj4 = new Facilities();
    Staff obj5 = new Staff();
    Laboratory obj6 = new Laboratory();
    Extra obj = new Extra();

    void Show() throws IOException {
        obj.PressAnyKey();
        System.out.println("\n\t\t###################################");
        System.out.println("\t\t### Hospital Management System ####");
        System.out.println("\t\t###################################");

    //"hh" in pattern is for 12-hour time format and "aa" is for AM/PM
        System.out.println("\t\t   Date:\t\t\t\t\tTime:");
    SimpleDateFormat dateTimeInPST = new SimpleDateFormat("\t\tyyyy-MMM-dd \t\t\thh:mm:ss aa");
    //Setting the time zone
        dateTimeInPST.setTimeZone(TimeZone.getTimeZone("PST"));
        System.out.println(dateTimeInPST.format(new Date()));

        System.out.println("\t\t************** MENU ***************\n");
        System.out.println("\t\t1.Patients  2.Doctors  3.Medicines \n\n\t\t4.Facilities  5.Staff  6.Laboratory \n");
        System.out.println("\t\t***********************************\n");
        System.out.print("\t\tChoose your option: ");
    char user = sc.next().charAt(0);
        switch (user){
        case '1':
            System.out.println("\n\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t\t*******  Patients Section  ********");
            System.out.println("\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            obj1.AskPatients();
            break;
        case '2':
            System.out.println("\n\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t\t********  Doctors Section  ********");
            System.out.println("\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            obj2.AskDoctors();
            break;
        case '3':
            System.out.println("\n\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t\t*******  Medicines Section  *******");
            System.out.println("\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            obj3.AskMedicines();
            break;
        case '4':
            System.out.println("\n\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t\t******  Facilities Section  *******");
            System.out.println("\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            obj4.AskFacilities();
            break;
        case '5':
            System.out.println("\n\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t\t*********  Staff Section  *********");
            System.out.println("\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            obj5.AskStaff();
            break;
        case '6':
            System.out.println("\n\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("\t\t******  Laboratory Section  *******");
            System.out.println("\t\t~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            obj6.AskLaboratory();
            break;


        default:
            System.out.println("Enter a valid No!");
            obj.PressAnyKey();
        }
    }
}
class Doctors {
    Scanner sc = new Scanner(System.in);
    void AskDoctors() throws IOException {
        int user1;
        System.out.println("\t\t1.Create new doctor entry\n");
        System.out.println("\t\t2.Existing doctors list\n");
        System.out.println("\t\t3.Select disease: \n");
        System.out.println("\t\t4.Goto Main Page: \n");
        System.out.print("\t\tEnter your choice: ");
        user1 = sc.nextInt();
        if (user1 == 1) {

            try {//The try statement allows you to define a block of code to be tested for errors while it is being executed.
                InfoDoctors();
            } catch (IOException e) {// The catch statement allows you to define a block of code to be executed, if an error occurs in the try block.
                e.printStackTrace();
            }
            AskDoctors();
        }
        else if (user1 == 2) {
            try {
                DoctorsData();
            } catch (IOException e) {
                e.printStackTrace();//e.printStackTrace is a tool used to handle exceptions and errors.
            }
            AskDoctors();
        }else if (user1 == 3){
            SelectDisease();
            AskDoctors();
        }else if (user1 == 4){
            Start pg = new Start();
            pg.Show();
        }else {
            System.out.println("Wrong Entry!");
            AskDoctors();
        }
    }
    void InfoDoctors() throws IOException {

        Object[] doc = new Object[]{12345, "*************", "*************", "********", "y", 123};

        System.out.println();
        System.out.print("\t\tEnter your ID: ");
        doc[0] = sc.nextInt();
        sc.nextLine();
        System.out.print("\t\tEnter your name: ");
        doc[1] = sc.nextLine();
        System.out.print("\t\tYou are Specialists in? : ");
        doc[2] = sc.nextLine();
        System.out.print("\t\tEnter your qualification: ");
        doc[3] = sc.nextLine();
        System.out.print("\t\tEnter your timing: ");
        doc[4] = sc.nextLine();
        System.out.print("\t\tEnter your room number: ");
        doc[5] = sc.nextInt();

        FileWriter f2 = new FileWriter("Doctors.excel", true);

        f2.write("\n");
        System.out.println("ID \t\tName \t\t\t\tSpecialists \tQualification\tTiming \t\t Room No");
        for(Object o : doc){
            f2.write((o + "\t\t"));
        }
        f2.close();
    }
    void DoctorsData() throws IOException {

        FileReader r = new FileReader("Doctors.excel");
        int data;
        String text = "";
        while ((data = r.read()) != -1) {
            text += data;
            System.out.print((char) data);

        }
        System.out.println(" ");
        r.close();
    }
    void SelectDisease() {
        System.out.println("\n 1.Allergy Refer to- Dr. Basit Shaukat (Press 'A' for Allergy)");
        System.out.println("\n 2.Throat pain Refer to- Dr. Osman Yusuf (Press 'T' for Throat pain)");
        System.out.println("\n 3.Fungus - Refer to Dr. Hira Baqai (Press 'F' for Fungus)");
        System.out.println("\n 4.Diabetes - Refer Dr. Sabir Hussain (Press 'D' for Diabetes)");
        System.out.println("\n 5.Nausea - Refer to Dr. Areeba Rehman (Press 'N' for Nausea)");
        System.out.println("\n 6.Malaria - Refer to Dr. Abdul Shakoor (Press 'M' for Malaria)");
        System.out.println("\n 7.Jaundice -Refer to Dr. Javed Akram (Press 'J' for Jaundice)");
        System.out.print("\n----------------------------------\n\tMention it's first letter:\n----------------------------------");
        System.out.print("\n\nChoose from the following diseases: ");

        char user = sc.next().charAt(0);

        switch (user) {
            case 'A', 'a':
                System.out.println("\nYou are Recommended to Take Des-loratadine (Clarinex) for 7 Days\n");
                break;

            case 'T', 't':
                System.out.println("\n\nYou are Recommended to Take Joshanda for 7 Days\n");
                break;

            case 'F', 'f':
                System.out.println("\n\nYou should go under diagnosis Consult a dermatologist\n");
                break;

            case 'D', 'd':
                System.out.println("\nYou are Recommended to Take Dapagliflozin or Metformin XR Xigduo XR for 2 months\n");
                break;

            case 'N', 'n':
                System.out.println("\nYou are Recommended to Take Zofran ondansetron for 5 Days\n");
                break;
            case 'M', 'm':
                System.out.println("\nYou are Recommended to Take Brufin and Amoxcil capsul 1 month\n");
                break;
            case 'J', 'j':
                System.out.println("\nYou are Recommended to Take Flagil and Probiotin for 1 month\n");
                break;
            default:
                System.out.println("Enter a valid character!");
        }
    }
}
class Patients {
    Scanner sc = new Scanner(System.in);
    public void AskPatients() {
        int user1;
        System.out.println("\t\t1.Create new patient entry\n");
        System.out.println("\t\t2.Existing patients list\n");
        System.out.println("\t\t3.Goto Main Page\n");
        System.out.print("\t\tEnter your choice: ");
        user1 = sc.nextInt();
        if (user1 == 1) {
            try {
                InfoPatients();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskPatients();
        } else {
            if (user1 == 2) {
                try {//The try statement allows you to define a block of code to be tested for errors while it is being executed.
                    PatientsData();
                } catch (IOException e) { //The catch statement allows you to define a block of code to be executed, if an error occurs in the try block.
                    e.printStackTrace();
                }
            }else if (user1 == 3){
                Start pg = new Start();
                try {
                    pg.Show();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }else {
                System.out.println("Wrong Entry!");
            }
            AskPatients();
        }
    }

    void InfoPatients() throws IOException {
        Object[] obj;
        obj = new Object[]{123, "lsdjl", "sajdkljl", "M", 87};

        System.out.print("\t\tEnter your ID: ");
        obj[0] = sc.nextInt();
        sc.nextLine();
        System.out.print("\t\tEnter your name: ");
        obj[1] = sc.nextLine();
        System.out.print("\t\tEnter your disease: ");
        obj[2] = sc.nextLine();
        System.out.print("\t\tEnter your gender: ");
        obj[3] = sc.nextLine();
        System.out.print("\t\tEnter your age: ");
        obj[4] = sc.nextInt();


        FileWriter ab = new FileWriter("Patients.excel", true);

        System.out.println(" ");
        ab.write("\n");
        for(int i = 0; i < obj.length; i++) {

            ab.write((obj[i] + " \t\t "));
            System.out.println((obj[i]) + "\t\t");

        }
        ab.close();
        try {
            PatientsData();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void PatientsData() throws IOException {

        FileReader r = new FileReader("Patients.excel");
        int data;
        String text = "";
        while ((data = r.read()) != -1) {
            text += data;
            System.out.print((char) data);

        }
        System.out.println(" ");
        r.close();


    }
}

class Medicines {
    Scanner sc = new Scanner(System.in);
    public void AskMedicines(){
        int user1;
        System.out.println("\t\t1.Create new medicines entry\n");
        System.out.println("\t\t2.Existing medicines list\n");
        System.out.println("\t\t3.Goto Main Page\n");
        System.out.print("\t\tEnter your choice: ");
        user1 = sc.nextInt();
        if (user1 == 1){
            try {
                InfoMedicines();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskMedicines();
        }else if (user1 == 2){
            try {
                MedicinesData();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskMedicines();
        }else if (user1 == 3){
            Start pg = new Start();
            try {
                pg.Show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else{
            System.out.println("Wrong Entry!");
            AskMedicines();
        }
    }
    void InfoMedicines() throws IOException{
        sc.nextLine();

        Object[] med;
        med=new Object[]{"lsdjl","sajdkljl",12-45-32,87};

        System.out.print("\t\tEnter medicine name: ");
        med[0] = sc.nextLine();
        System.out.print("\t\tEnter your company: ");
        med[1] = sc.nextLine();
        System.out.print("\t\tEnter your expiry date (dd-mm-yy): ");
        med[2] = sc.nextLine();
        System.out.print("\t\tEnter your cost in Rs: ");
        med[3] = sc.nextInt();

        FileWriter f3 = new FileWriter("Medicines.excel",true);

        System.out.println(" ");
        f3.write("\n");
        for (int i = 0; i < med.length ; i++) {

            f3.write((med[i] +" \t\t "));
        }

        f3.close();

        MedicinesData();
    }
    void MedicinesData() throws IOException{
        FileReader r=new FileReader("Medicines.excel");
        int data;
        String text="";
        while ((data=r.read())!=-1){
            text+=data;
            System.out.print((char)data);
        }
        System.out.println(" ");
        r.close();
    }
}
class Facilities {
    Scanner sc = new Scanner(System.in);
    String new_facility;
    void AskFacilities(){
        int user1;
        System.out.println("\t\t1.Create new facilities entry\n");
        System.out.println("\t\t2.Existing facilities list\n");
        System.out.println("\t\t3.goto Main Page\n");
        System.out.print("\t\tEnter your choice: ");
        user1 = sc.nextInt();
        if (user1 == 1){
            try {
                InfoFacilities();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskFacilities();
        }
        else if (user1 == 2){
            try {
                FacilitiesData();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskFacilities();
        }else if (user1 == 3){
            Start pg = new Start();
            try {
                pg.Show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else{
            System.out.println("Wrong Entry!");
            AskFacilities();
        }
    }
    void InfoFacilities() throws IOException{
        System.out.print("\t\tAdd new Facility: ");
        sc.nextLine();
        new_facility = sc.nextLine();

        FileWriter f4 = new FileWriter("Facilities.excel",true);

        System.out.println(" ");
        f4.write("\n");
        f4.write("\t\t"+new_facility);
        f4.close();
        FacilitiesData();
    }
    void FacilitiesData() throws IOException{
        FileReader r=new FileReader("Facilities.excel");
        int data;
        String text="";
        while ((data=r.read())!=-1){
            text+=data;
            System.out.print((char)data);
        }
        System.out.println(" ");
        r.close();
    }
}
class Staff {
    Scanner sc = new Scanner(System.in);
    String new_staff,post;
    void AskStaff(){
        int user1;
        System.out.println("\t\t1.Create new staff entry\n");
        System.out.println("\t\t2.Existing staff list\n");
        System.out.println("\t\t3.Goto Main Page\n");
        System.out.print("\t\tEnter your choice: ");
        user1 = sc.nextInt();
        if (user1 == 1){
            try {
                InfoStaff();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskStaff();
        }
        else if (user1 == 2){
            try {
                StaffData();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskStaff();
        }else if (user1 == 3){
            Start pg = new Start();
            try {
                pg.Show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else{
            System.out.println("Wrong Entry!");
            AskStaff();
        }
    }
    void InfoStaff() throws IOException{
        System.out.print("\t\tEnter your name: ");
        sc.nextLine();
        new_staff = sc.nextLine();
        System.out.print("\t\tEnter your post: ");
        post = sc.nextLine();
        FileWriter f5 = new FileWriter("Staffs.excel",true);

        System.out.println(" ");
        f5.write("\n");
        f5.write(new_staff);
        f5.write("\t\t"+post);
        f5.close();
        StaffData();
    }
    void StaffData() throws IOException{

        FileReader r=new FileReader("Staffs.excel");
        int data;
        String text="";
        while ((data=r.read())!=-1){
            text+=data;
            System.out.print((char)data);

        }
        System.out.println(" ");
        r.close();

    }
}
class Laboratory {
    Scanner sc = new Scanner(System.in);
    String laboratory;int amount;
    void AskLaboratory(){
        int user1;
        System.out.println("\t\t1.Create new laboratory entry\n");
        System.out.println("\t\t2.Existing laboratories list\n");
        System.out.println("\t\t3.Goto Main Page\n");
        System.out.print("\t\tEnter your choice: ");
        user1 = sc.nextInt();
        if (user1 == 1){
            try {
                InfoLaboratory();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskLaboratory();
        }else if (user1 == 2){
            try {
                LaboratoryData();
            } catch (IOException e) {
                e.printStackTrace();
            }
            AskLaboratory();
        }else if (user1 == 3){
            Start pg = new Start();
            try {
                pg.Show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }else{
            System.out.println("Wrong Entry!");
            AskLaboratory();
        }
    }
    void InfoLaboratory() throws IOException{
        System.out.print("\t\tEnter laboratory name: ");
        sc.nextLine();
        laboratory = sc.nextLine();
        System.out.print("\t\tEnter amount: ");
        amount = sc.nextInt();

        FileWriter f6 = new FileWriter("Laboraties.excel",true);

        System.out.println(" ");
        f6.write("\n");
        f6.write(laboratory);
        f6.write("\t\t"+amount);
        f6.close();
        LaboratoryData();
    }
    void LaboratoryData() throws IOException{

        FileReader r=new FileReader("Laboraties.excel");
        int data;
        String text="";
        while ((data=r.read())!=-1){
            text+=data;
            System.out.print((char)data);

        }
        System.out.println(" ");
        r.close();

    }
}
class Extra{
    public void PressAnyKey() {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("\nPress any key...");
        try {
            input.readLine();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}