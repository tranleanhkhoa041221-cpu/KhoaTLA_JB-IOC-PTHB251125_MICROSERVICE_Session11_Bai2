package ra.edu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicineService {

    private final MedicineRepository medicineRepository;
    private final RedissonClient redissonClient;

    @Cacheable(value = "medicines", key = "#id")
    public Medicine getMedicineById(Long id) {
        // Lần đầu sẽ query DB, lần sau lấy từ Redis
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));
    }

    @CacheEvict(value = "medicines", key = "#medicine.id")
    public Medicine updateMedicine(Medicine medicine) {
        System.out.println("💾 Updating medicine price for ID: " + medicine.getId());
        return medicineRepository.save(medicine);
    }

    public String sellMedicine(Long id) {
        String lockKey = "lock:medicine:" + id;
        RLock lock = redissonClient.getLock(lockKey);

        boolean isLocked = false;
        try {
            // Thử lấy lock trong 3 giây, giữ lock 5 giây
            isLocked = lock.tryLock(3, 5, TimeUnit.SECONDS);
            if (isLocked) {
                Medicine medicine = medicineRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy thuốc!"));

                if (medicine.getQuantity() > 0) {
                    medicine.setQuantity(medicine.getQuantity() - 1);
                    medicineRepository.save(medicine);
                    log.info("Thanh toán thành công thuốc: {}", medicine.getMedicineName());
                    return "Thanh toán thành công thuốc: " + medicine.getMedicineName();
                } else {
                    log.info("Sản phẩm đã hết hàng!");
                    return "Sản phẩm đã hết hàng!";
                }
            } else {
                return "Không thể lấy lock, vui lòng thử lại!";
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Lỗi khi lấy lock!";
        } finally {
            if (isLocked) {
                lock.unlock();
            }
        }
    }
}
