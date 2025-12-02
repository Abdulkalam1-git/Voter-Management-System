package com.springboot.testing.Repository;

import com.springboot.testing.Model.VoterUserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoterUserRepo extends JpaRepository<VoterUserModel, String> {

    VoterUserModel findByUserId(Integer userId);

    void deleteByUserId(Integer userId);
}
