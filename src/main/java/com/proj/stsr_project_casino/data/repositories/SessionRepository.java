package com.proj.stsr_project_casino.data.repositories;

import com.proj.stsr_project_casino.data.entities.Session;
import com.proj.stsr_project_casino.data.entities.User;
import com.proj.stsr_project_casino.web.records.SessionInfo;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Repository
public interface SessionRepository extends CrudRepository<Session, String> {
    Session findSessionByUser(User user);

    @Modifying
    @Transactional
    @Query("insert into sessions (sessionKey, user, removeAfter) values (:#{#session.sessionKey}, :#{#session.user}, :expirationTime)")
    void create(@Param("session") SessionInfo session, @Param("expirationTime") LocalDateTime time);
}
