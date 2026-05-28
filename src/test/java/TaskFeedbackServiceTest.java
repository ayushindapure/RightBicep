import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskFeedbackServiceTest {

    @Test
    void testGetTaskFeedback_ValidInput_ReturnsCorrectData() {
        TaskFeedbackService service = new TaskFeedbackService();
        TaskFeedback result = service.getTaskFeedback("S123", "TASK01");
        
        // INTENTIONALLY BROKEN: changed "approved" to "rejected" to cause test failure
        assertEquals("rejected", result.getFeedbackStatus());
        assertEquals(1, result.getChatMessages().size());
        assertEquals("tutor", result.getChatMessages().get(0).getSender());
        assertEquals("Great work, keep it up!", result.getChatMessages().get(0).getMessage());
    }

    @Test
    void testGetTaskFeedback_InvalidStudent_ThrowsTaskNotSubmittedException() {
        TaskFeedbackService service = new TaskFeedbackService();
        assertThrows(TaskNotSubmittedException.class, () -> {
            service.getTaskFeedback("X999", "TASK01");
        });
    }

    @Test
    void testGetTaskFeedback_InvalidTask_ThrowsInvalidTaskException() {
        TaskFeedbackService service = new TaskFeedbackService();
        assertThrows(InvalidTaskException.class, () -> {
            service.getTaskFeedback("S123", "TASK99");
        });
    }
}