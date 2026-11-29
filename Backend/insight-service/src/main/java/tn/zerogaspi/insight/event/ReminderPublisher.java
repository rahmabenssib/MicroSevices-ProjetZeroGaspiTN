package tn.zerogaspi.insight.event;

/** Point d'extension : brancher ici RabbitMQ ou Kafka quand le broker sera choisi. */
public interface ReminderPublisher {

    void publish(PublishReminderDue event);
}
