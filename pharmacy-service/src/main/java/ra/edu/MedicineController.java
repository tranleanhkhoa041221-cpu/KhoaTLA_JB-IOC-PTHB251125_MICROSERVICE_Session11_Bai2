package ra.edu;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    @GetMapping("/{id}")
    public Medicine getMedicine(@PathVariable Long id) {
        return medicineService.getMedicineById(id);
    }

    @PutMapping("/{id}")
    public Medicine updateMedicine(@PathVariable Long id, @RequestBody Medicine medicine) {
        medicine.setId(id);
        return medicineService.updateMedicine(medicine);
    }

    @PutMapping("/sell/{id}")
    public void sellMedicine(@PathVariable Long id) {
        Thread thread1 = new Thread(() -> {
            String rsBuy = medicineService.sellMedicine(id);
            System.out.println("Người dùng 1 : " + rsBuy);
        });

        Thread thread2 = new Thread(() -> {
            String rsBuy = medicineService.sellMedicine(id);
            System.out.println("Người dùng 2 : " + rsBuy);
        });

        thread1.start();
        thread2.start();
    }
}
