package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface MovieRepository extends JpaRepository<Movie,Integer>{

    @Modifying
    @Transactional
    @Query("update Movie m set m.name=:name, m.status=:status where m.id=:id")
    void updateMovie(@Param("name") String name,
                     @Param("status") String status,
                     @Param("id") int id);
}
