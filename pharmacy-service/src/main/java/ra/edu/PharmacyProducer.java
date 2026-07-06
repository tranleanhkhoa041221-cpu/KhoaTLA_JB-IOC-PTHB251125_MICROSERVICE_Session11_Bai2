package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
@Slf4j
public class PharmacyProducer {
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendOrderEvent(String orderId, String medicineId, int quantity) {
        PharmacyEvent orderEvent = new PharmacyEvent();
        orderEvent.setOrderId(orderId);
        orderEvent.setMedicineId(medicineId);
        orderEvent.setQuantity(quantity);

        log.info("Sending order event to Kafka with orderId: {}", orderId);

        // Convert object -> JSON String
        String stringData = objectMapper.writeValueAsString(orderEvent);

        // Send to topic with key = medicineId
        kafkaTemplate.send("medicine-stock-events", medicineId, stringData);

        log.info("Send event successfully !!!!");
    }
}
