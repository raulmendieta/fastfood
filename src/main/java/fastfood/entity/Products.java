package fastfood.entity;

import lombok.*;
import javax.persistence.*;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name ="tbl_products")
public class Products implements Serializable {

    private static final long SerialVersionUID = 1L;
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", columnDefinition = "varchar(50)")
    private String name;

    @Column(name = "stock", columnDefinition = "Integer")
    private Integer stock;

    @Column(name = "status", columnDefinition = "smallInt")
    private Short status=1;



}
