package com.example.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * application.yml の「app:」以下の設定値を受け取るクラス。
 *
 * <p>例: app.greeting → greeting, app.heartbeat-interval-ms → heartbeatIntervalMs
 * （ケバブケースは自動でキャメルケースに変換される）
 *
 * <p>DemoApplication の @ConfigurationPropertiesScan により自動で Bean 登録され、
 * 他のクラスのコンストラクタで受け取って使えます。
 */
@ConfigurationProperties(prefix = "app")
public record AppProperties(
        String greeting,
        long heartbeatIntervalMs) {
}
