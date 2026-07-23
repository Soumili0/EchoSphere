package com.ecosphere.repository;

import com.ecosphere.entity.EsgConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EsgConfigurationRepository extends JpaRepository<EsgConfiguration, Long> {
    Optional<EsgConfiguration> findByConfigKey(String configKey);
}
