package com.example.discussion_dd;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Custom query method to find comments by discussion
    List<Comment> findByDiscussion(Discussion discussion);
}
