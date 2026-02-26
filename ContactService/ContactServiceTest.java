/* Joshua Burpee
 * CS-320
 * Project One
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
	
	// Test the addContact method
	@Test
	void testAddContact() {
		var NewContactService = new ContactService();
		NewContactService.addContact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		var NewContact = NewContactService.getMap().get("1234");
		// Validate data
		assertTrue(NewContact.getId().equals("1234"));
		assertTrue(NewContact.getFirstName().equals("John"));
		assertTrue(NewContact.getLastName().equals("Doe"));
		assertTrue(NewContact.getPhone().equals("1234567890"));
		assertTrue(NewContact.getAddress().equals("1234 Abc St., A City, AZ 11111"));
	}

	// Test for non-unique ID
	@Test
	void testIdNotUnique() {
		var NewContactService = new ContactService();
		NewContactService.addContact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");  // Add a Contact object with ID = 1234
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			NewContactService.addContact("1234", "Jane", "Doe", "0987654321", "4321 Cba Rd., A City, AZ 11111");  // Attempt to add a contact with same ID
		});
	}
	
	// Test the updateContact method
	@Test
	void testUpdateContact() {
		var NewContactService = new ContactService();
		// Add Contact object having ID = 1234
		NewContactService.addContact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		// Update Contact object having ID = 1234 with different data
		NewContactService.updateContact("1234", "Jane", "Smith", "0987654321", "4321 Cba Rd., A City, NY 12345");
		var NewContact = NewContactService.getMap().get("1234");
		// Validate update
		assertTrue(NewContact.getId().equals("1234"));
		assertTrue(NewContact.getFirstName().equals("Jane"));
		assertTrue(NewContact.getLastName().equals("Smith"));
		assertTrue(NewContact.getPhone().equals("0987654321"));
		assertTrue(NewContact.getAddress().equals("4321 Cba Rd., A City, NY 12345"));
	}
	
	// Test the deleteContact method
	@Test
	void testDeleteContact() {
		var NewContactService = new ContactService();
		NewContactService.addContact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		NewContactService.deleteContact("1234");
		// Validate deletion of Contact object associated with ID = 1234
		assertNull(NewContactService.getMap().get("1234"));
	}
}
