package ss11_btvn3;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChatApplication {
    private List<Message> messages = new ArrayList<>();

    public void sendMessage(String sender, String content) {
        Message message = new Message(sender, content);
        messages.add(message);
    }

    public void displayMessages() {
        System.out.println("Lịch sử chat:");
        for (Message message : messages) {
            System.out.println(message);
        }
    }

    public void filterMessagesBySender(String sender) {
        List<Message> filteredMessages = messages.stream()
                .filter(msg -> msg.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        System.out.println("Tin nhắn từ " + sender + ":");
        filteredMessages.forEach(System.out::println);
    }

    public void filterMessagesByDate(LocalDate date) {
        List<Message> filteredMessages = messages.stream()
                .filter(msg -> msg.getTimestamp().toLocalDate().equals(date))
                .collect(Collectors.toList());

        System.out.println("Tin nhan trong ngay " + date + ":");
        filteredMessages.forEach(System.out::println);
    }
}