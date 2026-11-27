package com.example.demo.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 登録・更新リクエストの JSON を受け取るクラス（DTO: Data Transfer Object）。
 *
 * <p>例: {"title": "牛乳を買う", "done": false}
 *
 * <p>アノテーションで入力チェックのルールを宣言する。
 * Controller で @Valid を付けると、ルール違反時に自動でエラー（400）になる。
 */
public record TodoRequest(
        @NotBlank(message = "タイトルは必須です")
        @Size(max = 100, message = "タイトルは100文字以内で入力してください")
        String title,

        boolean done) {
}
