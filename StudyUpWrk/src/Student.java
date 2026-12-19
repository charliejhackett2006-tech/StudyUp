import java.io.Serializable;
import java.util.ArrayList;

public class Student implements Serializable{
	private String name;
	private String email;
	private String course;
	
	private ArrayList<String> modules = new ArrayList<>();
	private ArrayList<TimeSlot> availability = new ArrayList<>();
	
	private ArrayList<Student> sentRequests = new ArrayList<>();
	private ArrayList<Student> incomingRequests = new ArrayList<>();
	
	private ArrayList<Student> connections = new ArrayList<>();
	
	public Student(String name, String email, String course) {
		this.name= name;
		this.email= email;
		this.course=  course;
		

	}
	
	public String getName() {return name;}
	public String getEmail() {return email;}
	public String getCourse() {return course;}
	
	public ArrayList<String> getModules() { return modules; }

	public void addModule(String module) {
	    modules.add(module);
	}

	public boolean removeModule(String module) {
	    return modules.remove(module);
	}
	public boolean hasModule(String module) {
		return modules.contains(module);
	}
	public int countSharedModules(Student other) {
		int count = 0;
		for (String m: modules) {
			if (other.hasModule(m)) {
				count++;
			}
		}
		return count;
	}
	public int countOverlappingSlots(Student other) {
	    int count = 0;
	    for (TimeSlot mine : availability) {
	        for (TimeSlot theirs : other.availability) {
	            if (mine.overlaps(theirs)) {
	                count++;
	            }
	        }
	    }
	    return count;
	}
	
	public boolean hasSentRequestTo(Student other) {
	    return sentRequests.contains(other);
	}

	public void sendRequestTo(Student other) {
	    sentRequests.add(other);
	    other.incomingRequests.add(this);
	}

	public ArrayList<Student> getIncomingRequests() {
	    return incomingRequests;
	}
	
	public ArrayList<Student> getConnections() {
	    return connections;
	}

	public boolean isConnectedTo(Student other) {
	    return connections.contains(other);
	}

	public void acceptRequestFrom(Student other) {
	    incomingRequests.remove(other);
	    other.sentRequests.remove(this);
	    //fixing matching bug
	    sentRequests.remove(other);
	    other.incomingRequests.remove(this);
	    connections.add(other);
	    other.connections.add(this);
	}

	public void declineRequestFrom(Student other) {
	    incomingRequests.remove(other);
	    other.sentRequests.remove(this);
	}
	
	public ArrayList<String> getSharedModules(Student other) {
	    ArrayList<String> shared = new ArrayList<>();
	    for (String m : modules) {
	        if (other.hasModule(m)) {
	            shared.add(m);
	        }
	    }
	    return shared;
	}

	public String getStudyPartnersText() {
	    if (connections.isEmpty()) {
	    	return "You have no study partners yet.";
	    }

	    String text = "My study partners:";
	    for (Student partner : connections) {
	        text += "\n  " + partner.getName() + " | " + partner.getEmail()
	                + " | shared modules: " + getSharedModules(partner);
	    }
	    return text;
	}
	
	public void addSlot(TimeSlot slot) {
		availability.add(slot);
	}
	
	
	public String getProfileText() {
		String response = "Name: "+name+"\nEmail:"+email+"\nCourse:"+course+"\nModules: "+modules+"\nAvailability:";
		
		for (TimeSlot slot: availability) {
			response +="\n "+slot;
		}
		response += "\nPending requests:";
		for (Student s : incomingRequests) {
		    response += "\n  " + s;
		}
		return response;
	}
	
    @Override
    public String toString() {
    	return name+"("+email+")";
    }
    

}
