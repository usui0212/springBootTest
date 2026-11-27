package com.example.demo.schedule;

import com.example.demo.todo.TodoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 定期実行（スケジューラ）の例。
 *
 * <p>DemoApplication の @EnableScheduling が有効なので、
 * @Scheduled を付けたメソッドが自動で定期的に呼ばれる。
 *
 * <p>@Component = 「このクラスを Spring に管理させる」印。
 * （@Service / @Controller なども中身は @Component の仲間）
 */
@Component
public class HeartbeatTask {

    private static final Logger log = LoggerFactory.getLogger(HeartbeatTask.class);

    private final TodoService todoService;

    public HeartbeatTask(TodoService todoService) {
        this.todoService = todoService;
    }

    /**
     * application.yml の app.heartbeat-interval-ms ごとに実行。
     * ${...} で設定ファイルの値を参照できる。
     * 他にも cron = "0 0 9 * * *"（毎朝 9 時）のような書き方もできる。
     */
    @Scheduled(fixedRateString = "${app.heartbeat-interval-ms}")
    public void reportUnfinished() {
        int count = todoService.findAll(false).size();
        log.info("[定期実行] 未完了の Todo は {} 件です", count);
    }
}
