package com.springboot.testing.Service;

import com.springboot.testing.Model.CustomerException;
import com.springboot.testing.Model.ResponseModel;
import com.springboot.testing.Model.VoterUserModel;
import com.springboot.testing.Repository.VoterUserRepo;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.springboot.testing.Model.ResponseModel.SuccessDeleteResponse;
import static com.springboot.testing.Model.ResponseModel.SuccessResponse;

@Service
public class VoterUserService {

         private VoterUserRepo voterUserRepo;

         public VoterUserService(VoterUserRepo voterUserRepo){
             this.voterUserRepo = voterUserRepo;
         }

         public ResponseEntity<ResponseModel> addVoter(VoterUserModel voterUserModel) {
            VoterUserModel voterUserModel1 =   voterUserRepo.save(voterUserModel);
            return SuccessResponse("voter SuccessFully Added" , voterUserModel1, HttpStatus.CREATED);
         }
         public ResponseEntity<ResponseModel> getVoters(){
             List<VoterUserModel> voterUsersFromDb = voterUserRepo.findAll();
             if(voterUsersFromDb.isEmpty()){
                 throw new CustomerException("Voters Not found");
             }
             return  SuccessResponse("Voter Updated SuccessFully" , voterUsersFromDb , HttpStatus.OK);
         }
         public ResponseEntity<ResponseModel> updateVoter(VoterUserModel voterUserModel){
             VoterUserModel voterUsersFromDb = voterUserRepo.findByUserId(voterUserModel.getUserId());
             if(voterUsersFromDb==null){
                 throw  new CustomerException("Voter not found with this Id: "+ voterUserModel.getUserId());
             }
             voterUsersFromDb.setFirstName(voterUserModel.getFirstName());
             voterUsersFromDb.setLastName(voterUserModel.getLastName());
             voterUsersFromDb.setAge(voterUserModel.getAge());
             voterUserRepo.save(voterUsersFromDb);
             return SuccessResponse("Voter Updated SuccessFully" , voterUsersFromDb , HttpStatus.OK);
         }
         @Transactional
         public ResponseEntity<ResponseModel> removeVoter(Integer UserId){

             voterUserRepo.deleteByUserId(UserId);
             return SuccessDeleteResponse("Voter Deleted SuccessFully",HttpStatus.OK);


         }

}
