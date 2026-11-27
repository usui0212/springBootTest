package com.example.demo.todo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * リポジトリ = データベースへのアクセスを担当する層。
 *
 * <p>JpaRepository&lt;エンティティ, 主キーの型&gt; を継承するだけで、
 * save / findById / findAll / deleteById などが<b>実装なしで</b>使える。
 */
public interface TodoRepository extends JpaRepository<Todo, Long> {

    /**
     * メソッド名から SQL を自動生成してくれる（クエリメソッド）。
     * → SELECT * FROM todo WHERE done = ?
     */
    List<Todo> findByDone(boolean done);

    /**
     * → SELECT * FROM todo WHERE title LIKE '%keyword%'
     */
    List<Todo> findByTitleContaining(String keyword);
}
