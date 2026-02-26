/* Joshua Burpee
 * CS-320
 * Project One
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactTest {

	// Test constructor
	@Test
	void testContact() {
		var NewContact = new Contact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		assertTrue(NewContact.getId().equals("1234"));
		assertTrue(NewContact.getFirstName().equals("John"));
		assertTrue(NewContact.getLastName().equals("Doe"));
		assertTrue(NewContact.getPhone().equals("1234567890"));
		assertTrue(NewContact.getAddress().equals("1234 Abc St., A City, AZ 11111"));
	}
	
	// Test FirstName mutator
	@Test
	void testSetFirstName() {
		var NewContact = new Contact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		NewContact.setFirstName("Jane");
		assertTrue(NewContact.getFirstName().equals("Jane"));
	}
	
	// Test LastName mutator
	@Test
	void testSetLastName() {
		var NewContact = new Contact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		NewContact.setLastName("Deer");
		assertTrue(NewContact.getLastName().equals("Deer"));
	}
	
	// Test Phone mutator
	@Test
	void testSetPhone() {
		var NewContact = new Contact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		NewContact.setPhone("0123456789");
		assertTrue(NewContact.getPhone().equals("0123456789"));
	}
	
	// Test Address mutator
	@Test
	void testSetAddress() {
		var NewContact = new Contact("1234", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		NewContact.setAddress("4321 Xyz Rd., B City, NY 11111");
		assertTrue(NewContact.getAddress().equals("4321 Xyz Rd., B City, NY 11111"));
	}
	
	// Test for Id length greater than 10 condition
	@Test
	void testContactIdTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for Id is null condition
	@Test
	void testContactIdIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "John", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		});		
	}
	
	// Test for FirstName length greater than 10 condition
	@Test
	void testFirstNameTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "Johnjoejack", "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for FirstName is null condition
	@Test
	void testFirstNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", null, "Doe", "1234567890", "1234 Abc St., A City, AZ 11111");
		});		
	}
	
	// Test for LastName length greater than 10 condition
	@Test
	void testLastNameTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doedeerdear", "1234567890", "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for LastName is null condition
	@Test
	void testLastNameIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", null, "1234567890", "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for Phone length greater than 10 condition
	@Test
	void testPhoneTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doe", "12345678901", "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for Phone length less than 10 condition
	@Test
	void testPhoneTooShort() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doe", "123456789", "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for Phone is null condition
	@Test
	void testPhoneNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doe", null, "1234 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for Phone having non-numeric characters
	@Test
	void testPhoneNotNumeric() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doe", "123abc7890", "1234 Abc St., A City, AZ 11111");
		});		
	}
	
	// Test for Address length greater than 30 condition
	@Test
	void testAddressTooLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doe", "1234567890", "12345 Abc St., A City, AZ 11111");
		});	
	}
	
	// Test for Address is null condition
	@Test
	void testAddressIsNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("1234", "John", "Doe", "1234567890", null);
		});	
	}
}
