package be.ipeters.sdjpalikespringdatarest.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Beer {
    
//    @Id
//    @UuidGenerator
//    @Column(name = "id", columnDefinition = "varchar(36)")
//    private UUID id;
@Id
@GeneratedValue(generator = "UUID")
@GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
//@Type(type="org.hibernate.type.UUIDCharType")
@Column(length = 36, columnDefinition = "varchar", updatable = false, nullable = false)
private UUID id;
    @Version
    private Long version;
    
    @Column(name = "beer_name")
    private String beerName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "beer_style")
    private BeerStyle beerStyle;
    
    @Column(name = "upc")
    private String upc;
    
    @Column(name = "quantity_on_hand")
    private Integer quantityOnHand;
    
    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;
    
    @CreationTimestamp
    @Column(name = "created_date", updatable = false)
    private Timestamp createdDate;
    
    @UpdateTimestamp
    @Column(name = "last_modified_date")
    private Timestamp lastModifiedDate;
    
    public Beer(String beerName, BeerStyle beerStyle, String upc, Integer quantityOnHand, BigDecimal price) {
        this.beerName = beerName;
        this.beerStyle = beerStyle;
        this.upc = upc;
        this.quantityOnHand = quantityOnHand;
        this.price = price;
    }
}