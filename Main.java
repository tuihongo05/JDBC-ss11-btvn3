package ss11_btvn3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatApplication chatApp = new ChatApplication();

        while (true) {
            System.out.println("Nhap ten gnuoi dung (hoac 'exit' de thoat): ");
            String sender = scanner.nextLine();
            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Nhap noi dung tin nhan: ");
            String content = scanner.nextLine();
            chatApp.sendMessage(sender, content);

            System.out.println("Nhap 'history' de xem lich su, hoac 'filter' de loc tin nhan theo nguoi gui, hoac 'date' de loc theo ngay:");
            String command = scanner.nextLine();

            switch (command.toLowerCase()) {
                case "history":
                    chatApp.displayMessages();
                    break;
                case "filter":
                    System.out.println("Nhap ten gnuoi gui de loc:");
                    String filterSender = scanner.nextLine();
                    chatApp.filterMessagesBySender(filterSender);
                    break;
                case "date":
                    System.out.println("Nhap ngay (dd-MM-yyyy):");
                    String dateInput = scanner.nextLine();
                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("dd-MM-yyyy");
                    LocalDate date = LocalDate.parse(dateInput, formatter);
                    chatApp.filterMessagesByDate(date);
                    break;
                default:
                    System.out.println("Lenh khong hop le.");
                    break;
            }
        }

        scanner.close();
    }
}
