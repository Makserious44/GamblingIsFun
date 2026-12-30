package com.proj.stsr_project_casino.data.repositories;

import com.proj.stsr_project_casino.data.entities.Session;
import com.proj.stsr_project_casino.data.entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {
    User findUserByLoginAndPassword(String login, String password);

    @Query("select u from users u inner join sessions s on s.user = u where s.sessionKey = :key")
    User findUserBySessionKey(@Param("key") String sessionKey);
}
