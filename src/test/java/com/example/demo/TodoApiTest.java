package com.example.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * API の動作確認テスト（JUnit 5 + MockMvc）。
 *
 * <ul>
 *   <li>@SpringBootTest      … アプリ全体を起動してテストする</li>
 *   <li>@AutoConfigureMockMvc … 実際にサーバーを立てずに HTTP リクエストを模擬できる MockMvc を用意</li>
 * </ul>
 * 実行: mvn test（または VS Code のテストボタン）
 */
@SpringBootTest
@AutoConfigureMockMvc
class TodoApiTest {

    @Autowired // テストクラスではフィールドに @Autowired で注入するのが手軽
    MockMvc mockMvc;

    @Test
    @DisplayName("GET /hello で挨拶が返る")
    void hello() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("こんにちは, Spring Boot!"));
    }

    @Test
    @DisplayName("GET /hello/{name} で JSON が返る")
    void helloPath() throws Exception {
        mockMvc.perform(get("/hello/Taro"))
                .andExpect(status().isOk())
                // jsonPath で JSON の中身を検証（$ はルートを表す）
                .andExpect(jsonPath("$.message").value("こんにちは, Taro!"));
    }

    @Test
    @DisplayName("Todo を登録すると 201 と Location ヘッダーが返る")
    void createTodo() throws Exception {
        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title": "テストで登録", "done": false}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", startsWith("/api/todos/")))
                .andExpect(jsonPath("$.title").value("テストで登録"))
                .andExpect(jsonPath("$.done").value(false));
    }

    @Test
    @DisplayName("タイトルが空だと 400 とエラー内容が返る")
    void createTodoValidationError() throws Exception {
        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"title": ""}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.title").value("タイトルは必須です"));
    }

    @Test
    @DisplayName("存在しない ID は 404 が返る")
    void notFound() throws Exception {
        mockMvc.perform(get("/api/todos/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Todo が見つかりません: id=9999"));
    }
}
