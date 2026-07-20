package com.saloon.manage.Service;

import java.util.List;

import com.saloon.manage.Entity.Feedback;

public interface FeedbackService {

    Feedback giveFeedback(Feedback feedback);

    List<Feedback> getAllFeedback();

    List<Feedback> getFeedbackByWorker(Long workerId);

    List<Feedback> getFeedbackByUser(Long userId);
}
