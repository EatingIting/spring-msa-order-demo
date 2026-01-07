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

        //1. 로그인 성공이라고 가정하고,
        //Access토큰 - 단기자격증명, refresh토큰 - 장기자격증명 발급

        String token = UUID.randomUUID().toString();
        String refreshToken = UUID.randomUUID().toString();

        //2. 레디스에 리프레시토큰 저장
        redisService.save(id, refreshToken);

        return new ResponseEntity<>( Map.of("token", token, "refreshToken", refreshToken) , HttpStatus.OK);
    }

    //3. AccessToken이 만료 -> 리프레시 토큰 전달 -> 레디스 리프레시 토큰 조회 -> 있으면 새로운 AccessToken
    @PostMapping("/api/user/refresh")
    public ResponseEntity<String> refresh(@RequestParam("id")String id,
                                          @RequestParam("refresh")String refreshToken) {

        String token = redisService.getUser(id);
        //새로운 JWT 토큰 발급
        if(token != null && refreshToken.equals(token)) {
            String newToken = UUID.randomUUID().toString();
            return new ResponseEntity<>(newToken, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

}
