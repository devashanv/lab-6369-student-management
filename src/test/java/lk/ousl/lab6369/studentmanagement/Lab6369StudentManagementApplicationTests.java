package lk.ousl.lab6369.studentmanagement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Lab6369StudentManagementApplicationTests {

    @Test
    void applicationClassIsSpringBootApplication() {
        assertTrue(Lab6369StudentManagementApplication.class
                .isAnnotationPresent(SpringBootApplication.class));
    }

}
