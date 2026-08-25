package com.nitch_corp.paiya.events.infrastructure;

import com.nitch_corp.paiya.events.domain.model.Options;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface OptionsRepository extends JpaRepository<Options,Long> {
    Optional<Object> findByTrackingId(UUID trackingId) ;



    @Query(value= """
            SELECT * FROM options ORDER BY  id  DESC
            """ , nativeQuery=true)
    List<Options> getAll() ;



    Optional<Options> getByTrackingId(@Param("trackingIdOption") UUID trackingIdOption) ;

    @Query("SELECT o FROM Options o WHERE o.votes.trackingId = :voteTrackingId")
    List<Options> findByVoteTrackingId(@Param("voteTrackingId") UUID voteTrackingId);

}
