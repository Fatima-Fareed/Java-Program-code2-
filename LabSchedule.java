import java.util.Scanner;
public class LabSchedule{
	public static void main(String []args){
	Scanner input = new Scanner(System.in);
	System.out.println("Enter detail for Session 1:");
	System.out.println("Day: ");
	int day1 =input.nextInt();
while (day1 < 1 || day1 > 5){
	System.out.println("Invalid! Enter day (1-5): ");
}
	System.out.println("Lab number: ");
	int lab1 = input.nextInt();
while (lab1<1 || lab1>3){
	System.out.println("Invalid! Enter lab number (1-3): ");
}
	System.out.println("Instructor ID: ");
	int inst1 = input.nextInt();
while (inst1 < 1 || inst1 > 10){
	System.out.println("Invalid! Enter Instructor ID (1-10): ");
}
	System.out.println("Starting hour: ");
	int start1 = input.nextInt();
while (start1 < 8 || start1 > 17){
	System.out.println("Invalid! Starting hour (8-17): ");
}
System.out.println("Ending hour: ");
	int end1 = input.nextInt();
while (end1 < 9 || end1 > 18){
	System.out.println("Invalid! Ending hour (9-18, > start): ");
}

System.out.println("Enter detail for Session 2:");
	System.out.println("Day: ");
	int day2 =input.nextInt();
while (day2 < 1 || day2 > 5){
	System.out.println("Invalid! Enter day (1-5): ");
}
	System.out.println("Lab number: ");
	int lab2 = input.nextInt();
while (lab2 < 1 || lab2 > 3){
	System.out.println("Invalid! Enter lab number (1-3): ");
}
	System.out.println("Instructor ID: ");
	int inst2 = input.nextInt();
while (inst2 < 1 || inst2 > 10){
	System.out.println("Invalid! Enter Instructor ID (1-10): ");
}
	System.out.println("Starting hour: ");
	int start2 = input.nextInt();
while (start2 < 8 || start2 > 17){
	System.out.println("Invalid! Starting hour (8-17): ");
}
System.out.println("Ending hour: ");
	int end2 = input.nextInt();
while (end2 < 9 || end2 > 18){
	System.out.println("Invalid! Ending hour (9-18, > start): ");
}
System.out.println("Enter detail for Session 3:");
	System.out.println("Day: ");
	int day3 =input.nextInt();
while (day3 < 1 || day3 > 5){
	System.out.println("Invalid! Enter day (1-5): ");
}
	System.out.println("Lab number: ");
	int lab3 = input.nextInt();
while (lab1<3 || lab3>3){
	System.out.println("Invalid! Enter lab number (1-3): ");
}
	System.out.println("Instructor ID: ");
	int inst3 = input.nextInt();
while (inst3 < 1 || inst3 > 10){
	System.out.println("Invalid! Enter Instructor ID (1-10): ");
}
	System.out.println("Starting hour: ");
	int start3 = input.nextInt();
while (start3 < 8 || start3 > 17){
	System.out.println("Invalid! Starting hour (8-17): ");
}
System.out.println("Ending hour: ");
	int end3 = input.nextInt();
while (end3 < 9 || end3 > 18){
	System.out.println("Invalid! Ending hour (9-18, > start): ");
}
System.out.println("Enter detail for Session 4:");
	System.out.println("Day: ");
	int day4 =input.nextInt();
while (day1 < 4 || day4 > 5){
	System.out.println("Invalid! Enter day (1-5): ");
}
	System.out.println("Lab number: ");
	int lab4 = input.nextInt();
while (lab4<1 || lab4>3){
	System.out.println("Invalid! Enter lab number (1-3): ");
}
	System.out.println("Instructor ID: ");
	int inst4 = input.nextInt();
while (inst4 < 1 || inst4 > 10){
	System.out.println("Invalid! Enter Instructor ID (1-10): ");
}
	System.out.println("Starting hour: ");
	int start4 = input.nextInt();
while (start4 < 8 || start4 > 17){
	System.out.println("Invalid! Starting hour (8-17): ");
}
        System.out.println("Ending hour: ");
	int end4 = input.nextInt();
while (end4 < 9 || end4 > 18){
	System.out.println("Invalid! Ending hour (9-18, > start): ");
}
boolean hasconflict = false; 
	System.out.println("Checking Timetable Conflicts: "); 


	if(hasconflict){
	System.out.println("Timetable Conflicts Detected.");
}
	else{ 
System.out.println("The laboratory timetable is conflict-free.");
}









	
	}
}