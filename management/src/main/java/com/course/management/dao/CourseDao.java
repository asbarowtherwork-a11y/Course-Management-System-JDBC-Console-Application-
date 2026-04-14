package com.course.management.dao;

import com.course.management.entities.Category;
import com.course.management.entities.Course;
import com.course.management.entities.CourseCategoryData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class CourseDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    //insert course in batch


    @Transactional
    public void saveCategoryThanCourse(Category category, Course course){
        //inserting category code
        //create category query
        //jdbc:fire:update

        //insert course
        //create course query
        //jdbc template fire
    }
    public void saveCourseInBatch(List<Course> list){
        String query="insert into courses(courseId,title,description,price,category_id)values(?,?,?,?,?)";
       int[][] ints= jdbcTemplate.batchUpdate(query,list,list.size(),(ps,course)->{
            ps.setInt(1,course.getCourseId());
            ps.setString(2,course.getTitle());
            ps.setString(3,course.getDescription());
            ps.setInt(4,course.getPrice());
            ps.setInt(5,course.getCategory_id());
        });
    }

    //create course
    public Course save(Course course){
        String query="insert into courses(courseId,title,description,price,category_id)values(?,?,?,?,?)";
        int rows =jdbcTemplate.update(query,course.getCourseId(),course.getTitle(),course.getDescription(),course.getPrice(),course.getCategory_id());
        System.out.println(rows+" affected");
        return course;
    }

    //get all course

    public List<Course> getAll(){
        String query="select * from courses";
        List<Course> courses =jdbcTemplate.query(query,(rs,num)->{
            Course course =new Course();
            course.setCourseId(rs.getInt("courseId"));
            course.setTitle(rs.getString("title"));
            course.setDescription(rs.getString("description"));
            course.setCategory_id(rs.getInt("category_id"));

            return course;
        });
        return courses;
    }

    //get single course

    public Course get(int courseId){
        String query="select * from courses where courseId=?";
        Course course1 = jdbcTemplate.queryForObject(query,(rs,num)-> {
            Course course = new Course();
            course.setCourseId(rs.getInt("courseId"));
            course.setTitle(rs.getString("title"));
            course.setDescription(rs.getString("description"));
            course.setCategory_id(rs.getInt("category_id"));
            return course;
        },courseId);
        return course1;
    }
    //update course

    public Course update(Course course){
        String query = "update courses set title=?, description=?, price=?, category_id=? where courseId=?";

        int rows = jdbcTemplate.update(
                query,
                course.getTitle(),
                course.getDescription(),
                course.getPrice(),
                course.getCategory_id(),
                course.getCourseId()
        );

        System.out.println(rows + " updated");

        return course;
    }
    //delete course
    public void delete(int courseId){
        String query = "delete from courses where courseId=?";

        int rows = jdbcTemplate.update(query, courseId);

        System.out.println(rows + " deleted");
    }

    public List<Course> getCourseByCategory(int category_id){
        String query="select * from courses where category_id=?";

        List<Course> courseList =jdbcTemplate.query(query,(rs,num)->{
            Course course =new Course();
            course.setCourseId(rs.getInt("courseId"));
            course.setTitle(rs.getString("title"));
            course.setDescription(rs.getString("description"));
            course.setCategory_id(rs.getInt("category_id"));

            return course;
        },category_id);
        return courseList;
    }


    public List<CourseCategoryData> courseCatData(){
        String query = "select categories.title as categoryTitle,categories.description as categoryDesc,courses.title as courseTitle, courses.price as coursePrice,courses.description as courseDesc from categories inner join courses on categories.id = courses.category_id";

        List<CourseCategoryData> courseCategoryData1 = jdbcTemplate.query(query,(rs,rowNum)->{
            CourseCategoryData courseCategoryData = new CourseCategoryData();
            courseCategoryData.setCategoryTitle(rs.getString("categoryTitle"));
            courseCategoryData.setCategoryDesc(rs.getString("categoryDesc"));
            courseCategoryData.setCourseTitle(rs.getString("courseTitle"));
            courseCategoryData.setCourseDesc(rs.getString("courseDesc"));
            courseCategoryData.setCoursePrice(rs.getInt("coursePrice"));
            return courseCategoryData;
        });

        return courseCategoryData1 ;
    }


}
