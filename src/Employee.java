import java.util.Date;

public abstract class Employee {
	private int _id;
	private String _fullName;
	private Date _hireDate;

	public String getInfo() {
		throw new UnsupportedOperationException();
	}
}