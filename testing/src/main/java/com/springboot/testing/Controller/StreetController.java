package com.springboot.testing.Controller;

import com.springboot.testing.Model.ResponseModel;
import com.springboot.testing.Model.StreetModel;
import com.springboot.testing.Service.StreetService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/street")
public class StreetController {

              @Autowired
              private  StreetService streetService;


                @GetMapping("/getAll")
                public ResponseEntity<ResponseModel> getAllStreet(){
                    return streetService.getStreet();
                }
                @PutMapping("/update")
                public ResponseEntity<ResponseModel> updateStreet( @RequestBody StreetModel updateStreetModel){
                    return streetService.updateStreet(updateStreetModel);
                }
                @DeleteMapping("/delete/{streetId}")
               public ResponseEntity<ResponseModel> deleteStreet(@PathVariable long streetId , @RequestBody StreetModel streetModel){
                    return streetService.deleteStreet(streetId,streetModel);
                }
}
