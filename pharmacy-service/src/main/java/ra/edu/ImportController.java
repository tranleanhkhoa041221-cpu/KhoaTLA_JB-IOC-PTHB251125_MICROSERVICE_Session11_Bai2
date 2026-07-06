package ra.edu;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/imports")
@RequiredArgsConstructor
public class ImportController {

    private final PharmacyPublisher publisher;

    @PostMapping
    public String importMedicine(@RequestBody PharmacyEvent event) {
        publisher.publishEvent(event);
        return "Đã gửi thông báo nhập hàng!";
    }
}
