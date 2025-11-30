package org.example.helloworld.Service;

import com.alibaba.fastjson2.JSONObject;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import org.example.helloworld.dao.BookRepository;
import org.example.helloworld.dao.UserRepository;
import org.example.helloworld.dto.BookkeepingDto;
import org.example.helloworld.model.Bookkeeping;
import org.example.helloworld.model.ResponseModel;
import org.example.helloworld.model.User;
import org.example.helloworld.query.BookkeepingQuery;
import org.example.helloworld.util.JWTUtil;
import org.example.helloworld.viewmodel.BookkeepingVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class BookkeepingServiceImpl implements BookkeepingService {

    @Autowired
    private  BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;
    @Override
    public String addbook(BookkeepingVM bookkeepingVM, HttpServletRequest request) {
        // 1. 验证身份令牌
        String userAccount;
        try {
            // 直接获取 token 字符串（假设不带 "Bearer " 前缀）
            String token = request.getHeader("Authorization");

            if (token == null || token.isEmpty()) {
                return JSONObject.toJSONString(new ResponseModel(-9, "缺少有效的身份令牌", null));
            }


            userAccount = JWTUtil.getUsernameFromToken(token);
            System.out.println("userAccount: " + userAccount);

        } catch (Exception e) {
            e.printStackTrace();
            return JSONObject.toJSONString(new ResponseModel(-9, "token已失效，请重新登录", null));
        }

        User userbyId=userRepository.getUserByAccount(userAccount);
        if (userbyId == null){
            return JSONObject.toJSONString(new ResponseModel(-9,"token已失效，请重新登录",null));
        }

        if(bookkeepingVM.getType()==null){
            return JSONObject.toJSONString(new ResponseModel(-1,"记录类型未传，请补充",null));
        }

        if(bookkeepingVM.getPrice()==null){
            return JSONObject.toJSONString(new ResponseModel(-1,"记账金额未传，请补充",null));
        }

        if(bookkeepingVM.getCategory()==null){
            return JSONObject.toJSONString(new ResponseModel(-1,"记账类目未传，请补充",null));
        }

        if(bookkeepingVM.getBookDate()==null){
            return JSONObject.toJSONString(new ResponseModel(-1,"记账日期未传，请补充",null));
        }
        Bookkeeping save=new Bookkeeping(bookkeepingVM);
        save.setUser(userbyId);
        //修改用户表中记账册数booknum
        if(userbyId.getBooknum()==null){
            userbyId.setBooknum(1);
        }else{
            userbyId.setBooknum(userbyId.getBooknum()+1);
        }
        bookRepository.save(save);


        return JSONObject.toJSONString(new ResponseModel(1,"记账数据添加成功",new BookkeepingDto(save)));



    }

    /**
     * 记账数据删除
     * @return JSON字符串
     */
    @Override
    public String deletebook(int id, HttpServletRequest request) {
        // 1. 验证身份令牌
        String userAccount;
        try {
            // 直接获取 token 字符串（假设不带 "Bearer " 前缀）
            String token = request.getHeader("Authorization");

            if (token == null || token.isEmpty()) {
                return JSONObject.toJSONString(new ResponseModel(-9, "缺少有效的身份令牌", null));
            }


            userAccount = JWTUtil.getUsernameFromToken(token);
            System.out.println("userAccount: " + userAccount);

        } catch (Exception e) {
            e.printStackTrace();
            return JSONObject.toJSONString(new ResponseModel(-9, "token已失效，请重新登录", null));
        }
        User userbyId=userRepository.getUserByAccount(userAccount);
        if (userbyId == null){
            return JSONObject.toJSONString(new ResponseModel(-9,"token已失效，请重新登录",null));
        }
        //2.带删除的id是否存在数据库中
        Bookkeeping bookkeepingById = bookRepository.getBookkeepingById(id);
        if(bookkeepingById==null){
            return JSONObject.toJSONString(new ResponseModel(-1, "待删除的数据不存在，请检查", null));
        }

        bookRepository.delete(bookkeepingById);
        return JSONObject.toJSONString(new ResponseModel(1,"删除id"+id+"记账数据成功",null));
    }

    @Override
    public String getbookByYearAndMonth(HttpServletRequest request, BookkeepingQuery bookkeepingQuery) {
        // 1. 验证身份令牌
        String userAccount;
        try {
            // 直接获取 token 字符串（假设不带 "Bearer " 前缀）
            String token = request.getHeader("Authorization");

            if (token == null || token.isEmpty()) {
                return JSONObject.toJSONString(new ResponseModel(-9, "缺少有效的身份令牌", null));
            }


            userAccount = JWTUtil.getUsernameFromToken(token);
            System.out.println("userAccount: " + userAccount);

        } catch (Exception e) {
            e.printStackTrace();
            return JSONObject.toJSONString(new ResponseModel(-9, "token已失效，请重新登录", null));
        }
        User userbyId=userRepository.getUserByAccount(userAccount);
        if (userbyId == null){
            return JSONObject.toJSONString(new ResponseModel(-9,"token已失效，请重新登录",null));
        }

        //year是否为null
        if (bookkeepingQuery.getYear() == null){
            return JSONObject.toJSONString(new ResponseModel(-1,"请输入year",null));
        }
        //month是否为null
        if (bookkeepingQuery.getMonth() == null){
            return JSONObject.toJSONString(new ResponseModel(-1,"请输入month",null));
        }
        int userid=userbyId.getId();
        List<BookkeepingDto> bookkeepingDtoList = bookRepository.getBookkeepingByUserIdAndYearAndMonth(userid,bookkeepingQuery.getYear(),bookkeepingQuery.getMonth()).stream().map(x ->new BookkeepingDto(x)).collect(Collectors.toList());

        return JSONObject.toJSONString(new ResponseModel(1,"查询成功",bookkeepingDtoList));
    }

    @Override
    public String updateBookkeeping(int id, BookkeepingVM bookkeepingVM, HttpServletRequest request) {
        // 1. 验证身份令牌
        String userAccount;
        try {
            // 直接获取 token 字符串（假设不带 "Bearer " 前缀）
            String token = request.getHeader("Authorization");

            if (token == null || token.isEmpty()) {
                return JSONObject.toJSONString(new ResponseModel(-9, "缺少有效的身份令牌", null));
            }


            userAccount = JWTUtil.getUsernameFromToken(token);
            System.out.println("userAccount: " + userAccount);

        } catch (Exception e) {
            e.printStackTrace();
            return JSONObject.toJSONString(new ResponseModel(-9, "token已失效，请重新登录", null));
        }
        User userbyId=userRepository.getUserByAccount(userAccount);
        if (userbyId == null){
            return JSONObject.toJSONString(new ResponseModel(-9,"token已失效，请重新登录",null));
        }
        //2.查看待修改的记账数据是否存在
        Bookkeeping bookkeepingById= bookRepository.getBookkeepingById(id);
        if(bookkeepingById==null){
            return JSONObject.toJSONString(new ResponseModel(-1,"待修改的记账数据不存在，请检查",null));
        }

        //3.按照修改数据是否存在以及是否与数据库中的数据一致
        boolean isEdit=false;
        if(bookkeepingVM.getType()!=null&& !Objects.equals(bookkeepingVM.getType(),bookkeepingById.getType())){
            bookkeepingById.setType(bookkeepingVM.getType());
            isEdit=true;
        }

        if(bookkeepingVM.getCategory()!=null&& !Objects.equals(bookkeepingVM.getCategory(),bookkeepingById.getCategory())){
            bookkeepingById.setCategory(bookkeepingVM.getCategory());
            isEdit=true;
        }

        if(bookkeepingVM.getPrice()!=null&& !Objects.equals(bookkeepingVM.getPrice(),bookkeepingById.getPrice())){
            bookkeepingById.setPrice(bookkeepingVM.getPrice());
            isEdit=true;
        }

        if(bookkeepingVM.getRemark()!=null&& !Objects.equals(bookkeepingVM.getRemark(),bookkeepingById.getRemark())){
            bookkeepingById.setRemark(bookkeepingVM.getRemark());
            isEdit=true;
        }

        if(bookkeepingVM.getMonth()!=null&& !Objects.equals(bookkeepingVM.getMonth(),bookkeepingById.getMonth())){
            bookkeepingById.setMonth(bookkeepingVM.getMonth());
            isEdit=true;
        }

        if(bookkeepingVM.getYear()!=null&& !Objects.equals(bookkeepingVM.getYear(),bookkeepingById.getYear())){
            bookkeepingById.setYear(bookkeepingVM.getYear());
            isEdit=true;
        }

        if(bookkeepingVM.getBookDate()!=null&& !Objects.equals(bookkeepingVM.getBookDate(),bookkeepingById.getBookDate())){
            bookkeepingById.setBookDate(bookkeepingVM.getBookDate());
            isEdit=true;
        }

        //4.更新一下记账数据时间
        if(isEdit){
            bookkeepingById.setUpdateTime(LocalDateTime.now());
            //5.将修改后的记账数据存储到数据库中
            Bookkeeping save= bookRepository.save(bookkeepingById);
            return JSONObject.toJSONString(new ResponseModel(1,"记账数据更新成功",new BookkeepingDto(save)));
        }else {
            return JSONObject.toJSONString(new ResponseModel(1,"无新数据产生，不进行更新操作",null));
        }


    }
}
