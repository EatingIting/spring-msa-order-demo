package com.example.user.component;

import com.example.user.redis.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
public class UserController {

    @Autowired
    private RedisService redisService;

    @PostMapping("/api/user/login")
    public ResponseEntity<Map<String, String>> login(@RequestParam("id") String id,
                                                    @RequestParam("pw") String pw) {
        //로그인에 성공했다고 가정하고..
        //1. AccessToken, refreshToken을 발급
        //AccessToken => 단기자격증명
        //refreshToken => 장기자격증명
        String token = UUID.randomUUID().toString();
        String refreshToken = UUID.randomUUID().toString();
        //2. 레디스에 refreshToken을 저장
        redisService.save(id, refreshToken);
        return new ResponseEntity<>( Map.of("token", token, "refresh", refreshToken) , HttpStatus.OK);
    }

    //3. AccessToken만료 -> USER서비스 /refresh로 요청 -> refreshToken확인 -> AccessToken재발급
    @PostMapping("/api/user/refresh")
    public ResponseEntity<String> refresh(@RequestParam("id") String id,
                                          @RequestParam("refresh") String refresh) {

        //레디스에서 조회
        String refreshToken = redisService.getUser(id);
        //새로운 JWT토큰 발급
        if(refreshToken != null && refreshToken.equals(refresh)) {
            String token = UUID.randomUUID().toString();
            return new ResponseEntity<>(token, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

}
