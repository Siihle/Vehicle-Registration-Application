package reg;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		List<Car> cars = new ArrayList<Car>();
		
		System.out.println("************************************\n" + 
						   "WELCOME TO THE CAR REG APPLICATION\n" +
						   "************************************");
		System.out.println("(1) Capture vehicle details\n" + 
						   "(2) View vehicle report\n" + 
						   "(3) Exit\n" +
						   "************************************");
						   
		System.out.print("Enter your option(1-3): ");				   
		int menuOption = input.nextInt();
		System.out.println("************************************");
		
		while((menuOption == 1) || (menuOption == 2)){
			if(menuOption == 1){
				Car carObj = new Car();
				
				String make;
				String model;
				String vin;
				String plateNum = "";
				int year;
				int millage;
				
				System.out.println("Enter the make of the car: ");
				make = input.next();
				
				
				System.out.println("Enter the model of the car: ");
				model = input.next();
				 
				System.out.println("Enter the vin number");
				vin = input.next();
				while(!(vin.length() == 17)){
					System.out.println("Vin must be 17 characters long");
					vin = input.next();
				}
				
				System.out.println("Enter (1) for old format plate number, and (2) for new format plate number");
				int plateChoice = input.nextInt();
				if(plateChoice == 1){
					System.out.println("Enter plate number e.g. AAA123GP");
					plateNum = input.next();
				}else if(plateChoice == 2){
					System.out.println("Enter plate number e.g. AA12BBGP");
					plateNum = input.next();
				}
				
				System.out.println("Enter the year");
				year = input.nextInt();
				
				System.out.println("Enter the millage");
				millage = input.nextInt();
				
				carObj.setMake(make);
				carObj.setModel(model);
				carObj.setVin(vin);
				carObj.setPlateNum(plateNum);
				carObj.setYear(year);
				carObj.setMillage(millage);
				
				cars.add(carObj);
			}else if(menuOption == 2){
				if(cars.isEmpty()){
					System.out.println("************************************");
					System.out.println("No cars captured");
				}else{
					System.out.println("************************************\n" + 
									   "VEHICLE REPORT\n" +
									   "************************************\n");
					for(Car carObject: cars){
						System.out.println("MAKE: " + carObject.getMake() +
										   "\nMODEL: " + carObject.getModel() + 
										   "\nVIN: " + carObject.getVin() + 
										   "\nPLATE NUMBER: " + carObject.getPlateNum() +
										   "\nYEAR: " + carObject.getYear() +
										   "\nMILLAGE: " + carObject.getMillage() +
										   "\n************************************\n");
					}
				}
			}
			System.out.println("************************************");
			System.out.println("(1) Capture vehicle details\n" + 
							   "(2) View vehicle report\n" + 
							   "(3) Exit\n" + 
							   "************************************");
							   
			System.out.print("Enter your option(1-3): ");				   
			menuOption = input.nextInt();
			System.out.println("************************************");
		}
		System.out.println("************************************\n" +
						   "Thanks for using the app\n" +
						   "************************************");
	}
}