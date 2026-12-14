import java.util.Vector;

public class Teacher extends Employee {
	private String _academicDegree;
	private String _academicTitle;
	private String _position;
	public Department _unnamed_Department_;
	public Vector<Workload> _unnamed_Workload_ = new Vector<Workload>();
	public Vector<Publication> _unnamed_Publication_ = new Vector<Publication>();

	public int getTotalHours() {
		throw new UnsupportedOperationException();
	}

	public void addWorkload(Workload aW) {
		throw new UnsupportedOperationException();
	}
}