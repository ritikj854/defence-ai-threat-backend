package com.defence.threatdetection.repository;

import com.defence.threatdetection.entity.ThreatReport;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThreatRepository extends MongoRepository<ThreatReport, String> {
}