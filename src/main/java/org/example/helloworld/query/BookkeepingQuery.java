package org.example.helloworld.query;

import lombok.Data;

@Data
public class BookkeepingQuery {
    //private int id;
    private Integer year;   //记账年份信息，用于按年份筛选

    private Integer month;  //记账月份信息，用于按月筛选
}
