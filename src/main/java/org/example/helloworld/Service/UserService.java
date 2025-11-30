package org.example.helloworld.Service;
import jakarta.servlet.http.HttpServletRequest;
import netscape.javascript.JSObject;
import org.example.helloworld.dto.Userdto;
import org.example.helloworld.model.User;
import org.example.helloworld.dao.UserRepository;
import org.example.helloworld.viewmodel.LoginVM;
import org.example.helloworld.viewmodel.UserVM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface UserService {

    String getUserById(HttpServletRequest request) ;

    String createUser(UserVM userVM);

    String login(LoginVM loginVM);

    /**
     * 通过id删除用户
     * @param id 自增主键
     */
    String deleteUser(int id);

    /**
     * 更新用户信息
     * @param userVM 待更新的用户信息
     * @return JSON数据
     */

    String updateUser(UserVM userVM);


//    public Optional<User> getUserByAccount(String account) {
//        return userRepository.findByAccount(account);
//    }
//
//    public User createUser(User user) {
//        return userRepository.save(user);
//    }
//
//    public User updateUser(User user) {
//        return userRepository.save(user);
//    }
//
//    public void deleteUserById(int id) {
//        userRepository.deleteById(id);
//    }
//
//    public boolean existsByAccount(String account) {
//        return userRepository.existsByAccount(account);
//    }
}
