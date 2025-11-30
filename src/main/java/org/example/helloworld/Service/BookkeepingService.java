package org.example.helloworld.Service;

import jakarta.servlet.http.HttpServletRequest;
import org.example.helloworld.query.BookkeepingQuery;
import org.example.helloworld.viewmodel.BookkeepingVM;

public interface BookkeepingService {

    String addbook(BookkeepingVM bookkeepingVM, HttpServletRequest request) ;

    /**
     * 根据记账数据id进行删除操作
     * @param id 待删除的记账数据id
     * @param request token
     * @return  响应JSON数据
     */
    String deletebook(int id, HttpServletRequest request);

    String getbookByYearAndMonth(HttpServletRequest request, BookkeepingQuery bookkeepingQuery);

    String updateBookkeeping(int id, BookkeepingVM bookkeepingVM, HttpServletRequest request);
}
