package com.back.domain.post.postComment.controller;

import com.back.domain.global.rsData.RsData;
import com.back.domain.post.post.entity.Post;
import com.back.domain.post.post.service.PostService;
import com.back.domain.post.postComment.dto.PostCommentDto;
import com.back.domain.post.postComment.dto.PostCommentModifyReqBody;
import com.back.domain.post.postComment.dto.PostCommentWriteReqBody;
import com.back.domain.post.postComment.entity.PostComment;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "ApiV1PostCommentController", description = "API 댓글 컨트롤러")
@RequestMapping("/api/v1/posts/{postId}/comments")
@RequiredArgsConstructor
@RestController
public class ApiV1PostCommentController {
    private final PostService postService;

    @Operation(summary = "댓글 다건조회")
    @Transactional(readOnly = true)
    @GetMapping
    public List<PostCommentDto> getItems(
            @PathVariable long postId
    ) {
        Post post = postService.findById(postId);

        return post
                .getComments()
                .stream()
                .map(PostCommentDto::new)
                .toList();
    }

    @Operation(summary = "댓글 단건조회")
    @Transactional(readOnly = true)
    @GetMapping("/{id}")
    public PostCommentDto getItem(
            @PathVariable long postId,
            @PathVariable long id
    ) {
        Post post = postService.findById(postId);

        PostComment postComment = post.findCommentById(id).get();

        return new PostCommentDto(postComment);
    }


    @Operation(summary = "댓글 삭제")
    @Transactional
    @DeleteMapping("/{id}")
    public RsData<Void> delete(
            @PathVariable long postId,
            @PathVariable long id
    ) {
        Post post = postService.findById(postId);

        PostComment postComment = post.findCommentById(id).get();

        postService.deleteComment(post, postComment);

        return new RsData<>("200-1", "%d번 댓글이 삭제되었습니다.".formatted(id));
    }


    @Operation(summary = "댓글 수정")
    @Transactional
    @PutMapping("/{id}")
    public RsData<Void> modify(
            @PathVariable long postId,
            @PathVariable long id,
            @Valid @RequestBody PostCommentModifyReqBody reqBody
    ) {
        Post post = postService.findById(postId);

        PostComment postComment = post.findCommentById(id).get();

        postService.modifyComment(postComment, reqBody.content());

        return new RsData<>(
                "200-1",
                "%d번 댓글이 수정되었습니다.".formatted(id)
        );
    }

    @Operation(summary = "댓글 작성")
    @Transactional
    @PostMapping
    public RsData<PostCommentDto> write(
            @PathVariable long postId,
            @Valid @RequestBody PostCommentWriteReqBody reqBody
    ) {
        Post post = postService.findById(postId);

        PostComment postComment = postService.createComment(post, reqBody.content());

        postService.flush();

        return new RsData<>(
                "201-1",
                "%d번 댓글이 작성되었습니다.".formatted(postComment.getId()),
                new PostCommentDto(postComment)
        );
    }

}