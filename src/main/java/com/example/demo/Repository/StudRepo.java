package com.example.demo.Repository;

import com.example.demo.Model.StudModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
public interface StudRepo extends JpaRepository<StudModel,Integer>
{
    @Query("SELECT s FROM StudModel s WHERE LOWER(s.city) LIKE LOWER(CONCAT('%', :city, '%'))")
     List<StudModel> findByCity(@Param("city") String city);

    @Query("SELECT s FROM StudModel s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))")
     List<StudModel> searchByName(@Param("name") String name);

    @Query("SELECT s FROM StudModel s WHERE s.name LIKE %:keyword%")
    List<StudModel> findbykeyword(@Param("keyword") String keyword);
}
