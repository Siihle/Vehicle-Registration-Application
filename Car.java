package reg;

public class Car{
	private String make;
	private String model;
	private String vin;
	private String plateNum;
	private int year;
	private int millage;
	
	public void setMake(String make){
		this.make = make;
	}
		public void setModel(String model){
		this.model = model;
	}
		public void setVin(String vin){
		this.vin = vin;
	}
		public void setPlateNum(String plateNum){
		this.plateNum = plateNum;
	}
		public void setYear(int year){
		this.year = year;
	}
		public void setMillage(int millage){
		this.millage = millage;
	}
	
	public String getMake(){
		return make;
	}
	
	public String getModel(){
		return model;
	}
	
	public String getVin(){
		return vin;
	}
	
	public String getPlateNum(){
		return plateNum;
	}
	
	public int getYear(){
		return year;
	}
	
	public int getMillage(){
		return millage;
	}
}