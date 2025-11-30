package org.example.helloworld.viewmodel;

import lombok.Data;
import org.example.helloworld.model.User;

import java.math.BigDecimal;
import java.time.*;
@Data
public class BookkeepingVM {
//    private int id;

    private Integer type;   //记账类型

    private LocalDate bookDate; //记账日期

    private String category;    //记账类目

    private BigDecimal price;   //记账金额

    private String remark;  //记账备注


    private Integer year;   //记账年份信息，用于按年份筛选

    private Integer month;  //记账月份信息，用于按月筛选


}
