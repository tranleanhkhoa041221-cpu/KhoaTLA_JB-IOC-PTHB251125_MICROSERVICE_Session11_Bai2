package ra.edu;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {

    private final PharmacyProducer orderProducer;

    @PostMapping("/checkout")
    public ResponseEntity<String> checkout(@RequestParam String medicineId, @RequestParam int quantity) {
        String orderId = UUID.randomUUID().toString();
        orderProducer.sendOrderEvent(orderId, medicineId, quantity);
        return ResponseEntity.ok("Thanh toán thành công! Sự kiện đã được gửi tới Kafka.");
    }
}
