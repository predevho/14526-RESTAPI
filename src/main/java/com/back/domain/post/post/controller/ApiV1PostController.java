package com.back.domain.post.post.controller;

import com.back.domain.post.post.dto.PostDto;
import com.back.domain.post.post.entity.Post;
import com.back.domain.post.post.service.PostService;
import com.back.domain.post.postComment.entity.PostComment;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController//@Controller + @ResponseBody
@RequiredArgsConstructor
@RequestMapping("/api/v1/posts") // 공통 URL prefix
public class ApiV1PostController {
    private final PostService postService;

    @Transactional(readOnly = true)
    @GetMapping
    @ResponseBody
    public List<PostDto> getItems() {
        List<Post> items = postService.getList();

        return items
                .stream()
                .map(PostDto::new)
                .toList();
    }

    @Transactional(readOnly = true)
    @GetMapping("/{id}")
    public PostDto getItem(@PathVariable Long id) {
        Post item = postService.getPost(id);
        return new PostDto(item);
    }

    @Transactional
    @GetMapping("/{id}/delete")
    public String delete(
            @PathVariable long postId,
            @PathVariable long id
    ) {
        Post post = postService.getPost(postId);

        PostComment postComment = post.findCommentById(id).get();

        postService.deleteComment(post, postComment);

        return "%d 댓글이 삭제 되었습니다.".formatted(id);
    }
}