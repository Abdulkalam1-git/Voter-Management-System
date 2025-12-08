package com.springboot.testing.Service;

import com.springboot.testing.Model.CustomerException;
import com.springboot.testing.Model.ResponseModel;
import com.springboot.testing.Model.StreetModel;
import com.springboot.testing.Repository.StreetRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.springboot.testing.Model.ResponseModel.SuccessResponse;

@Service
public class StreetService {
    @Autowired
    private  StreetRepo streetRepo;


    public ResponseEntity<ResponseModel> createStreet(StreetModel streetModel){
                   streetRepo.save(streetModel);
                   return SuccessResponse("Street Added SuccessFully" , streetModel, HttpStatus.CREATED);
              }
     public ResponseEntity<ResponseModel> getStreet(){
        List<StreetModel> streetModels = streetRepo.findAll();
        if(streetModels.isEmpty()){
            throw new CustomerException("No Street Found");
        }
        else {
            return  SuccessResponse("street retreived successFully", streetModels,HttpStatus.OK);
        }
     }
     public ResponseEntity<ResponseModel> updateStreet(StreetModel updateStreetModel){
            StreetModel streetModelFromDb = streetRepo.findByStreetId(updateStreetModel.getStreetId());
            if(streetModelFromDb==null){
                throw new CustomerException("no streetId found");
            }
            streetModelFromDb.setStreetName(updateStreetModel.getStreetName());
            streetModelFromDb.setDistrict(updateStreetModel.getDistrict());
            streetModelFromDb.setState(updateStreetModel.getState());
            streetRepo.save(streetModelFromDb);
            return SuccessResponse("StreetUpdated SuccessFully" , updateStreetModel,HttpStatus.OK);
     }
//     @Transactional
    public ResponseEntity<ResponseModel> deleteStreet(long streetId, StreetModel streetModel){
           try {
               StreetModel streetModelFromDb = streetRepo.deleteByStreetId(streetId);
               if(streetModelFromDb==null){
                   throw new  CustomerException("No Street Found");
               }
               return SuccessResponse("Street Deleted SuccessFully",streetId,HttpStatus.OK);
           } catch (Exception e) {
               throw new RuntimeException(e);
           }

    }

}
