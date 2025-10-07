package com.demo.tlias.controller;

import com.demo.tlias.pojo.Emp;
import com.demo.tlias.pojo.PageBean;
import com.demo.tlias.pojo.Result;
import com.demo.tlias.service.DeptService;
import com.demo.tlias.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public Result list(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Short gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("查询分页数据:第{}页,一页{}行,传递参数name:{},gender:{},beginTime:{}.endTime:{}"
                ,page,pageSize,name,gender,begin,end);
        PageBean pageBean =empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageBean);
        }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("删除员工:{}",ids);
        empService.delete(ids);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("添加员工:{}",emp);
        empService.add(emp);
        return Result.success();
    }


    @GetMapping("/{id}")
    public Result update(@PathVariable Integer id) {
        log.info("依据id查询数据，id:{}",id);
        Emp emp=empService.getById(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改后的数据{}",emp);
        empService.update(emp);
        return Result.success();
    }

    }

