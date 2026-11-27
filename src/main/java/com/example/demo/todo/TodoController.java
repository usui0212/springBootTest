package com.example.demo.todo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

/**
 * Todo の CRUD（作成・取得・更新・削除）を行う REST API。
 *
 * <pre>
 *   GET    /api/todos             一覧（?done=true で絞り込み）
 *   GET    /api/todos/search?q=xx タイトル検索
 *   GET    /api/todos/{id}        1 件取得
 *   POST   /api/todos             登録
 *   PUT    /api/todos/{id}        更新
 *   DELETE /api/todos/{id}        削除
 * </pre>
 */
@RestController
@RequestMapping("/api/todos") // このクラスの全 URL の共通部分
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TodoResponse> list(@RequestParam(required = false) Boolean done) {
        // Stream で Todo → TodoResponse に変換
        return service.findAll(done).stream()
                .map(TodoResponse::from)
                .toList();
    }

    @GetMapping("/search")
    public List<TodoResponse> search(@RequestParam("q") String keyword) {
        return service.search(keyword).stream()
                .map(TodoResponse::from)
                .toList();
    }

    @GetMapping("/count")
    public long count(@RequestParam(required = false) Boolean done) {
        return service.count(done);
    }

    @GetMapping("/{id}")
    public TodoResponse get(@PathVariable Long id) {
        return TodoResponse.from(service.findById(id));
    }

    /**
     * 登録。
     * - @RequestBody: リクエストの JSON を TodoRequest に変換
     * - @Valid: TodoRequest のチェックルールを検証（NG なら 400）
     * - ResponseEntity: ステータスコードやヘッダーも細かく指定したいときに使う
     */
    @PostMapping
    public ResponseEntity<TodoResponse> create(@Valid @RequestBody TodoRequest request) {
        Todo saved = service.create(request);
        // 201 Created + Location ヘッダー（作成されたリソースの URL）を返すのが REST の作法
        return ResponseEntity
                .created(URI.create("/api/todos/" + saved.getId()))
                .body(TodoResponse.from(saved));
    }

    @PutMapping("/{id}")
    public TodoResponse update(@PathVariable Long id, @Valid @RequestBody TodoRequest request) {
        return TodoResponse.from(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content（本文なし）
    }
}
