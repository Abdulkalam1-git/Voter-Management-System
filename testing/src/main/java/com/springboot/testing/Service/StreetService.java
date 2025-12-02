package com.springboot.testing.Service;

import com.springboot.testing.Model.ResponseModel;
import com.springboot.testing.Model.StreetModel;
import com.springboot.testing.Repository.StreetRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import static com.springboot.testing.Model.ResponseModel.SuccessResponse;

@Service
@RequiredArgsConstructor
public class StreetService {

              @Autowired
              private StreetRepo streetRepo;

              public ResponseEntity<ResponseModel> createStreet(StreetModel streetModel){
                   streetRepo.save(streetModel);
                   return SuccessResponse("Street Added SuccessFully" , streetModel, HttpStatus.CREATED);
              }
}
