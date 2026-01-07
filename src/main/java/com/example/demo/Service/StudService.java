package com.example.demo.Service;

import com.example.demo.Dto.StudDot;
import com.example.demo.ExceptionHandling.StudentNotFoundException;
import com.example.demo.Model.CourseModel;
import com.example.demo.Model.StudModel;
import com.example.demo.Repository.CourseRepo;
import com.example.demo.Repository.StudRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudService
{
    @Autowired
    private StudRepo studRepo;

    @Autowired
    private CourseRepo courseRepo;

    @Transactional
    public StudModel createstud(StudDot request)
    {
        StudModel s = new StudModel();
        s.setAge(request.getAge());
        s.setName(request.getName());
        s.setCity(request.getCity());

        StudModel saveStudent = studRepo.save(s);
        if(request.getCourses()!=null) {
            List<CourseModel> courseList = new ArrayList<>();
            for (String cname : request.getCourses()) {
                CourseModel c = new CourseModel();
                c.setCourseName(cname);
                c.setStudent(saveStudent);
                courseList.add(c);
            }

            courseRepo.saveAll(courseList);
            saveStudent.setCourses(courseList);


        }

        return  studRepo.findById(saveStudent.getId()).get();


    }
    public Page<StudModel> paging(int page, int size)
    {
        Pageable pageble = PageRequest.of(page,size);
        return studRepo.findAll(pageble);
    }
    public List<StudModel> serchCity(String city)
    {
        return studRepo.findByCity(city);
    }
    public StudModel findstud(int id){
        return studRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("student is not found "+id+" please check"));
    }

    public List<StudModel> findBykeyword(String keyword)
    {
        return studRepo.findbykeyword(keyword);
    }

    public List<StudModel> findAllstud(){

        return studRepo.findAll();
    }



    public StudModel updatestud(int id,StudDot request){
        StudModel existing = studRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("student is not found "+id+" please check"));
      /*  if(existing==null)
        {
            return null;
        }*/
        existing.setAge(request.getAge());
        existing.setName(request.getName());
        existing.setCity(request.getCity());
        return studRepo.save(existing) ;
    }
    public String deletestud(int id){
        studRepo.deleteById(id);

        return "student is deleted successfully";

    }


    public List<StudModel> searchByName(String name)
    {
        return studRepo.searchByName(name);
    }
    public List<StudModel> sortByNameAsc()
    {
        return studRepo.findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    public List<StudModel> sortByNameDesc()
    {
        return studRepo.findAll(Sort.by(Sort.Direction.DESC, "name"));
    }

    public List<StudModel> sortByAgeAsc()
    {
        return studRepo.findAll(Sort.by(Sort.Direction.ASC, "age"));
    }

    public List<StudModel> sortByAgeDesc()
    {
        return studRepo.findAll(Sort.by(Sort.Direction.DESC, "age"));
    }
}
