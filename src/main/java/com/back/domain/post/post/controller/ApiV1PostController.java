package com.back.domain.post.post.controller;

import com.back.domain.global.rsData.RsData;
import com.back.domain.post.post.dto.PostDto;
import com.back.domain.post.post.dto.PostModifyReqBody;
import com.back.domain.post.post.dto.PostWriteReqBody;
import com.back.domain.post.post.dto.PostWriteResBody;
import com.back.domain.post.post.entity.Post;
import com.back.domain.post.post.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController // @Controller + @ResponseBody
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class ApiV1PostController {
    private final PostService postService;

    @Transactional(readOnly = true)
    @GetMapping
    public List<PostDto> getItems() {
        List<Post> items = postService.getList();

        return items
                .stream()
                .map(PostDto::new) // postDto 변환
                .toList();
    }

    @Transactional(readOnly = true)
    @GetMapping("/{id}")
    public PostDto getItem(@PathVariable Long id) {
        Post item = postService.getPost(id);

        return new PostDto(item);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public RsData<Void> delete(@PathVariable Long id) {
        Post post = postService.getPost(id);

        postService.delete(post);

        return new RsData<>("200-1", "%d번 게시글이 삭제되었습니다.".formatted(id));
    }


    @Transactional
    @PostMapping
    public RsData<PostWriteResBody> write(@Valid @RequestBody PostWriteReqBody reqBody) {
        Post post = postService.create(reqBody.title(), reqBody.content());
        return new RsData<>(
                "201-1",
                "%d번 게시글이 생성되었습니다.".formatted(post.getId()),
                new PostWriteResBody(postService.count(), new PostDto(post)));
    }

    @Transactional
    @PutMapping("/{id}")
    public RsData<Void> modify(
            @PathVariable Long id,
            @Valid @RequestBody PostModifyReqBody reqBody
            ) {
        Post post = postService.getPost(id);

        postService.update(post, reqBody.title(), reqBody.content());

        return new RsData<>("200-2", "%d번 게시글이 수정되었습니다.".formatted(id));
    }
}