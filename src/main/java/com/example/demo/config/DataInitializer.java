package com.example.demo.config;

import com.example.demo.todo.TodoRequest;
import com.example.demo.todo.TodoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 起動時に初期データを投入する設定クラス。
 *
 * <p>@Configuration のクラスに @Bean メソッドを書くと、
 * その戻り値が Spring 管理のオブジェクト（Bean）として登録される。
 *
 * <p>CommandLineRunner 型の Bean は「アプリ起動完了直後」に 1 回実行される。
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(TodoService todoService) {
        // CommandLineRunner は抽象メソッドが 1 つだけのインターフェースなのでラムダで書ける
        return args -> {
            todoService.create(new TodoRequest("Java の基本文法を読む", true));
            todoService.create(new TodoRequest("REST API を curl で叩いてみる", false));
            todoService.create(new TodoRequest("テストコードを書いてみる", false));
        };
    }
}
