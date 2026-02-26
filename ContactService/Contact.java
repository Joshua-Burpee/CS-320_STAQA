/* Joshua Burpee
 * CS-320
 * Project One
 */

// Class that contains contact information
public class Contact {

	private String contactId;  // Stores contact's unique id
	private String contactFirstName;  // Stores contact's first name
	private String contactLastName;  // Stores contact's last name
	private String contactPhone;  // Stores contact's phone number
	private String contactAddress;  // Stores contact's address
	
	// Constructor
	public Contact(String id, String firstName, String lastName, String phone, String address) {
		// Call relevant methods to validate parameters
		identifierValidation(firstName, 10, "Invalid first name");
		identifierValidation(lastName, 10, "Invalid last name");
		identifierValidation(id, 10, "Invalid ID");
		identifierValidation(address, 30, "Invalid address");
		phoneValidation(phone); 
		// Validation complete; assign contact variables with respective parameters
		this.contactId = id;  
		this.contactFirstName = firstName;  
		this.contactLastName = lastName; 
		this.contactPhone = phone;  
		this.contactAddress = address; 
	}
	
	// Method that handles checking if each character of a string is a digit; returns true if all characters are digits
	public boolean isNumeric(String str) {
		for (char c : str.toCharArray()) {
			if (!Character.isDigit(c)) {
				return false;
			}
		}
		return true;
	}

	private void identifierValidation(String identifier, int charCount, String feedback) {
		if (identifier == null || identifier.length() > charCount) {
			throw new IllegalArgumentException(feedback);
		}
	}
	
	// Method that handles validation of phone number; throws exception if null, not exactly a length of 10, or all characters are not digits
	private void phoneValidation(String phone) {
		if (phone == null || phone.length() != 10 || !isNumeric(phone)) {
			throw new IllegalArgumentException("Invalid phone number");
		}
	}
	
	// Id accessor
	public String getId() {
		return contactId;
	}
	
	// FirstName accessor
	public String getFirstName() {
		return contactFirstName;
	}
	
	// Mutator method that also handles validating FirstName
	public void setFirstName(String contactFirstName) {
		identifierValidation(contactFirstName, 10, "Invalid first name");
		this.contactFirstName = contactFirstName;
	}
	
	// LastName accessor
	public String getLastName() {
		return contactLastName;
	}
	
	// Mutator method that also handles validating LastName
	public void setLastName(String contactLastName) {
		identifierValidation(contactLastName, 10, "Invalid last name");
		this.contactLastName = contactLastName;
	}
	
	// Phone accessor
	public String getPhone() {
		return contactPhone;
	}
	
	// Mutator method that also handles validating Phone
	public void setPhone(String contactPhone) {
		phoneValidation(contactPhone);
		this.contactPhone = contactPhone;
	}
	
	// Address accessor
	public String getAddress() {
		return contactAddress;
	}
	
	// Mutator method that also handles validating Address
	public void setAddress(String contactAddress) {
		identifierValidation(contactAddress, 30, "Invalid address");
		this.contactAddress = contactAddress;
	}
}
