package BicycleAPP;
import java.util.Scanner;
import java.util.InputMismatchException;
public class BicycleAPP {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		boolean cont=true;
		// close the program when the user quits
		while (cont==true) {
			try {
				// get the usere information
				System.out.print("\nHello, welcome to the bicycle handling APP.");
				System.out.print("\nEnter your desired RPMs.");
				int rpm=userinput.nextInt();
				System.out.print("Enter your desired speed. (mph)");
				int speed=userinput.nextInt();
				System.out.print("Enter your desired gear.");
				int gear=userinput.nextInt();
				userinput.nextLine();
				System.out.print("Enter your bicycle type.");
				String type=userinput.nextLine();
				System.out.print("Enter your name.");
				String name=userinput.nextLine();
				if (name.equals("q")||name.equals("quit")||type.equals("q")||type.equals("quit")) {
					cont=false;
				}
				// add this info to the class instance
				Bicycle bike=new Bicycle(rpm, speed, gear, type, name);
				System.out.print(bike.getInfo());
				// make the workout plan and change some bike information
				System.out.print("\n\nHere is your workout plan:\n");
				System.out.print("Ride your bike at "+ bike.cadence+ " RPM for "+(bike.speed-bike.gear)+
						" minutes to get a good workout.\n");
				if (bike.speed>25) {
					System.out.print("Looks like you are planning on going fast enough for a good workout.\n");
				}
				else if (bike.speed<=25) {
					System.out.print("Your are not going fast enough for a good workout, go faster.\n");
				}
				if (bike.gear<=4) {
					System.out.print("You will want to raise your gear to around 6-7 because you will\n"
							+ " not get a good workout at this level.\n");
				}
				if (bike.type.equals("Trek")) {
					System.out.print("Additionally, you will want to get a new bike. Yours sucks.\n");
				}
				// display the new bike info
				Bicycle bike2= new Bicycle(rpm,30,7,"Schwinn",name);
				System.out.print("\nThis is your new bike info for a better workout: \n"+bike2.getInfo());
			}
			catch (InputMismatchException e) {
				cont=false;
			}
		}
		
	}

}
