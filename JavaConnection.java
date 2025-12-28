package week4day1;
// Implement the interface in a Concrete class
public class JavaConnection implements DatabseConnection {

	@Override
	public void connect() {
		// TODO Auto-generated method stub
		System.out.println("data connected successfully");
	}

	@Override
	public void executeUpdate() {
		// TODO Auto-generated method stub
		System.out.println("updated successfully");
	}
	public static void main(String[] args) {
		//creating object and call the methods
	    JavaConnection dt=new JavaConnection();
	    dt.connect();
	    dt.disconnect();
	    dt.executeUpdate();
	   
	}

}
