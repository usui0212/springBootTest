package com.example.demo.todo;

import java.time.LocalDateTime;

/**
 * API のレスポンスとして返すクラス。
 *
 * <p>エンティティ（Todo）を直接返さずに DTO に詰め替えることで、
 * DB の構造を変えても API の形を守れる・余計な項目を外に出さずに済む。
 */
public record TodoResponse(Long id, String title, boolean done, LocalDateTime createdAt) {

    /** エンティティ → レスポンスへの変換（static ファクトリメソッド） */
    public static TodoResponse from(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getTitle(), todo.isDone(), todo.getCreatedAt());
    }
}
