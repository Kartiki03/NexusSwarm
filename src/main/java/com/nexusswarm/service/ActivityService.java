package com.nexusswarm.service;

import com.nexusswarm.entity.ActivityLog;
import com.nexusswarm.repository.ActivityLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ActivityService {

    private final ActivityLogRepository activityLogRepository;

    public ActivityService(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    public List<ActivityLog> getRecentActivities() {
        return activityLogRepository.findTop15ByOrderByCreatedAtDesc();
    }

    public ActivityLog log(String text, String color) {
        ActivityLog log = new ActivityLog(text, color != null ? color : "var(--cyan)");
        return activityLogRepository.save(log);
    }
}
