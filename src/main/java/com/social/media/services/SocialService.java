package com.social.media.services;

import com.social.media.models.SocialUser;
import com.social.media.repositories.SocialUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    private SocialUserRepo socialUserRepo;

    public List<SocialUser> getAllUsers() {
        return socialUserRepo.findAll();
    }

    public SocialUser createUsers(SocialUser socialUser) {
        return socialUserRepo.save(socialUser);
    }
}
