package protein;


		public class Donor {
		    
		    private int id;
		    private String name;
		    private String bloodType;
		    private String contactNumber;
		    private String city;

		    
		    public Donor(int id, String name, String bloodType, String contactNumber, String city) {
		        this.id = id;
		        this.name = name;
		        this.bloodType = bloodType;
		        this.contactNumber = contactNumber;
		        this.city = city;
		    }

		    
		    public int getId() { return id; }
		    public String getName() { return name; }
		    public String getBloodType() { return bloodType; }
		    public String getContactNumber() { return contactNumber; }
		    public String getCity() { return city; }

		    
		    public String toCsvString() {
		        return id + "," + name + "," + bloodType + "," + contactNumber + "," + city;
		    }

		    
		    @Override
		    public String toString() {
		        return String.format("ID: %-3d | Name: %-15s | Blood Type: %-4s | Contact: %-12s | City: %s",
		                id, name, bloodType, contactNumber, city);
		    }
		}

	
