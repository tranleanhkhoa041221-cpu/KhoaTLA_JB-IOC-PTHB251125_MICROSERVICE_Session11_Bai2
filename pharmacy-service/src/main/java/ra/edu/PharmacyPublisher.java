package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class PharmacyPublisher {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public void publishEvent(PharmacyEvent event) {
        try {
            String json = objectMapper.writeValueAsString(event);
            redisTemplate.convertAndSend("pharmacy-alerts", json);
            log.info("Đã gửi thông báo nhập hàng: {}", json);
        } catch (Exception e) {
            log.error("Lỗi khi publish event", e);
        }
    }
}
