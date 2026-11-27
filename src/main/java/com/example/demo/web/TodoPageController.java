package com.example.demo.web;

import com.example.demo.todo.TodoRequest;
import com.example.demo.todo.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * HTML 画面を返すコントローラ（Thymeleaf 使用）。
 *
 * <p>@RestController との違い:
 * <ul>
 *   <li>@RestController … 戻り値を JSON などの「データ」として返す</li>
 *   <li>@Controller     … 戻り値を「テンプレート名」として扱い、HTML を組み立てて返す</li>
 * </ul>
 * テンプレートは src/main/resources/templates/ に置く。
 */
@Controller
public class TodoPageController {

    private final TodoService service;

    public TodoPageController(TodoService service) {
        this.service = service;
    }

    /** GET /todos → templates/todos.html を表示 */
    @GetMapping("/todos")
    public String list(Model model) {
        // Model に入れた値はテンプレートから ${todos} で参照できる
        model.addAttribute("todos", service.findAll(null));
        return "todos";
    }

    /** フォームからの登録（<form method="post">） */
    @PostMapping("/todos")
    public String add(@RequestParam String title) {
        if (!title.isBlank()) {
            service.create(new TodoRequest(title, false));
        }
        // 処理後は一覧へリダイレクト（PRG パターン: リロードによる二重送信を防ぐ）
        return "redirect:/todos";
    }

    /** 完了/未完了の切り替え */
    @PostMapping("/todos/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        var todo = service.findById(id);
        service.update(id, new TodoRequest(todo.getTitle(), !todo.isDone()));
        return "redirect:/todos";
    }

    @PostMapping("/todos/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/todos";
    }
}
