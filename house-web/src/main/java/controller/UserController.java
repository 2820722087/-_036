package controller;

import org.springframework.ui.ModelMap;
import pojo.User;
import result.ResultMsg;
import service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import utils.UserHelp;

import java.util.List;

@Controller
public class UserController {
@Autowired
    private UserService userService;

@RequestMapping("user")
    @ResponseBody
    public List<User> getUsers(){
    return userService.getUsers();
}

@RequestMapping("/accounts/register")
    public String aR(User account, ModelMap modelMap){
    if (account==null||account.getName()==null){
        return "/user/accounts/register";
    }
    ResultMsg resultMsg= UserHelp.validata(account);
    if(resultMsg.isSuccess()&&userService.addAccount(account)){
        modelMap.put("email",account.getEmail());
        return "/user/accounts/registerSubmit";
    }else {
        return "/user/accounts/register?"+resultMsg.asUrlParams();
    }

}
}
