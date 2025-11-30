package utils;

import org.apache.commons.lang3.StringUtils;
import pojo.User;
import result.ResultMsg;

public class UserHelp {
    public static ResultMsg validata(User account){
        if (StringUtils.isBlank(account.getEmail())){
            return ResultMsg.errorMsg("email有误");
        }
        if (StringUtils.isBlank(account.getName())){
            return ResultMsg.errorMsg("Name有误");
        }
//        if (StringUtils.isBlank(account.getConfirmPasswd())
//        ||StringUtils.isBlank(account.)){
//            return ResultMsg.errorMsg("email有误");
//        }
        if (account.getPasswd().length()<6){
            return ResultMsg.errorMsg("密码大于6");
        }
        return  ResultMsg.successMsg("");

    }
}
