package utils;

import com.google.common.hash.HashCode;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;

import java.nio.charset.Charset;

public class HashUtils {
    private static final HashFunction FUNCTION= Hashing.md5();
    public static String encryPassword(String password){
        HashCode hashCode=FUNCTION.hashString(password, Charset.forName("utf-8"));
        return hashCode.toString();
    }

//    public static void main(String[] args) {
//        String password="123456";
//        String s=encryPassword(password);
//        System.out.println(s);
//    }
}
