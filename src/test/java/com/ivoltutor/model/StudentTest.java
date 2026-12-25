import com.ivoltutor.model.Student;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest{
    @Test
    void shouldCreateValidStudent() {
        Student student = new Student(
                1, "Alex", "Smith", "alex@gmail.com", BigDecimal.valueOf(25)
        );

        assertEquals(1, student.getId());
        assertEquals("Alex", student.getFirstName());
        assertEquals("Smith", student.getLastName());
        assertEquals("alex@gmail.com", student.getEmail());
        assertEquals(BigDecimal.valueOf(25), student.getHourlyRate());
        assertTrue(student.isActive());
    }

    @Test
    void shouldRejectInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Student(
                    -1, "Alex", "Smith", "alex@gmail.com", BigDecimal.valueOf(25)
            );
        });
    }

    @Test
    void shouldRejectBlankFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Student(
                    1, "Alex", "", "alex@gmail.com", BigDecimal.valueOf(25)
            );
        });
    }

    @Test
    void shouldRejectEmailWithoutSymbolAt() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Student(
                    1, "Alex", "", "alex.at.gmail.com", BigDecimal.valueOf(25)
            );
        });
    }

    @Test
    void shouldRejectNegativeHourlyRate() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Student(
                    1, "Alex", "Smith", "alex@gmail.com", BigDecimal.valueOf(-10)
            );
        });
    }
}