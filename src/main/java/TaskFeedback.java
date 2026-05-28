import java.util.List;

public class TaskFeedback {
    private String feedbackStatus;
    private List<ChatMessage> chatMessages;

    public TaskFeedback(String feedbackStatus, List<ChatMessage> chatMessages) {
        this.feedbackStatus = feedbackStatus;
        this.chatMessages = chatMessages;
    }

    public String getFeedbackStatus() { return feedbackStatus; }
    public List<ChatMessage> getChatMessages() { return chatMessages; }
}