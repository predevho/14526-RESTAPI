package com.back.domain.global.rsData;

import com.back.domain.post.post.dto.PostDto;

public record ForPostRsData(String resultCode, String msg, PostDto data) {
}
