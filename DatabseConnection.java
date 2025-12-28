package week4day1;
//create interface
public interface DatabseConnection {
	//create abstract methods
	public void connect();
	 public default void  disconnect(){
		 System.out.println("data disconnected");
	 }
	 public void executeUpdate();
}
