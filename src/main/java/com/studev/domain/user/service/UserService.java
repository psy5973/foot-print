package com.studev.domain.user.service;

import com.studev.domain.user.entities.User;
import com.studev.domain.user.repository.UserRepository;
import com.studev.domain.user.request.UserRequest;
import com.studev.domain.user.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse signUp(UserRequest request) {


        /*
        * Todo: 예외처리
        * **/
//        if(!validateSignUpRequest(request)) {
//            return RuntimeException("");
//        }

        User user = request.toEntity();

        userRepository.save(user);

        return null;
    }

    private boolean validateSignUpRequest(UserRequest request) {
        return true;
    }
}
