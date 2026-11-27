package com.example.demo.todo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * サービス = 業務ロジックを書く層。
 *
 * <p>典型的な 3 層構造:
 * <pre>
 *   Controller（HTTP の入口） → Service（業務ロジック） → Repository（DB アクセス）
 * </pre>
 * Controller は薄く保ち、処理の中身はここに書くのが基本。
 */
@Service
@Transactional(readOnly = true) // クラス内の全メソッドを読み取り専用トランザクションで実行
public class TodoService {

    // ログ出力用。System.out.println より柔軟（レベル分け・ファイル出力など）
    private static final Logger log = LoggerFactory.getLogger(TodoService.class);

    private final TodoRepository repository;

    // Repository をコンストラクタで受け取る（DI）
    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    /**
     * 一覧取得。done を指定すれば完了/未完了で絞り込む。
     * Boolean（大文字）は null を取れるので「指定なし」を表現できる。
     */
    public List<Todo> findAll(Boolean done) {
        return done == null ? repository.findAll() : repository.findByDone(done);
    }

    public List<Todo> search(String keyword) {
        return repository.findByTitleContaining(keyword);
    }

    public long count(Boolean done) {
        return done == null ? repository.count() : 0L;
    }

    /** 1 件取得。見つからなければ独自例外を投げる */
    public Todo findById(Long id) {
        // findById は Optional を返すので、無いときの処理を orElseThrow で書く
        return repository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    @Transactional // 書き込みがあるメソッドは readOnly を外す
    public Todo create(TodoRequest request) {
        Todo todo = new Todo(request.title());
        todo.setDone(request.done());
        Todo saved = repository.save(todo);
        log.info("Todo を登録しました: id={}, title={}", saved.getId(), saved.getTitle());
        return saved;
    }

    @Transactional
    public Todo update(Long id, TodoRequest request) {
        Todo todo = findById(id);
        // トランザクション内で取得したエンティティは、値を変えるだけで
        // メソッド終了時に自動で UPDATE される（ダーティチェック）
        todo.setTitle(request.title());
        todo.setDone(request.done());
        return todo;
    }

    @Transactional
    public void delete(Long id) {
        Todo todo = findById(id); // 存在チェックを兼ねる
        repository.delete(todo);
        log.info("Todo を削除しました: id={}", id);
    }
}
