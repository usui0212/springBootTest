package com.example.demo.todo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

/**
 * エンティティ = データベースのテーブル 1 行に対応するクラス。
 *
 * <p>@Entity を付けると JPA（Hibernate）が「todo」テーブルと対応付けてくれる。
 * 開発中はテーブルも自動で作成される（application.yml の ddl-auto 参照）。
 */
@Entity
public class Todo {

    @Id                                                 // 主キー
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID は DB が自動採番
    private Long id;

    @Column(nullable = false, length = 100)             // NOT NULL, 最大 100 文字
    private String title;

    private boolean done;

    private LocalDateTime createdAt;

    /** JPA が内部で使うための引数なしコンストラクタ（必須）。外からは使わせないので protected */
    protected Todo() {
    }

    public Todo(String title) {
        this.title = title;
        this.done = false;
        this.createdAt = LocalDateTime.now();
    }

    // ---- getter / setter ----
    // フィールドは private にして、必要な操作だけ公開する（カプセル化）

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
