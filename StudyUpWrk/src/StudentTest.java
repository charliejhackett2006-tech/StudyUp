import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}