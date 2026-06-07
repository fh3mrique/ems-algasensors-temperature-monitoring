package com.algaworks_algasensors.temperature.monitoring.domain.repository;

import com.algaworks_algasensors.temperature.monitoring.domain.model.SensorAlert;
import com.algaworks_algasensors.temperature.monitoring.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorAlertRepository extends JpaRepository<SensorAlert, SensorId> {
}
