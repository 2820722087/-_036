package controller;

import pojo.User;
import service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class HelloController {
@Autowired
    private UserService userService;
@RequestMapping("/hello")
    public  String hello(Model model){
    List<User> users=userService.getUsers();
    User user=users.get(0);
    model.addAttribute("user",user);
    return "hello";
}
@RequestMapping("/index")
    public  String index(){
    return "homepage/index";
}
}
