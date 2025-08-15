package com.footprint.domain.user.service;

import com.footprint.domain.user.entities.User;
import com.footprint.domain.user.request.UserRequest;
import com.footprint.domain.user.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    public UserResponse signUp(UserRequest request) {


        /*
        * Todo: 예외처리
        * **/
//        if(!validateSignUpRequest(request)) {
//            return RuntimeException("");
//        }

//        User user = request.toEntity();

        return null;
    }

    private boolean validateSignUpRequest(UserRequest request) {
        return true;
    }
}
