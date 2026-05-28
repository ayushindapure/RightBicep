import java.util.*;

public class TaskFeedbackService {
    private Map<String, Map<String, TaskFeedback>> dataStore;

    public TaskFeedbackService() {
        dataStore = new HashMap<>();
        Map<String, TaskFeedback> studentTasks = new HashMap<>();
        List<ChatMessage> chats = Arrays.asList(
            new ChatMessage("tutor", "Great work, keep it up!", "2025-03-01T10:00:00")
        );
        TaskFeedback feedback = new TaskFeedback("approved", chats);
        studentTasks.put("TASK01", feedback);
        dataStore.put("S123", studentTasks);
    }

    public TaskFeedback getTaskFeedback(String studentId, String taskId) {
        if (!dataStore.containsKey(studentId)) {
            throw new TaskNotSubmittedException("Student " + studentId + " has not submitted any tasks");
        }
        Map<String, TaskFeedback> studentTasks = dataStore.get(studentId);
        if (!studentTasks.containsKey(taskId)) {
            throw new InvalidTaskException("Task " + taskId + " is invalid for student " + studentId);
        }
        return studentTasks.get(taskId);
    }
}