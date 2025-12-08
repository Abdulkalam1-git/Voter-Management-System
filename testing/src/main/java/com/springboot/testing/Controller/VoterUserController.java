package com.springboot.testing.Controller;

import com.springboot.testing.Model.ResponseModel;
import com.springboot.testing.Model.StreetModel;
import com.springboot.testing.Model.VoterUserModel;
import com.springboot.testing.Service.StreetService;
import com.springboot.testing.Service.VoterUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VoterUserController {

    private final VoterUserService voterUserService;

    public VoterUserController(VoterUserService voterUserService) {
        this.voterUserService = voterUserService;
    }

              @RequestMapping(value = "/add-voter",method = RequestMethod.POST)
              public ResponseEntity<ResponseModel> addUser(@RequestBody VoterUserModel voterUserModel){
                  return voterUserService.addVoter(voterUserModel);
              }

               @RequestMapping(value = "/get-voters",method = RequestMethod.GET)
               public ResponseEntity<ResponseModel> getUser(){
                  return voterUserService.getVoters();
              }
               @RequestMapping(value = "/update-voter",method = RequestMethod.PUT)
               public ResponseEntity<ResponseModel> updateUser(@RequestBody  VoterUserModel voterUserModel){
                  return voterUserService.updateVoter(voterUserModel);
              }

              @RequestMapping(value = "/delete",method = RequestMethod.DELETE)
              public ResponseEntity<ResponseModel> deleteUser(@RequestParam Integer userId){
                   return voterUserService.removeVoter(userId);
              }


}
