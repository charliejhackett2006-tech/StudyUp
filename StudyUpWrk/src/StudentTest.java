import static org.junit.jupiter.api.Assertions.assertEquals;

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
}