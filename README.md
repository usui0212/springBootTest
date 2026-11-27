# Java / Spring Boot 学習プロジェクト

Todo アプリを題材に、Spring Boot のよく使う機能を 1 つずつ小さく試せるようにしたプロジェクトです。

## 1. 準備

| 必要なもの | 入手方法 |
|---|---|
| JDK 21 | [Eclipse Temurin 21](https://adoptium.net/) をインストール（「JAVA_HOME を設定」にチェック） |
| VS Code 拡張 | 「Extension Pack for Java」と「Spring Boot Extension Pack」 |
| Maven（任意） | VS Code だけで動かすなら不要。コマンドで動かしたい場合は [Maven](https://maven.apache.org/download.cgi) を入れる |

## 2. 動かし方

- **VS Code**: `DemoApplication.java` を開き、`main` の上の **Run** をクリック
- **コマンド**: `mvn spring-boot:run`
- **テスト**: `mvn test`（または VS Code の「テスト」タブ）

起動したら次の URL をブラウザで開いてみてください。

| URL | 内容 |
|---|---|
| http://localhost:8080/hello | 文字列を返す一番シンプルな API |
| http://localhost:8080/hello/Taro | パス変数 → JSON |
| http://localhost:8080/greet?name=Hanako | クエリパラメータ → JSON |
| http://localhost:8080/api/todos | Todo 一覧（JSON） |
| http://localhost:8080/todos | Todo 画面（HTML） |
| http://localhost:8080/h2-console | DB の中身を見る（JDBC URL: `jdbc:h2:mem:studydb`） |

### API を叩いてみる（PowerShell では `curl.exe` と書く）

```powershell
# 登録
curl.exe -X POST localhost:8080/api/todos -H "Content-Type: application/json" -d '{\"title\":\"勉強する\"}'
# 1 件取得 / 絞り込み / 検索
curl.exe localhost:8080/api/todos/1
curl.exe "localhost:8080/api/todos?done=false"
curl.exe "localhost:8080/api/todos/search?q=Java"
# 更新
curl.exe -X PUT localhost:8080/api/todos/1 -H "Content-Type: application/json" -d '{\"title\":\"更新した\",\"done\":true}'
# 削除
curl.exe -X DELETE localhost:8080/api/todos/1
# わざとエラー（400 / 404）
curl.exe -X POST localhost:8080/api/todos -H "Content-Type: application/json" -d '{\"title\":\"\"}'
curl.exe localhost:8080/api/todos/999
```

## 3. おすすめの読む順番

| # | ファイル | 学べること |
|---|---|---|
| 1 | `basics/JavaBasics.java` | Java の基本文法（変数・制御構文・record・インターフェース・Stream・Optional・例外）。単体で実行可 |
| 2 | `DemoApplication.java` | Spring Boot の起動、`@SpringBootApplication` |
| 3 | `hello/HelloController.java` | REST API の基本（`@GetMapping`, パス変数, クエリパラメータ）、DI |
| 4 | `resources/application.yml`<br>`config/AppProperties.java` | 設定ファイルと、その値をクラスで受け取る方法 |
| 5 | `todo/Todo.java`<br>`todo/TodoRepository.java` | エンティティと DB アクセス（JPA） |
| 6 | `todo/TodoService.java` | 業務ロジック層、トランザクション、ログ出力 |
| 7 | `todo/TodoRequest.java` / `TodoResponse.java` | DTO と入力チェック（Bean Validation） |
| 8 | `todo/TodoController.java` | CRUD API、ステータスコードの返し方 |
| 9 | `common/GlobalExceptionHandler.java` | 例外を 1 か所でまとめて処理 |
| 10 | `config/DataInitializer.java` | `@Bean` と起動時処理 |
| 11 | `schedule/HeartbeatTask.java` | 定期実行（`@Scheduled`） |
| 12 | `web/TodoPageController.java`<br>`templates/todos.html` | HTML 画面（Thymeleaf） |
| 13 | `test/.../TodoApiTest.java` | テストコード（JUnit 5 + MockMvc） |

## 4. 全体の構成

```
リクエスト
   │
   ▼
Controller   … HTTP の入口。リクエストを受けてレスポンスを返す（todo/TodoController）
   │
   ▼
Service      … 業務ロジック。トランザクションの単位（todo/TodoService）
   │
   ▼
Repository   … DB アクセス（todo/TodoRepository）
   │
   ▼
Database     … H2（メモリ上の DB）
```

## 5. 練習課題

慣れてきたら、コードを改造してみましょう。

1. `Todo` に「期限（`LocalDate dueDate`）」を追加して、API と画面に表示する
2. `TodoRepository` に「期限が今日より前の未完了 Todo」を探すメソッドを追加する
3. `HeartbeatTask` で、期限切れの Todo をログに出す
4. 追加した機能のテストを `TodoApiTest` に書く
