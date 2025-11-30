package org.example.helloworld.Service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.http.HttpServletRequest;
import org.example.helloworld.dao.UserRepository;
import org.example.helloworld.dto.Userdto;
import org.example.helloworld.model.ResponseModel;
import org.example.helloworld.model.User;
import org.example.helloworld.util.JWTUtil;
import org.example.helloworld.util.MD5Util;
import org.example.helloworld.viewmodel.LoginVM;
import org.example.helloworld.viewmodel.UserVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.util.Objects;


@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;

    /**
     *
     * @param request 请求参数 用于获取token
     * @return
     */
    @Override
    public String getUserById(HttpServletRequest request) {
        //1.验证token是否有效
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
        return JSON.toJSONString(new ResponseModel(1,"查询成功",new Userdto(userbyId)));
    }

    @Override
    public String createUser(UserVM userVM) {
        //1.判断手机号是否输入
       if(StringUtils.isBlank(userVM.getAccount())) {
           return JSON.toJSONString(new ResponseModel(-1,"用户账号未传递，无法进行创建",null));
       }
        //2.判断手机号是否注册过
       User findUserByAccount= userRepository.getUserByAccount(userVM.getAccount());
       if(findUserByAccount!=null) {
           return JSON.toJSONString(new ResponseModel(-1,"账号已注册，请勿重复添加",null));
       }
        //3.判断用户昵称是否输入
        if(StringUtils.isBlank(userVM.getUsername())) {
            return JSON.toJSONString(new ResponseModel(-1,"用户昵称未创建，账号创建失败",null));
        }
        //4.判断两次输入密码是否为空
        if(StringUtils.isBlank(userVM.getPassword())||StringUtils.isBlank(userVM.getPasswordCheck())) {
            return JSON.toJSONString(new ResponseModel(-1,"输入密码为空，请输入",null));
        }

        //5.两次密码输入不一致
        if(!Objects.equals(userVM.getPassword(), userVM.getPasswordCheck())) {
            return JSON.toJSONString(new ResponseModel(-1,"两次输入的密码不一致，请检查",null));
        }

        //对密码进行 MD5 加密
        String encryptedPassword = MD5Util.md5(userVM.getPassword());
        User saveUser=new User(userVM);
        saveUser.setPassword(encryptedPassword);
        User save=userRepository.save(saveUser);
        return   JSON.toJSONString(new ResponseModel(1,"用户注册成功",new Userdto(save)));
    }

    /**
     * 用户登录
     * @param loginVM 账号密码
     * @return 响应JSON字符串
     */
    @Override
    public String login(LoginVM loginVM) {
        //1.判断账号是否输入
        if(StringUtils.isBlank(loginVM.getAccount())) {
            return JSON.toJSONString(new ResponseModel(-1,"账号未输入",null));
        }
        //2.判断密码是否输入
        if(StringUtils.isBlank(loginVM.getPassword())) {
            return JSON.toJSONString(new ResponseModel(-1,"密码未输入",null));
        }
        // 3. 查询用户是否存在
        User findUserByAccount = userRepository.getUserByAccount(loginVM.getAccount());
        if (findUserByAccount == null) {
            return JSON.toJSONString(new ResponseModel(-1, "账号或密码错误", null));
        }

        // 4. 校验密码（MD5 加密后比对）
        User finduserbyAccount=userRepository.getUserByAccount(loginVM.getAccount());
        if(!Objects.equals(finduserbyAccount.getPassword(), MD5Util.md5(loginVM.getPassword()))) {
            return JSON.toJSONString(new ResponseModel(-1,"账号或密码错误,请重试",null));
        }


        String token = JWTUtil.generateToken(loginVM.getAccount());

        return JSONObject.toJSONString(new ResponseModel(1,"登录成功",token));
    }

    /**
     * 按id删除用户
     * @param id 自增主键
     * @return JSON字符串
     */
    @Override
    public String deleteUser(int id) {
        User findid = userRepository.findById(id);
        if (findid == null){
            return JSONObject.toJSONString(new ResponseModel(-1,"该用户不存在，无法删除",null));
        }
        userRepository.deleteById(id);
        return JSONObject.toJSONString(new ResponseModel(1,"删除id"+id+"用户数据成功",null));
    }

    @Override
    public String updateUser( UserVM userVM) {
        //1.
        User userByAccount=userRepository.getUserByAccount(userVM.getAccount());
        if(userByAccount==null) {
            return JSONObject.toJSONString(new ResponseModel(-1,"待修改的用户不存在，请检查",null));
        }
        //2.检查是否传入用户名信息 同时判断传入的内容是否与数据库中的内容一致
        boolean isEdit=false;
        if(!StringUtils.isBlank(userVM.getUsername())&&!Objects.equals(userVM.getUsername(),userByAccount.getUsername())) {
            userByAccount.setUsername(userVM.getUsername());
            isEdit=true;
        }
        if(!StringUtils.isBlank(userVM.getPassword())&&!Objects.equals(MD5Util.md5(userVM.getPassword()),userByAccount.getPassword())){
            userByAccount.setPassword(userVM.getPassword());
            isEdit=true;
        }
        //3.更新时间修改
        if(isEdit) {
            userByAccount.setUpdatatime(LocalDateTime.now());
            User saveUser=userRepository.save(userByAccount);
             return JSONObject.toJSONString(new ResponseModel(1,"用户数据更新成功",new Userdto(saveUser)));
        }else {
            return JSONObject.toJSONString(new ResponseModel(1,"没有新数据，不做更新操作",null));
        }


    }
}


