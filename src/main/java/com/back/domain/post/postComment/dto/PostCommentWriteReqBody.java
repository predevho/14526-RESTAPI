package com.back.domain.post.postComment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostCommentWriteReqBody (
        @NotBlank
        @Size(min = 2, max = 2000)
        String content
){
}
