package com.example.CAP.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@Setter
public class PostCreateRequestDto {

    @NotNull(message = "게시판을 선택해주세요")
    private Long boardId;

    @NotBlank(message = "제목을 입력해주세요")
    @Size(max = 200, message = "제목은 200자 이하여야 합니다")
    private String title;

    @NotBlank(message = "내용을 입력해주세요")
    private String content;

    private String postType;
    private String githubUrl;
    private String demoUrl;
    private String videoUrl;
    private String techTags;
}
