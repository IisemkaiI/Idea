package com.example.idea.data;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Idea.class}, version = 3, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract IdeaDao ideaDao();

    private static volatile AppDatabase INSTANCE;
    private static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "idea_db")
                            .addCallback(new RoomDatabase.Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    databaseWriteExecutor.execute(() -> {
                                        populateDb(INSTANCE.ideaDao());
                                    });
                                }
                            })
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static void populateDb(IdeaDao dao) {
        java.util.List<Idea> ideas = new java.util.ArrayList<>();

        Idea idea1 = new Idea();
        idea1.title = "Трекер привычек";
        idea1.shortDescription = "Отслеживание ежедневных ритуалов";
        idea1.fullDescription = "Приложение помогает формировать полезные привычки с помощью напоминаний и статистики. Поддерживает несколько категорий и визуализацию прогресса.";
        idea1.difficulty = 1;
        idea1.features = "[\"Создание привычек\", \"Отметка выполнения\", \"График прогресса\", \"Напоминания\"]";
        idea1.databaseSchema = "Habit(id, name, frequency), Log(id, habit_id, date)";
        idea1.technologies = "[\"Room\", \"RecyclerView\", \"MPAndroidChart\"]";
        idea1.estimatedTime = "2 недели";
        idea1.dateAdded = System.currentTimeMillis();
        ideas.add(idea1);

        Idea idea2 = new Idea();
        idea2.title = "Планировщик задач";
        idea2.shortDescription = "Учёт задач и дедлайнов";
        idea2.fullDescription = "Полноценный менеджер задач с категориями, приоритетами и напоминаниями. Позволяет отслеживать выполнение проектов.";
        idea2.difficulty = 2;
        idea2.features = "[\"CRUD задач\", \"Категории\", \"Напоминания\", \"Приоритеты\", \"Фильтры\"]";
        idea2.databaseSchema = "Task(id, title, due_date, priority), Category(id, name)";
        idea2.technologies = "[\"Room\", \"WorkManager\", \"RecyclerView\"]";
        idea2.estimatedTime = "3 недели";
        idea2.dateAdded = System.currentTimeMillis() + 1;
        ideas.add(idea2);

        Idea idea3 = new Idea();
        idea3.title = "Учёт расходов";
        idea3.shortDescription = "Финансовый дневник";
        idea3.fullDescription = "Приложение для отслеживания доходов и расходов с категориями, графиками и экспортом данных.";
        idea3.difficulty = 2;
        idea3.features = "[\"Добавление транзакций\", \"Категории\", \"Графики\", \"Экспорт CSV\", \"Бюджеты\"]";
        idea3.databaseSchema = "Transaction(id, amount, type, category_id, date)";
        idea3.technologies = "[\"Room\", \"MPAndroidChart\", \"RecyclerView\"]";
        idea3.estimatedTime = "3 недели";
        idea3.dateAdded = System.currentTimeMillis() + 2;
        ideas.add(idea3);

        Idea idea4 = new Idea();
        idea4.title = "Погодное приложение";
        idea4.shortDescription = "Прогноз погоды с API";
        idea4.fullDescription = "Показывает текущую погоду и прогноз на неделю с использованием OpenWeatherMap API. Определяет местоположение автоматически.";
        idea4.difficulty = 3;
        idea4.features = "[\"Текущая погода\", \"Прогноз на 7 дней\", \"Геолокация\", \"API запросы\", \"Карты\"]";
        idea4.databaseSchema = "WeatherCache(id, city, temp, humidity, date)";
        idea4.technologies = "[\"Retrofit\", \"Room\", \"Glide\", \"Location API\"]";
        idea4.estimatedTime = "4 недели";
        idea4.dateAdded = System.currentTimeMillis() + 3;
        ideas.add(idea4);

        Idea idea5 = new Idea();
        idea5.title = "Заметки с тегами";
        idea5.shortDescription = "Быстрые заметки";
        idea5.fullDescription = "Простое приложение для создания заметок с возможностью добавления тегов, поиска и цветных меток.";
        idea5.difficulty = 1;
        idea5.features = "[\"Создание заметок\", \"Теги\", \"Поиск\", \"Цветные метки\", \"Избранное\"]";
        idea5.databaseSchema = "Note(id, title, content, tags), Tag(id, name)";
        idea5.technologies = "[\"Room\", \"RecyclerView\"]";
        idea5.estimatedTime = "2 недели";
        idea5.dateAdded = System.currentTimeMillis() + 4;
        ideas.add(idea5);

        Idea idea6 = new Idea();
        idea6.title = "Трекер тренировок";
        idea6.shortDescription = "Дневник занятий спортом";
        idea6.fullDescription = "Приложение для записи тренировок, подходов, повторений и веса. Показывает прогресс по каждому упражнению.";
        idea6.difficulty = 2;
        idea6.features = "[\"Упражнения\", \"Подходы/повторения\", \"Прогресс\", \"Таймер отдыха\", \"Статистика\"]";
        idea6.databaseSchema = "Workout(id, date), Exercise(id, workout_id, name, sets, reps)";
        idea6.technologies = "[\"Room\", \"RecyclerView\", \"Charts\"]";
        idea6.estimatedTime = "3 недели";
        idea6.dateAdded = System.currentTimeMillis() + 5;
        ideas.add(idea6);


        Idea idea7 = new Idea();
        idea7.title = "Список покупок";
        idea7.shortDescription = "Шопинг-лист";
        idea7.fullDescription = "Приложение для составления списков покупок с категориями товаров и возможностью совместного использования.";
        idea7.difficulty = 1;
        idea7.features = "[\"Добавление товаров\", \"Категории\", \"Чекбоксы\", \"Сортировка\"]";
        idea7.databaseSchema = "ShoppingItem(id, name, category, is_bought)";
        idea7.technologies = "[\"Room\", \"RecyclerView\"]";
        idea7.estimatedTime = "1-2 недели";
        idea7.dateAdded = System.currentTimeMillis() + 6;
        ideas.add(idea7);


        Idea idea8 = new Idea();
        idea8.title = "Читательский дневник";
        idea8.shortDescription = "Учёт прочитанных книг";
        idea8.fullDescription = "Приложение для отслеживания прочитанных книг, оценок, заметок и списка желаемого.";
        idea8.difficulty = 2;
        idea8.features = "[\"Добавление книг\", \"Оценки\", \"Заметки\", \"Прогресс чтения\", \"Статистика\"]";
        idea8.databaseSchema = "Book(id, title, author, pages, rating, status)";
        idea8.technologies = "[\"Room\", \"RecyclerView\"]";
        idea8.estimatedTime = "2-3 недели";
        idea8.dateAdded = System.currentTimeMillis() + 7;
        ideas.add(idea8);


        Idea idea9 = new Idea();
        idea9.title = "Калькулятор калорий";
        idea9.shortDescription = "Подсчёт БЖУ";
        idea9.fullDescription = "Приложение для подсчёта калорий, белков, жиров и углеводов. База продуктов и готовых блюд.";
        idea9.difficulty = 3;
        idea9.features = "[\"База продуктов\", \"Подсчёт калорий\", \"Дневник питания\", \"Цели\", \"Графики\"]";
        idea9.databaseSchema = "Food(id, name, calories, protein, fat, carbs), DailyLog(id, date, food_id, amount)";
        idea9.technologies = "[\"Room\", \"RecyclerView\", \"Charts\"]";
        idea9.estimatedTime = "4 недели";
        idea9.dateAdded = System.currentTimeMillis() + 8;
        ideas.add(idea9);


        Idea idea10 = new Idea();
        idea10.title = "Викторина";
        idea10.shortDescription = "Игра-тест";
        idea10.shortDescription = "Приложение с вопросами и ответами по различным темам. Система очков и таблица лидеров.";
        idea10.difficulty = 2;
        idea10.features = "[\"Вопросы/ответы\", \"Таймер\", \"Очки\", \"Категории\", \"Рекорды\"]";
        idea10.databaseSchema = "Question(id, text, options, correct_answer), Score(id, name, points)";
        idea10.technologies = "[\"Room\", \"RecyclerView\", \"Handler\"]";
        idea10.estimatedTime = "2-3 недели";
        idea10.dateAdded = System.currentTimeMillis() + 9;
        ideas.add(idea10);

        Idea idea11 = new Idea();
        idea11.title = "Дневник сна";
        idea11.shortDescription = "Анализ качества сна";
        idea11.fullDescription = "Приложение для отслеживания времени засыпания, пробуждения и качества сна с рекомендациями.";
        idea11.difficulty = 2;
        idea11.features = "[\"Таймер сна\", \"Статистика\", \"Графики\", \"Советы\"]";
        idea11.databaseSchema = "SleepLog(id, date, sleep_time, wake_time, quality)";
        idea11.technologies = "[\"Room\", \"RecyclerView\", \"MPAndroidChart\"]";
        idea11.estimatedTime = "2-3 недели";
        idea11.dateAdded = System.currentTimeMillis() + 10;
        ideas.add(idea11);

        Idea idea12 = new Idea();
        idea12.title = "Трекер привычек пить воду";
        idea12.shortDescription = "Напоминания о воде";
        idea12.fullDescription = "Приложение помогает пить норму воды в день с гибкими напоминаниями и статистикой.";
        idea12.difficulty = 1;
        idea12.features = "[\"Норма воды\", \"Напоминания\", \"Статистика\", \"Виджеты\"]";
        idea12.databaseSchema = "WaterIntake(id, date, amount_ml)";
        idea12.technologies = "[\"Room\", \"WorkManager\", \"RecyclerView\"]";
        idea12.estimatedTime = "1-2 недели";
        idea12.dateAdded = System.currentTimeMillis() + 11;
        ideas.add(idea12);

        Idea idea13 = new Idea();
        idea13.title = "Менеджер подписок";
        idea13.shortDescription = "Учёт платных сервисов";
        idea13.shortDescription = "Приложение отслеживает все подписки (Netflix, Spotify) и предупреждает о списаниях.";
        idea13.difficulty = 2;
        idea13.features = "[\"Добавление подписок\", \"Напоминания\", \"Статистика расходов\", \"Валюты\"]";
        idea13.databaseSchema = "Subscription(id, name, price, cycle, next_payment)";
        idea13.technologies = "[\"Room\", \"WorkManager\", \"RecyclerView\"]";
        idea13.estimatedTime = "2-3 недели";
        idea13.dateAdded = System.currentTimeMillis() + 12;
        ideas.add(idea13);

        Idea idea14 = new Idea();
        idea14.title = "Конвертер величин";
        idea14.shortDescription = "Быстрые переводы единиц";
        idea14.fullDescription = "Конвертер для перевода между единицами измерения: длина, вес, температура, валюта.";
        idea14.difficulty = 1;
        idea14.features = "[\"Много категорий\", \"Оффлайн работа\", \"История\", \"Избранное\"]";
        idea14.databaseSchema = "ConversionLog(id, from_unit, to_unit, value, date)";
        idea14.technologies = "[\"Room\", \"RecyclerView\"]";
        idea14.estimatedTime = "1 неделя";
        idea14.dateAdded = System.currentTimeMillis() + 13;
        ideas.add(idea14);

        Idea idea15 = new Idea();
        idea15.title = "Список фильмов к просмотру";
        idea15.shortDescription = "Watchlist для кино";
        idea15.fullDescription = "Приложение для составления списка фильмов и сериалов с оценками и заметками.";
        idea15.difficulty = 2;
        idea15.features = "[\"Добавление фильмов\", \"Оценки\", \"Жанры\", \"Поиск по API\"]";
        idea15.databaseSchema = "Movie(id, title, genre, rating, status, note)";
        idea15.technologies = "[\"Room\", \"RecyclerView\", \"Retrofit\"]";
        idea15.estimatedTime = "2-3 недели";
        idea15.dateAdded = System.currentTimeMillis() + 14;
        ideas.add(idea15);

        Idea idea16 = new Idea();
        idea16.title = "Трекер настроения";
        idea16.shortDescription = "Эмоции по дням";
        idea16.fullDescription = "Ежедневный дневник настроения с тегами событий и визуальной статистикой.";
        idea16.difficulty = 2;
        idea16.features = "[\"Оценка настроения\", \"Теги событий\", \"Графики\", \"Экспорт\"]";
        idea16.databaseSchema = "MoodEntry(id, date, mood_score, tags, note)";
        idea16.technologies = "[\"Room\", \"MPAndroidChart\", \"RecyclerView\"]";
        idea16.estimatedTime = "2-3 недели";
        idea16.dateAdded = System.currentTimeMillis() + 15;
        ideas.add(idea16);

        Idea idea17 = new Idea();
        idea17.title = "Планировщик еды";
        idea17.shortDescription = "Меню на неделю";
        idea17.fullDescription = "Приложение для планирования рациона с рецептами и автоматическим списком покупок.";
        idea17.difficulty = 3;
        idea17.features = "[\"Планирование\", \"Рецепты\", \"Список покупок\", \"Калории\"]";
        idea17.databaseSchema = "MealPlan(id, date, meal_type, recipe_id), Recipe(id, title, ingredients)";
        idea17.technologies = "[\"Room\", \"RecyclerView\", \"Glide\"]";
        idea17.estimatedTime = "3-4 недели";
        idea17.dateAdded = System.currentTimeMillis() + 16;
        ideas.add(idea17);

        Idea idea18 = new Idea();
        idea18.title = "Трекер чтения книг";
        idea18.shortDescription = "Прогресс чтения";
        idea18.fullDescription = "Приложение для отслеживания прочитанных страниц, времени чтения и целей на год.";
        idea18.difficulty = 1;
        idea18.features = "[\"Прогресс книги\", \"Статистика\", \"Цели\", \"Заметки\"]";
        idea18.databaseSchema = "Book(id, title, total_pages, current_page, status)";
        idea18.technologies = "[\"Room\", \"RecyclerView\"]";
        idea18.estimatedTime = "1-2 недели";
        idea18.dateAdded = System.currentTimeMillis() + 17;
        ideas.add(idea18);

        Idea idea19 = new Idea();
        idea19.title = "Генератор случайных решений";
        idea19.shortDescription = "Не можешь выбрать?";
        idea19.fullDescription = "Приложение помогает принять решение: подбрось монетку, крути колесо, тяни жребий.";
        idea19.difficulty = 1;
        idea19.features = "[\"Монетка\", \"Колесо\", \"Список вариантов\", \"Анимации\"]";
        idea19.databaseSchema = "Decision(id, options_json, result, date)";
        idea19.technologies = "[\"Room\", \"RecyclerView\", \"ValueAnimator\"]";
        idea19.estimatedTime = "1 неделя";
        idea19.dateAdded = System.currentTimeMillis() + 18;
        ideas.add(idea19);

        Idea idea20 = new Idea();
        idea20.title = "Трекер личных финансов";
        idea20.shortDescription = "Бюджет и расходы";
        idea20.fullDescription = "Полноценный учёт финансов: доходы, расходы, категории, бюджеты и отчёты.";
        idea20.difficulty = 3;
        idea20.features = "[\"Транзакции\", \"Категории\", \"Бюджеты\", \"Графики\", \"Экспорт\"]";
        idea20.databaseSchema = "Transaction(id, amount, type, category_id, date, note)";
        idea20.technologies = "[\"Room\", \"MPAndroidChart\", \"RecyclerView\"]";
        idea20.estimatedTime = "4 недели";
        idea20.dateAdded = System.currentTimeMillis() + 19;
        ideas.add(idea20);

        dao.insertAll(ideas);
        Log.d("AppDatabase", "Добавлено " + ideas.size() + " идей в базу данных");
    }
}