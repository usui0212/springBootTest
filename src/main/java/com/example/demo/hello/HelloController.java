package com.example.demo.hello;

import com.example.demo.config.AppProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 一番シンプルな REST API の例。
 *
 * <p>@RestController を付けると、メソッドの戻り値がそのままレスポンスになる。
 * 文字列ならそのまま、オブジェクトなら JSON に自動変換される。
 */
@RestController
public class HelloController {

    /** レスポンス用のデータ。record は JSON {"message": ..., "time": ...} に変換される */
    public record HelloResponse(String message, LocalDateTime time) {
    }

    private final AppProperties props;

    /**
     * コンストラクタインジェクション（DI: 依存性の注入）。
     * Spring が AppProperties のインスタンスを自動で渡してくれる。
     * コンストラクタが 1 つだけなら @Autowired は省略可能。
     */
    public HelloController(AppProperties props) {
        this.props = props;
    }

    /** GET /hello → 文字列をそのまま返す */
    @GetMapping("/hello")
    public String hello() {
        return props.greeting() + ", Spring Boot!";
    }

    /**
     * パス変数の例。
     * GET /hello/Taro → {"message":"こんにちは, Taro!", ...}
     */
    @GetMapping("/hello/{name}")
    public HelloResponse helloPath(@PathVariable String name) {
        return new HelloResponse(props.greeting() + ", " + name + "!", LocalDateTime.now());
    }

    /**
     * クエリパラメータの例。
     * GET /greet?name=Hanako → {"message":"こんにちは, Hanako!", ...}
     * GET /greet             → name 省略時は defaultValue が使われる
     */
    @GetMapping("/greet")
    public HelloResponse greet(@RequestParam(defaultValue = "Guest") String name) {
        return new HelloResponse(props.greeting() + ", " + name + "!", LocalDateTime.now());
    }
}
