package com.demo.tlias.service;


import com.demo.tlias.pojo.Dept;

import java.util.List;

public interface DeptService {
   List<Dept> list();
   void delete(Integer id);

    void add(Dept dept);

    void updateById(Dept dept);

    Dept selectById(Integer id);
}
