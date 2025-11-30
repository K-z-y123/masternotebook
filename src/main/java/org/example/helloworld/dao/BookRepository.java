package org.example.helloworld.dao;

import org.example.helloworld.dto.BookkeepingDto;
import org.example.helloworld.model.Bookkeeping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Bookkeeping, Integer> {
    Bookkeeping getBookkeepingById(Integer id);//实体类和主键类型

    List<Bookkeeping> getBookkeepingByUserIdAndYearAndMonth(int userid, int year, int month);
}
