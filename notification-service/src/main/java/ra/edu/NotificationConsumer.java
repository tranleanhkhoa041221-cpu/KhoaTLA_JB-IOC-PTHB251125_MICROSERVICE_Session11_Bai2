package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "medicine-stock-events", groupId = "notification-group")
    public void consumeOrderEvent(String message) {
            // Parse JSON string -> OrderEvent object
            PharmacyEvent event = objectMapper.readValue(message, PharmacyEvent.class);

            log.info("📥 Notification received for OrderEvent: {}", event);

            // In ra log thông báo gửi hóa đơn
            log.info("📧 Hóa đơn cho đơn hàng [{}] đã được gửi tới khách hàng [{}]",
                    event.getOrderId(), event.getCustomerEmail());

            // Nếu muốn nâng cấp: gọi service gửi email thực sự
            // emailService.sendInvoice(event);

    }
}
