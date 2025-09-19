package com.hotel.backend.Operations.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Operations.Model.CleaningTask;

import java.util.List;
import java.util.UUID;

public interface CleaningTaskRepository extends JpaRepository<CleaningTask, UUID> {
    List<CleaningTask> findByRoomIdOrderByDateAsc(UUID roomId);
}
