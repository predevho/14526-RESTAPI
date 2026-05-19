package com.back.domain.post.post.controller;

import com.back.domain.post.post.dto.PostDto;
import com.back.domain.post.post.entity.Post;
import com.back.domain.post.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController//@Controller + @ResponseBody
@RequiredArgsConstructor
@RequestMapping("/api/v1/posts") // 공통 URL prefix
public class ApiV1PostController {
    private final PostService postService;

    @GetMapping
    @ResponseBody
    public List<PostDto> getItems() {
        List<Post> items = postService.getList();

        return items
                .stream()
                .map(PostDto::new)
                .toList();
    }

    @GetMapping("/{id}")
    public PostDto getItem(@PathVariable Long id) {
        Post item = postService.getPost(id);
        return new PostDto(item);
    }
}