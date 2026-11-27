package com.example.demo.basics;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.google.common.collect.Streams;

/**
 * Java の基本文法サンプル集（Spring は使っていません）。
 *
 * <p>
 * この main メソッドだけを単体で実行できます。
 * VS Code なら main の上に出る「Run」をクリック。
 */
public class JavaBasics {

    public static void main(String[] args) {

        List<String> list = List.of("Apple", "Banana", "Cherry");

        List<String> result = Streams.mapWithIndex(
                list.stream(),
                (val, i) -> i + ":" + val).toList();

        System.out.println(result);

        variablesAndTypes();
        controlFlow();
        classesAndInterfaces();
        collections();
        lambdaAndStream();
        optional();
        exceptions();
    }

    // ------------------------------------------------------------
    // 1. 変数と型
    // ------------------------------------------------------------
    static void variablesAndTypes() {
        System.out.println("=== 1. 変数と型 ===");

        int age = 20; // 整数（プリミティブ型）
        double price = 1980.5; // 小数
        boolean active = true; // 真偽値
        String name = "Taro"; // 文字列（参照型）
        var city = "Tokyo"; // var: 右辺から型を推論（ここでは String）

        // 文字列の連結と書式指定
        System.out.println(name + " は " + age + " 歳");
        System.out.printf("価格: %.1f 円, 有効: %b, 都市: %s%n", price, active, city);

        // テキストブロック（"""）で複数行の文字列を書ける
        String text = """
                複数行の
                文字列です
                """;
        System.out.print(text);
    }

    // ------------------------------------------------------------
    // 2. 制御構文（if / for / switch）
    // ------------------------------------------------------------
    static void controlFlow() {
        System.out.println("=== 2. 制御構文 ===");

        for (int i = 1; i <= 5; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " は偶数");
            } else {
                System.out.println(i + " は奇数");
            }
        }

        // switch 式: 値を返せる新しい書き方（-> を使うと break 不要）
        String day = "SAT";
        String type = switch (day) {
            case "SAT", "SUN" -> "休日";
            default -> "平日";
        };
        System.out.println(day + " は " + type);
    }

    // ------------------------------------------------------------
    // 3. クラス・インターフェース・record
    // ------------------------------------------------------------

    /** インターフェース: 「何ができるか」だけを決める約束事 */
    interface Animal {
        String name();

        String sound();

        // default メソッド: インターフェースに実装を持たせられる
        default String introduce() {
            return name() + " は「" + sound() + "」と鳴く";
        }
    }

    /**
     * record: データを保持するだけのクラスを短く書ける（Java 16+）。
     * コンストラクタ・getter（name()）・equals・hashCode・toString が自動生成される。
     */
    record Dog(String name) implements Animal {
        @Override
        public String sound() {
            return "ワン";
        }
    }

    record Cat(String name) implements Animal {
        @Override
        public String sound() {
            return "ニャー";
        }
    }

    static void classesAndInterfaces() {
        System.out.println("=== 3. クラスとインターフェース ===");

        // 型は Animal でも、実際に呼ばれるのは各クラスの実装（ポリモーフィズム）
        List<Animal> animals = List.of(new Dog("ポチ"), new Cat("タマ"));
        for (Animal a : animals) {
            System.out.println(a.introduce());
        }
        System.out.println(new Dog("ポチ")); // record の toString → Dog[name=ポチ]
    }

    // ------------------------------------------------------------
    // 4. コレクション（List / Map）
    // ------------------------------------------------------------
    static void collections() {
        System.out.println("=== 4. コレクション ===");

        // List.of / Map.of は変更不可のコレクションを作る
        List<String> fruits = List.of("apple", "banana", "cherry");
        System.out.println("先頭: " + fruits.get(0) + ", 件数: " + fruits.size());

        Map<String, Integer> stock = Map.of("apple", 3, "banana", 0);
        // getOrDefault: キーが無いときの値を指定できる
        System.out.println("cherry の在庫: " + stock.getOrDefault("cherry", -1));
    }

    // ------------------------------------------------------------
    // 5. ラムダ式と Stream API
    // ------------------------------------------------------------
    record Person(String name, int age) {
    }

    static void lambdaAndStream() {
        System.out.println("=== 5. ラムダと Stream ===");

        List<Person> people = List.of(
                new Person("Sato", 25),
                new Person("Suzuki", 17),
                new Person("Tanaka", 32));

        // filter(絞り込み) → map(変換) → toList(集める)
        List<String> adults = people.stream()
                .filter(p -> p.age() >= 20) // ラムダ式: 引数 -> 処理
                .map(Person::name) // メソッド参照: p -> p.name() と同じ
                .toList();
        System.out.println("成人: " + adults);

        // 集計
        double avg = people.stream().mapToInt(Person::age).average().orElse(0);
        System.out.println("平均年齢: " + avg);

        // グループ化: 成人かどうかで分ける
        Map<Boolean, List<String>> grouped = people.stream()
                .collect(Collectors.partitioningBy(
                        p -> p.age() >= 20,
                        Collectors.mapping(Person::name, Collectors.toList())));
        System.out.println("成人/未成年: " + grouped);
    }

    // ------------------------------------------------------------
    // 6. Optional（null を安全に扱う）
    // ------------------------------------------------------------
    static Optional<String> findNickname(String name) {
        // 見つからない可能性があるときは null ではなく Optional を返す
        return "Taro".equals(name) ? Optional.of("たろちゃん") : Optional.empty();
    }

    static void optional() {
        System.out.println("=== 6. Optional ===");
        System.out.println(findNickname("Taro").orElse("なし"));
        System.out.println(findNickname("Jiro").orElse("なし"));
        findNickname("Taro").ifPresent(n -> System.out.println("あだ名あり: " + n));
    }

    // ------------------------------------------------------------
    // 7. 例外処理
    // ------------------------------------------------------------
    static void exceptions() {
        System.out.println("=== 7. 例外処理 ===");
        try {
            int n = Integer.parseInt("abc"); // 数値でないので例外が発生
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("変換失敗: " + e.getMessage());
        } finally {
            System.out.println("finally は必ず実行される");
        }
    }
}
