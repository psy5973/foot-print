package com.studev.account.service;

import com.studev.user.repository.UserRepository;
import com.studev.account.request.AccountRequest;
import com.studev.account.response.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final UserRepository userRepository;

    public AccountResponse signUp(AccountRequest request) {


        /*
        * Todo: 예외처리
        * **/
//        if(!validateSignUpRequest(request)) {
//            return RuntimeException("");
//        }

        System.out.println("accountRequest!!!!!!!!!" + request.toString());

//        User user = request.toEntity();
//
//        userRepository.save(user);

        return null;
    }

    private boolean validateSignUpRequest(AccountRequest request) {
        return true;
    }
}
