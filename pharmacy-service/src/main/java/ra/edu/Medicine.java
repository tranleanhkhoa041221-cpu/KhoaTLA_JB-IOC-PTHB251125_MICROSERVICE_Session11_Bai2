package ra.edu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Medicine {

    @Id
    private Long id;
    private String medicineName;
    private int quantity;
    private double price;

}
