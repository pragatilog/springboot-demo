package com.example.demo.Controller;

import com.example.demo.Dto.StudDot;
import com.example.demo.Model.CourseModel;
import com.example.demo.Model.StudModel;
import com.example.demo.Service.StudService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Student")
public class StudController
{
  @Autowired
    StudService studService;

   @GetMapping("/page")
   public Page<StudModel> paging(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "5") int size)

    {
        return studService.paging(page, size);
    }

    @GetMapping("/city/{city}")
    public List<StudModel> SearchCity(@PathVariable String city)
    {
        return studService.serchCity(city);
    }

    @GetMapping("/name/{name}")
    public List<StudModel> SearchName(@PathVariable String name)
    {
        return studService.searchByName(name);
    }


    @GetMapping("/keyword/{name}")
    public List<StudModel> SearchKeyword(@PathVariable String name)
    {
        return studService.findBykeyword(name);
    }

   @PostMapping("/create")
    public StudModel create(@Valid @RequestBody StudDot studDot)
    {
        return studService.createstud(studDot);
    }

    @GetMapping("/getall")
    public List<StudModel> GetAllStudent()
    {
        return studService.findAllstud();
    }

    @GetMapping("get/{id}")
    public StudModel GetStudent(@PathVariable int id)
    {
        return studService.findstud(id);
    }
    @PutMapping("update/{id}")
    public StudModel update(@PathVariable int id,@RequestBody StudDot studDot)
    {
       return studService.updatestud(id,studDot);
    }
    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable int id)
    {
        return studService.deletestud(id);
    }
    @GetMapping("/sort/name/asc")
    public List<StudModel> sortNameAsc() {
        return studService.sortByNameAsc();
    }

    @GetMapping("/sort/name/desc")
    public List<StudModel> sortNameDesc() {
        return studService.sortByNameDesc();
    }

    @GetMapping("/sort/age/asc")
    public List<StudModel> sortAgeAsc() {
        return studService.sortByAgeAsc();
    }

    @GetMapping("/sort/age/desc")
    public List<StudModel> sortAgeDesc() {
        return studService.sortByAgeDesc();
    }

    @GetMapping("/getwithCourse/{id}")
    public StudModel getwithCourse(@PathVariable int id)
    {
        return studService.findstud(id);
    }
}
