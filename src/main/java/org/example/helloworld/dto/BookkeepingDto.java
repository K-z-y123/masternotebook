package org.example.helloworld.dto;

import lombok.Data;
import org.example.helloworld.model.Bookkeeping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookkeepingDto {

    private Integer id;


    private Integer type;


    private LocalDate bookDate;


    private String category;


    private BigDecimal price;


    private String remark;


    private Integer year;


    private Integer month;


    private LocalDateTime updateTime;

    private Userdto user;//记录数据所属的用户信息

    public BookkeepingDto(Bookkeeping bookkeeping){
        this.id=bookkeeping.getId();
        this.type=bookkeeping.getType();
        this.bookDate=bookkeeping.getBookDate();
        this.category=bookkeeping.getCategory();
        this.price=bookkeeping.getPrice();
        this.remark=bookkeeping.getRemark();
        this.year=bookkeeping.getYear();
        this.month=bookkeeping.getMonth();
        this.updateTime=bookkeeping.getUpdateTime();
        this.user=new Userdto(bookkeeping.getUser());
    }
}
