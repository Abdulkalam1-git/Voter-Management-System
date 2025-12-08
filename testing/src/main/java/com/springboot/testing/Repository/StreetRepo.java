package com.springboot.testing.Repository;

import com.springboot.testing.Model.StreetModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StreetRepo extends JpaRepository<StreetModel,Long> {

     StreetModel findByStreetId(long streetId);

     StreetModel deleteByStreetId(long streetId);

}
