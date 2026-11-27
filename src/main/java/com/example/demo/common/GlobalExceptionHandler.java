package com.example.demo.common;

import com.example.demo.todo.TodoNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * アプリ全体の例外をまとめて処理するクラス。
 *
 * <p>@RestControllerAdvice を付けると、どの Controller で起きた例外でもここで受け取れる。
 * 各 Controller に try-catch を書かずに済み、エラーレスポンスの形も統一できる。
 *
 * <p>ProblemDetail は RFC 9457 準拠のエラー形式:
 * {"status":404, "title":"Not Found", "detail":"..."}
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Todo が無い → 404 Not Found */
    @ExceptionHandler(TodoNotFoundException.class)
    public ProblemDetail handleNotFound(TodoNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    /** @Valid のチェックに失敗 → 400 Bad Request（どの項目がダメかも返す） */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException e) {
        // 例: {"title": "タイトルは必須です"}
        Map<String, String> errors = e.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        fe -> fe.getField(),
                        fe -> fe.getDefaultMessage(),
                        (first, second) -> first)); // 同じ項目に複数エラーがあれば先勝ち

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "入力内容に誤りがあります");
        problem.setProperty("errors", errors); // 独自の項目を追加できる
        return problem;
    }
}
