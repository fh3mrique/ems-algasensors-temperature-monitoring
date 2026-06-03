package com.algaworks_algasensors.temperature.monitoring.domain.repository;

import com.algaworks_algasensors.temperature.monitoring.domain.model.SensorId;
import com.algaworks_algasensors.temperature.monitoring.domain.model.SensorMonitoring;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorMonitoringRepository extends JpaRepository<SensorMonitoring, SensorId> {
}
