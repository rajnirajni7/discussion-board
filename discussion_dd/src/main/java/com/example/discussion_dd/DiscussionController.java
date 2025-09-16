package com.example.discussion_dd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class DiscussionController {

    @Autowired
    private DiscussionRepository discussionRepo;

    // Get all discussions
    @GetMapping("/discussions")
    public List<Discussion> getAllDiscussions() {
        return discussionRepo.findAll();
    }

    // Create new discussion
    @PostMapping("/discussions")
    public Discussion createDiscussion(@RequestBody Discussion d) {
        return discussionRepo.save(d);
    }

    // Get a single discussion
    @GetMapping("/discussions/{id}")
    public Discussion getDiscussion(@PathVariable Long id) {
        return discussionRepo.findById(id).orElseThrow();
    }

    // Like discussion
    @PutMapping("/discussions/{id}/like")
    public Discussion likeDiscussion(@PathVariable Long id) {
        Discussion d = discussionRepo.findById(id).orElseThrow();
        d.setLikeCount(d.getLikeCount() + 1);
        return discussionRepo.save(d);
    }

    // Dislike discussion
    @PutMapping("/discussions/{id}/dislike")
    public Discussion dislikeDiscussion(@PathVariable Long id) {
        Discussion d = discussionRepo.findById(id).orElseThrow();
        d.setDislikeCount(d.getDislikeCount() + 1);
        return discussionRepo.save(d);
    }
}
