package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class PharmacySubscriber implements MessageListener {

    private final ObjectMapper objectMapper;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            String json = new String(message.getBody());
            PharmacyEvent event = objectMapper.readValue(json, PharmacyEvent.class);

            log.info("=== THÔNG BÁO DASHBOARD QUẢN LÝ ===");
            log.info("Type: {}", event.getType());
            log.info("Nội dung: {}", event.getMessage());
            log.info("===============================");
        } catch (Exception e) {
            log.error("Lỗi khi đọc thông báo Redis", e);
        }
    }
}
