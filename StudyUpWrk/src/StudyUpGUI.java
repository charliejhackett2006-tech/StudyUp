import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class StudyUpGUI extends JFrame implements ActionListener{
	
	private JTextField nameField;
	private JTextField emailField;
	private JTextField courseField;
	
	private JTextField moduleField;
	private JButton addModuleButton;
	private JButton removeModuleButton;
	
	private JButton createButton;
	private JButton viewButton;
	
	private JList<Student> studentListDisplay;
	private JTextArea profileArea;
	
	private ArrayList<Student> studentList;
	
	private JTextField dayField;
	private JTextField startField;
	private JTextField endField;
	private JButton addSlotButton;
	
	private JTextField searchField;
	private JButton findButton;
	
	private JButton rankButton;
	
	private JButton requestButton;
	
	private JButton acceptButton;
	private JButton declineButton;
	
	private JButton partnersButton;
	
	private JButton demoButton;//adding students for demo
	
	public StudyUpGUI() {
		super("StudyUp");
		setSize(650, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        studentList = new ArrayList<>();
        
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 6, 6));
        
        nameField = new JTextField();
        emailField = new JTextField();
        courseField = new JTextField();
        
        formPanel.add(new JLabel("Name: "));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Email: "));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Course: "));
        formPanel.add(courseField);
        
        formPanel.add(new JLabel(""));
        createButton = new JButton("Create Account");
        createButton.addActionListener(this);
        formPanel.add(createButton);
        
        studentListDisplay = new JList<>();
        profileArea = new JTextArea();
        profileArea.setEditable(false);
        
        JPanel centerPanel = new JPanel(new GridLayout(1,2,6,6));
        centerPanel.add(new JScrollPane(studentListDisplay));
        centerPanel.add(new JScrollPane(profileArea));
        
        add(formPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new GridLayout(0, 1));
        JPanel viewPanel = new JPanel(new FlowLayout());
        viewButton = new JButton("View Profile");
        viewButton.addActionListener(this);
        viewPanel.add(viewButton);
        bottomPanel.add(viewPanel);
        add(bottomPanel, BorderLayout.SOUTH);
        
        JPanel modulePanel = new JPanel(new FlowLayout());
        moduleField = new JTextField(10);
        addModuleButton = new JButton("Add Module");
        addModuleButton.addActionListener(this);
        
        modulePanel.add(new JLabel("Module:"));
        modulePanel.add(moduleField);
        modulePanel.add(addModuleButton);
        
        removeModuleButton = new JButton("Remove Module");
        removeModuleButton.addActionListener(this);
        modulePanel.add(removeModuleButton);
        bottomPanel.add(modulePanel);
        
        JPanel slotPanel = new JPanel(new FlowLayout());
        dayField = new JTextField(8);
        startField = new JTextField(3);
        endField = new JTextField(3);
        addSlotButton = new JButton("Add Slot");
        addSlotButton.addActionListener(this);
        slotPanel.add(new JLabel("Day:"));
        slotPanel.add(dayField);
        slotPanel.add(new JLabel("Start (0-23):"));
        slotPanel.add(startField);
        slotPanel.add(new JLabel("End (0-23):"));
        slotPanel.add(endField);
        slotPanel.add(addSlotButton);
        bottomPanel.add(slotPanel);    
        
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchField = new JTextField(10);
        findButton = new JButton("Find Students");
        findButton.addActionListener(this);
        searchPanel.add(new JLabel("Find by module:"));
        searchPanel.add(searchField);
        searchPanel.add(findButton);
        bottomPanel.add(searchPanel);
        
        JPanel rankPanel = new JPanel(new FlowLayout());
        rankButton = new JButton("Rank Matches");
        rankButton.addActionListener(this);
        rankPanel.add(rankButton);
        bottomPanel.add(rankPanel);
        
        JPanel requestPanel = new JPanel(new FlowLayout());
        requestButton = new JButton("Send Request");
        requestButton.addActionListener(this);
        requestPanel.add(requestButton);
        bottomPanel.add(requestPanel);
        
        JPanel responsePanel = new JPanel(new FlowLayout());
        acceptButton = new JButton("Accept Request");
        acceptButton.addActionListener(this);
        responsePanel.add(acceptButton);
        bottomPanel.add(responsePanel);
        declineButton = new JButton("Decline Request");
        declineButton.addActionListener(this);
        responsePanel.add(declineButton);
        
        JPanel partnersPanel = new JPanel(new FlowLayout());
        partnersButton = new JButton("View Study Partners");
        partnersButton.addActionListener(this);
        partnersPanel.add(partnersButton);
        bottomPanel.add(partnersPanel);
        
        JPanel demoPanel = new JPanel(new FlowLayout());//demo students
        demoButton = new JButton("Add Demo Students");
        demoButton.addActionListener(this);
        demoPanel.add(demoButton);
        bottomPanel.add(demoPanel);
        
        loadStudents();
        setVisible(true);
	}

	
	private void refreshList() {
		studentListDisplay.setListData(studentList.toArray(new Student[0]));
		setTitle("StudyUp ("+studentList.size()+" students)");
	}
	private Student findByEmail(String email) {
	    for (Student s : studentList) {
	        if (s.getEmail().equalsIgnoreCase(email)) {
	            return s;
	        }
	    }
	    return null;
	}

	private Student getSelectedStudent() {
	    Student selected = studentListDisplay.getSelectedValue();
	    if (selected == null) {
	        JOptionPane.showMessageDialog(this, "Select a student first.");
	    }
	    return selected;
	}
	
	private Student chooseIncomingRequest(Student me) {
	    if (me.getIncomingRequests().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "You have no pending requests.");
	        return null;
	    }

	    Object choice = JOptionPane.showInputDialog(this, "Choose a request:", "Incoming requests",
	            JOptionPane.PLAIN_MESSAGE, null, me.getIncomingRequests().toArray(), null);

	    return (Student) choice;
	}
	
	private void saveStudents() {
	    try (FileOutputStream fos = new FileOutputStream("students.dat");
	         ObjectOutputStream oos = new ObjectOutputStream(fos)) {

	        oos.writeObject(studentList);

	    } catch (IOException ex) {
	        ex.printStackTrace();
	    }
	}

	@SuppressWarnings("unchecked")
	private void loadStudents() {
	    File file = new File("students.dat");
	    if (!file.exists()) {
	        return;
	    }

	    try (FileInputStream fis = new FileInputStream(file);
	         ObjectInputStream ois = new ObjectInputStream(fis)) {

	        studentList = (ArrayList<Student>) ois.readObject();
	        refreshList();

	    } catch (IOException | ClassNotFoundException ex) {
	        ex.printStackTrace();
	    }
	}
	
	private void addDemoStudents() {//student demo
	    String[][] demo = {
	        {"Katie Hackett", "KatieH@gmail.com", "Computer Engineering"},
	        {"James Conaty", "JamesC@hotmail.com", "Software Development"},
	        {"Cameron McPhilips", "CMcPhilips@gmail.com", "Computer Engineering"},
	        {"Francis Balmer", "FBalmer@gmail.com", "Electronic Engineering"}
	    };

	    for (String[] d : demo) {
	        if (findByEmail(d[1]) == null) {
	            Student s = new Student(d[0], d[1], d[2]);
	            s.addModule("MATHS");
	            s.addSlot(new TimeSlot("Monday", 10, 12));
	            s.addSlot(new TimeSlot("Wednesday", 16, 19));
	            s.addSlot(new TimeSlot("Sunday", 11, 14));
	            studentList.add(s);
	        }
	    }

	    refreshList();
	    saveStudents();
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
	    if (e.getSource() == createButton) {
	        String name = nameField.getText().trim();
	        String email = emailField.getText().trim();
	        String course = courseField.getText().trim();
	        
	        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Fill out all details please.");
	            return;
	        }
	        if (findByEmail(email) != null) {
	            JOptionPane.showMessageDialog(this, "An account with that email already exists.");
	            return;
	        }

	        Student student = new Student(name, email, course);
	        studentList.add(student);
	        refreshList();
	        saveStudents();//saving

	        nameField.setText("");
	        emailField.setText("");
	        courseField.setText("");
	    }if (e.getSource() == viewButton) {
	        Student selected = getSelectedStudent();
	        if (selected == null) {
	            return;
	        }
	        profileArea.setText(selected.getProfileText());
	    }if  (e.getSource() == addModuleButton) {
	        Student selected = getSelectedStudent();
	        if (selected == null) {
	            return;
	        }

	        String module = moduleField.getText().trim().toUpperCase();
	        if (module.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Enter a module code.");
	            return;
	        }
	        if (selected.getModules().contains(module)) {
	            JOptionPane.showMessageDialog(this, "That module is already added.");
	            return;
	        }

	        selected.addModule(module);
	        moduleField.setText("");
	        profileArea.setText(selected.getProfileText());
	        saveStudents();//saving
	        
	    }if (e.getSource() == removeModuleButton) {
	        Student selected = getSelectedStudent();
	        if (selected == null) {
	            return;
	        }

	        String module = moduleField.getText().trim().toUpperCase();
	        if (selected.removeModule(module)) {
	            moduleField.setText("");
	            profileArea.setText(selected.getProfileText());
	            saveStudents();//saving
	        } else {
	            JOptionPane.showMessageDialog(this, "That student doesn't have that module.");
	        }
	    }if (e.getSource()==addSlotButton) {
	    	Student selected = getSelectedStudent();
	    	if (selected == null) {
	    		return;
	    	}
	    	String day = dayField.getText().trim();
	    	try {
	    		 int start = Integer.parseInt(startField.getText().trim());
	    	        int end = Integer.parseInt(endField.getText().trim());

	    	        if (day.isEmpty()) {
	    	            JOptionPane.showMessageDialog(this, "Enter a day.");
	    	        } else if (start < 0 || end > 23) {
	    	            JOptionPane.showMessageDialog(this, "Hours must be between 0 and 23.");
	    	        } else if (end <= start) {
	    	            JOptionPane.showMessageDialog(this, "End time must be after start time.");
	    	        } else {
	    	            selected.addSlot(new TimeSlot(day, start, end));
	    	            dayField.setText("");
	    	            startField.setText("");
	    	            endField.setText("");
	    	            profileArea.setText(selected.getProfileText());
	    	            saveStudents();//saving
	    	        }
	    	    } catch (NumberFormatException ex) {
	    	        JOptionPane.showMessageDialog(this, "Enter the hours as whole numbers.");
	    	    }
	    }if(e.getSource()== findButton) {
	    	Student me = getSelectedStudent();
	    	if(me == null) {
	    		return;
	    	}
	    	
	        String module = searchField.getText().trim().toUpperCase();
	        if (module.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Enter a module code to search for.");
	            return;
	        }
	        if(!me.hasModule(module)) {
	        	JOptionPane.showMessageDialog(this, "That isn't one of your modules");
	        	return;
	        }

	        String results = "Students taking " + module + ":";
	        boolean foundAny = false;

	        for (Student s : studentList) {
	            if (s != me && s.hasModule(module)) {
	                results += "\n  " + s;
	                foundAny = true;
	            }
	        }

	        if (!foundAny) {
	            results += "\n  (none found)";
	        }
	        profileArea.setText(results);
	    }if(e.getSource()== rankButton){
	    	Student me = getSelectedStudent();
	        if (me == null) {
	            return;
	        }

	        ArrayList<Match> matches = new ArrayList<>();
	        for (Student s : studentList) {
	            if (s != me) {
	                int shared = me.countSharedModules(s);
	                if (shared > 0) {
	                    matches.add(new Match(s, shared, me.countOverlappingSlots(s)));
	                }
	            }
	        }

	        //bubble sorting kind of a mess basically just straight from geeksforgeeks
	        for (int i = 0; i < matches.size() - 1; i++) {
	            for (int j = 0; j < matches.size() - 1 - i; j++) {
	                if (matches.get(j + 1).isBetterThan(matches.get(j))) {
	                    Match temp = matches.get(j);
	                    matches.set(j, matches.get(j + 1));
	                    matches.set(j + 1, temp);
	                }
	            }
	        }

	        String results = "Best matches for " + me.getName() + ":";
	        if (matches.isEmpty()) {
	            results += "\n  (no matches yet)";
	        }
	        for (Match m : matches) {
	            results += "\n  " + m;
	        }
	        profileArea.setText(results);
	    
	    }if (e.getSource() == requestButton) {
	        Student me = getSelectedStudent();
	        if (me == null) {
	            return;
	        }

	        String email = JOptionPane.showInputDialog(this, "Enter the email of the student to connect with:");
	        if (email == null || email.trim().isEmpty()) {
	            return;
	        }

	        Student target = findByEmail(email.trim());
	        if (target == null) {
	            JOptionPane.showMessageDialog(this, "No student found with that email.");
	            return;
	        }
	        if (target == me) {
	            JOptionPane.showMessageDialog(this, "You can't send a request to yourself.");
	            return;
	        }
	        if (me.countSharedModules(target) == 0) {
	            JOptionPane.showMessageDialog(this, "That student isn't one of your matches (no shared modules).");
	            return;
	        }
	        if (me.hasSentRequestTo(target)) {
	            JOptionPane.showMessageDialog(this, "You've already sent a request to that student.");
	            return;
	        }
	        if (me.isConnectedTo(target)) {
	            JOptionPane.showMessageDialog(this, "You're already connected with that student.");
	            return;
	        }

	        me.sendRequestTo(target);
	        saveStudents();//saving
	        JOptionPane.showMessageDialog(this, "Request sent to " + target.getName() + ".");
	        
	    }if (e.getSource() == acceptButton) {
	        Student me = getSelectedStudent();
	        if (me == null) {
	            return;
	        }

	        Student from = chooseIncomingRequest(me);
	        if (from == null) {
	            return;
	        }

	        me.acceptRequestFrom(from);
	        saveStudents();//saving
	        JOptionPane.showMessageDialog(this, "You are now connected with " + from.getName() + ".");
	        profileArea.setText(me.getProfileText());
	        
	    }if (e.getSource() == declineButton) {
	        Student me = getSelectedStudent();
	        if (me == null) {
	            return;
	        }

	        Student from = chooseIncomingRequest(me);
	        if (from == null) {
	            return;
	        }

	        me.declineRequestFrom(from);
	        saveStudents();//saving
	        JOptionPane.showMessageDialog(this, "Request from " + from.getName() + " declined.");
	        profileArea.setText(me.getProfileText());
	    }
	    
	    if (e.getSource() == partnersButton) {
	        Student me = getSelectedStudent();
	        if (me == null) {
	            return;
	        }
	        profileArea.setText(me.getStudyPartnersText());
	    }if (e.getSource() == demoButton) {
	        addDemoStudents();
	    }//next if from here
	    		
	    	}
	    	
	public static void main (String[] args) {
		new StudyUpGUI();
	}
}

