package org.example.helloworld.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.example.helloworld.viewmodel.BookkeepingVM;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "account_book")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Bookkeeping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="type")
    private Integer type;

    @Column(name="book_date")
    private LocalDate bookDate;

    @Column(name="category")
    private String category;

    @Column(name="price")
    private BigDecimal price;

    @Column(name="remark")
    private String remark;

    @Column(name="year")
    private Integer year;

    @Column(name="month")
    private Integer month;

    @Column(name="add_time")
    private LocalDateTime addTime=LocalDateTime.now();

    @Column(name="update_time")
    private LocalDateTime updateTime=LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Bookkeeping(BookkeepingVM bookkeepingVM){

        this.type=bookkeepingVM.getType();
        this.price=bookkeepingVM.getPrice();
        //this.id=bookkeepingVM.getId();
        this.bookDate=bookkeepingVM.getBookDate();
        this.category=bookkeepingVM.getCategory();
        this.remark=bookkeepingVM.getRemark();
        this.year=bookkeepingVM.getYear();
        this.month=bookkeepingVM.getMonth();

    }


}
