package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * アプリケーションの入口（エントリーポイント）。
 *
 * <p>@SpringBootApplication は次の 3 つをまとめたもの:
 * <ul>
 *   <li>@Configuration       … このクラスを設定クラスとして扱う</li>
 *   <li>@EnableAutoConfiguration … 依存ライブラリを見て自動で設定してくれる</li>
 *   <li>@ComponentScan       … このパッケージ以下の @Component 等を探して登録する</li>
 * </ul>
 */
@SpringBootApplication
@EnableScheduling            // @Scheduled（定期実行）を有効にする
@ConfigurationPropertiesScan // @ConfigurationProperties のクラスを自動登録する
public class DemoApplication {

    public static void main(String[] args) {
        // Spring を起動。組み込み Tomcat が立ち上がり http://localhost:8080 で待ち受ける
        SpringApplication.run(DemoApplication.class, args);
    }
}
