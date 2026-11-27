package com.example.demo.todo;

/**
 * 指定した ID の Todo が存在しないときに投げる独自例外。
 *
 * <p>RuntimeException を継承しているので、throws 宣言なしで投げられる（非チェック例外）。
 * この例外は GlobalExceptionHandler で捕まえて 404 レスポンスに変換する。
 */
public class TodoNotFoundException extends RuntimeException {

    public TodoNotFoundException(Long id) {
        super("Todo が見つかりません: id=" + id);
    }
}
