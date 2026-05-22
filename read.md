RsData
조회 API에서는 보통은 사용되지 않는다.

조회 API를 제외한 나머지 API 구현에는 거의 사용된다.

사용형태 1 : RsData<Void> : 단순히 성공/실패 여부만 알려주는 경우

사용형태 2 : RsData<PostDto> : 간단한 데이터와 함께 알려주는 경우

사용형태 2-2 : RsData<List<PostDto>> : 간단한 데이터와 함께 알려주는 경우

사용형태 3 : RsData<PostWriteResBody> : 특정 액션 메서드의 응답 데이터가 2개 이상이어서 PostWriteResBody를 만들고 RsData에 담아서 리턴하는 경우

사용형태 3-2 : RsData<PostModifyResBody> : 특정 액션 메서드의 응답 데이터가 2개 이상이어서 PostModifyResBody를 만들고 RsData에 담아서 리턴하는 경우

엔티티 DTO
엔티티를 외부에 노출하지 않기 위해서 사용

사용형태 1 : PostDto, MemberDto

사용형태 2 : PostWithContentDto, MemberWithUsernameDto

액션 메서드 입력 데이터 DTO
사용형태 1 : PostWriteReqBody, PostModifyReqBody, PostCommentWriteReqBody, PostCommentModifyReqBody

JSON으로 입력받는다면 만들어야 한다.

액션 메서드 응답 데이터 DTO
사용형태 1 : PostWriteResBody, PostModifyResBody, PostCommentWriteResBody, PostCommentModifyResBody

꼭 필요할 때만 만들자.