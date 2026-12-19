import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

public class StudentTest {

    @Test
    void testNoPartnersShowsFriendlyMessage() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");

        // Act
        String result = alice.getStudyPartnersText();

        // Assert
        assertEquals("You have no study partners yet.", result);
    }
    @Test
    void testAcceptedPartnerShowsNameEmailAndSharedModules() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.addModule("COMP101");
        bob.addModule("COMP101");
        alice.sendRequestTo(bob);
        bob.acceptRequestFrom(alice);

        // Act
        String result = alice.getStudyPartnersText();

        // Assert
        assertTrue(result.contains("Bob"));
        assertTrue(result.contains("bob@mail.com"));
        assertTrue(result.contains("COMP101"));
    }

    @Test
    void testPartnerShownForBothStudents() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);
        bob.acceptRequestFrom(alice);

        // Act
        String alicesList = alice.getStudyPartnersText();
        String bobsList = bob.getStudyPartnersText();

        // Assert
        assertTrue(alicesList.contains("Bob"));
        assertTrue(bobsList.contains("Alice"));
    }

    @Test
    void testPendingRequestIsNotAPartner() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);

        // Act
        String alicesList = alice.getStudyPartnersText();
        String bobsList = bob.getStudyPartnersText();

        // Assert
        assertEquals("You have no study partners yet.", alicesList);
        assertEquals("You have no study partners yet.", bobsList);
    }

    @Test
    void testDeclinedRequestIsNotAPartner() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);
        bob.declineRequestFrom(alice);

        // Act
        String alicesList = alice.getStudyPartnersText();
        String bobsList = bob.getStudyPartnersText();

        // Assert
        assertEquals("You have no study partners yet.", alicesList);
        assertEquals("You have no study partners yet.", bobsList);
    }
    
    @Test
    void testAcceptConnectsBothStudents() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);

        // Act
        bob.acceptRequestFrom(alice);

        // Assert
        assertTrue(alice.isConnectedTo(bob));
        assertTrue(bob.isConnectedTo(alice));
    }

    @Test
    void testAcceptRemovesPendingRequest() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);

        // Act
        bob.acceptRequestFrom(alice);

        // Assert
        assertEquals(0, bob.getIncomingRequests().size());
    }

    @Test
    void testDeclineDoesNotConnect() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);

        // Act
        bob.declineRequestFrom(alice);

        // Assert
        assertFalse(alice.isConnectedTo(bob));
        assertEquals(0, bob.getIncomingRequests().size());
    }

    @Test
    void testDeclineAllowsNewRequest() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);

        // Act
        bob.declineRequestFrom(alice);

        // Assert
        assertFalse(alice.hasSentRequestTo(bob));
    }

    @Test
    void testSharedModulesCount() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.addModule("COMP101");
        alice.addModule("COMP102");
        bob.addModule("COMP101");

        // Act
        int result = alice.countSharedModules(bob);

        // Assert
        assertEquals(1, result);
    }

    @Test
    void testOverlappingSlotsCounted() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.addSlot(new TimeSlot("Monday", 10, 12));
        bob.addSlot(new TimeSlot("Monday", 11, 13));

        // Act
        int result = alice.countOverlappingSlots(bob);

        // Assert
        assertEquals(1, result);
    }

    @Test
    void testBackToBackSlotsDoNotOverlap() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.addSlot(new TimeSlot("Monday", 10, 12));
        bob.addSlot(new TimeSlot("Monday", 12, 14));

        // Act
        int result = alice.countOverlappingSlots(bob);

        // Assert
        assertEquals(0, result);
    }
    @Test
    void testFriendRequestsInBothDirections() {
        // Arrange
        Student alice = new Student("Alice", "alice@mail.com", "Computing");
        Student bob = new Student("Bob", "bob@mail.com", "Computing");
        alice.sendRequestTo(bob);
        bob.sendRequestTo(alice);

        // Act
        bob.acceptRequestFrom(alice);

        // Assert
        assertEquals(0, alice.getIncomingRequests().size());
        assertEquals(0, bob.getIncomingRequests().size());
    }
    
}