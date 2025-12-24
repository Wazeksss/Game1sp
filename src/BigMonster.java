import java.util.Random;
import java.util.Scanner;

public class BigMonster extends Monster {
    private String image = "\uD83D\uDC79";
    private Random r = new Random();
    private int playerScore = 0;
    private int monsterScore = 0;

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("\n🤖 БОСС-МОНСТР: 'ANDROID DEVELOPER QUIZ!'");
        System.out.println("⚡ ПЕРВЫЙ ДО 3 ОЧКОВ ПОБЕЖДАЕТ!");
        System.out.println("📱 Уровень " + difficultGame + ": " + getQuestions(difficultGame) + " вопросов");

        playerScore = 0;
        monsterScore = 0;
        int totalQuestions = getQuestions(difficultGame);

        Scanner sc = new Scanner(System.in);

        for (int q = 1; q <= totalQuestions; q++) {
            AndroidQuestion question = getQuestionByDifficulty(difficultGame); // ✅ ПО УРОВНЮ!
            System.out.println("\n📱 ВОПРОС #" + q + " [" + playerScore + ":" + monsterScore + "]");
            System.out.println(question.text);

            System.out.print("✅ ДА / ❌ НЕТ: ");
            String answer = sc.next().toUpperCase();

            boolean playerCorrect = answer.equals(question.correctAnswer ? "ДА" : "НЕТ");

            // Монстр отвечает хуже на легких уровнях
            boolean monsterCorrect = r.nextDouble() < (0.4 + difficultGame * 0.1);

            if (playerCorrect) {
                playerScore++;
                System.out.print("✅ ТЫ ПРАВ! ");
            } else {
                System.out.print("❌ ОШИБКА! ");
            }

            if (monsterCorrect) {
                monsterScore++;
                System.out.println("🤖 Монстр тоже прав!");
            } else {
                System.out.println("🤖 Монстр ошибся!");
            }

            System.out.println("📊 СЧЕТ: " + playerScore + " : " + monsterScore);

            if (playerScore >= 3 || monsterScore >= 3) {
                break;
            }
        }

        if (playerScore >= 3) {
            System.out.println("🎉 ANDROID НИНДЗЯ! БОСС ПОБЕЖДЁН! 🏆📱");
            return true;
        } else {
            System.out.println("😈 БОСС: 'Ты еще новичок!'");
            return false;
        }
    }

    // ✅ ВОПРОСЫ РАЗДЕЛЕНЫ ПО УРОВНЯМ!
    private AndroidQuestion getQuestionByDifficulty(int difficultGame) {
        AndroidQuestion[] levelQuestions;

        switch (difficultGame) {
            case 1 -> levelQuestions = EASY_QUESTIONS;
            case 2 -> levelQuestions = MEDIUM_QUESTIONS;
            case 3, 4 -> levelQuestions = HARD_QUESTIONS;
            default -> levelQuestions = EXPERT_QUESTIONS;
        }

        return levelQuestions[r.nextInt(levelQuestions.length)];
    }

    private int getQuestions(int difficultGame) {
        return 4 + difficultGame;
    }

    // 🟢 ЛЕГКИЙ УРОВЕНЬ (1)
    private static AndroidQuestion[] EASY_QUESTIONS = {
            new AndroidQuestion("TextView используется для отображения текста", true),
            new AndroidQuestion("Button используется для кликов пользователя", true),
            new AndroidQuestion("EditText используется для ввода текста", true),
            new AndroidQuestion("ImageView используется для текста", false),
            new AndroidQuestion("LinearLayout размещает элементы в ряд/столбец", true),
            new AndroidQuestion("Activity - это экран приложения", true),
    };

    // 🟡 СРЕДНИЙ УРОВЕНЬ (2)
    private static AndroidQuestion[] MEDIUM_QUESTIONS = {
            new AndroidQuestion("RecyclerView используется для списков", true),
            new AndroidQuestion("ConstraintLayout - самый быстрый layout", false),
            new AndroidQuestion("onCreate вызывается первым в Activity", true),
            new AndroidQuestion("AndroidManifest.xml хранит разрешения", true),
            new AndroidQuestion("Intent используется для переходов между экранами", true),
            new AndroidQuestion("Log.d используется для отладки", true),
    };

    // 🔴 СЛОЖНЫЙ УРОВЕНЬ (3-4)
    private static AndroidQuestion[] HARD_QUESTIONS = {
            new AndroidQuestion("MVC = Model-View-Controller", true),
            new AndroidQuestion("MVVM = Model-View-ViewModel", true),
            new AndroidQuestion("LiveData автоматически обновляет UI", true),
            new AndroidQuestion("ViewModel сохраняется при повороте экрана", true),
            new AndroidQuestion("Room - ORM для SQLite", true),
            new AndroidQuestion("Coroutines работают только в главном потоке", false),
    };

    // 🟣 ЭКСПЕРТ (5)
    private static AndroidQuestion[] EXPERT_QUESTIONS = {
            new AndroidQuestion("Jetpack Compose заменяет XML layouts", true),
            new AndroidQuestion("Dagger Hilt - DI фреймворк", true),
            new AndroidQuestion("WorkManager для одноразовых задач", false),
            new AndroidQuestion("MVI = Model-View-Intent", true),
            new AndroidQuestion("Flow - холодный поток данных", true),
    };

    // 🎓 Класс вопроса
    private static class AndroidQuestion {
        final String text;
        final boolean correctAnswer;

        AndroidQuestion(String text, boolean correctAnswer) {
            this.text = text;
            this.correctAnswer = correctAnswer;
        }
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}
