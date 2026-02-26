/* Joshua Burpee
 * CS-320
 * Project One
 */

import java.util.Map;
import java.util.HashMap;

// Class that handles manipulation of Contact objects
public class ContactService {
	// Stores contact data; maps unique Id's (keys) to Contact objects
	private Map<String, Contact> contactsById = new HashMap<String, Contact>();
	
	// Method that handles adding a new Contact object to contactsById
	public void addContact(String id, String firstName, String lastName, String phone, String address) {	
		var NewContact = new Contact(id, firstName, lastName, phone, address);  // Instantiate new Contact object 
		if (contactsById.containsKey(id)) {  // Check if ID already exists; avoids overwriting values associated with a key
			throw new IllegalArgumentException("Contact ID already exists");
		}
		contactsById.put(NewContact.getId(), NewContact);  // Add Contact object to map
	}
	
	// Method that handles updating Contact object data
	public void updateContact(String id, String firstName, String lastName, String phone, String address) {
		var UpdateContact = contactsById.get(id);  // Gets the Contact object that is mapped to the id parameter
		if (UpdateContact != null) {
			UpdateContact.setFirstName(firstName);
			UpdateContact.setLastName(lastName);
			UpdateContact.setPhone(phone);
			UpdateContact.setAddress(address);
		}
	}
	
	// Method that handles removal of Contact objects from map
	public void deleteContact(String id) {
		contactsById.remove(id);
	}
	
	// Map accessor
	public Map<String, Contact> getMap() {
		return contactsById;
	}
}
