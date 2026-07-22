package day13;

import java.util.Scanner;

class Session {
    String topic;
    String duration;
    String trainer;
    String room;

    
    public Session(String topic, String duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    
    public Session(String topic, String duration) {
        this(topic, duration, "Not Assigned", "Not Assigned");
    }

 
    public Session(String topic) {
        this(topic, "1 hour", "Not Assigned", "Not Assigned");
    }

    public void displayDetails() {
        System.out.println("SESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration);
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}

public class TrainerSessionPlanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Create session with:");
        System.out.print("Topic: ");
        String topic = scanner.nextLine();

        System.out.print("Duration: ");
        String duration = scanner.nextLine();

        System.out.print("Trainer: ");
        String trainer = scanner.nextLine();

        System.out.print("Room: ");
        String room = scanner.nextLine();

        
        Session session = new Session(topic, duration, trainer, room);
        
        System.out.println();
        session.displayDetails();
        
        scanner.close();
    }
}