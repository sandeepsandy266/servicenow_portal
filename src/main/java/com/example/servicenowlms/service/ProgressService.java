package com.example.servicenowlms.service;

import java.util.List;

import com.example.servicenowlms.dto.progress.ApproveRejectRequest;
import com.example.servicenowlms.dto.progress.ProgressRequest;
import com.example.servicenowlms.dto.progress.ProgressResponse;
import com.example.servicenowlms.entity.User;

public interface ProgressService {

    List<ProgressResponse> getAllProgress();

    ProgressResponse submitProgress(ProgressRequest request, User student);

    List<ProgressResponse> listPendingApprovals();

    void approveOrReject(ApproveRejectRequest request); // deprecated

    List<ProgressResponse> listProgressForStudent(User student);

    ProgressResponse approveProgress(ApproveRejectRequest request);

    ProgressResponse rejectProgress(ApproveRejectRequest request);
}
