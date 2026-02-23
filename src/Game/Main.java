package Game;

import alishev_lesson.Lesson10.Switch;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Main {

    public static ArrayList<String> words = new ArrayList<>();

    public static Random random = new Random();

    public static int counter = 0;

    public static ArrayList<Character> guessedWord = new ArrayList<>();

    public static ArrayList<Character> hiddenWord = new ArrayList<>();

    public static ArrayList<String> letter = new ArrayList<>();

    private static String wordriddle;


    public static void menuHello() {

        // сделать меню.
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("     ┌──────────────┐");
        System.out.println("     │   ВИСЕЛИЦА   │      ");
        System.out.println("     └──────────────┘    ");
        System.out.println("  Добро пожаловать в игру!");
        System.out.println();
        System.out.println("           МЕНЮ      ");
        System.out.println();
        System.out.println("   1.Начать новую игру.  ");
        System.out.println("     2.Выйти из игры.   ");
        System.out.println();

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("   Отлично, тогда начнем. ");
                break;
            case 2:
                System.out.println("  Увидимся в следующий раз!");
                break;
            case 3:
                break;
            default:
                System.out.println("Неверный выбор!");

                scanner.close();
        }

    }


    public static void initDictionary() {

        words.add("Хлеб");
        words.add("Банан");
        words.add("Луна");
        words.add("Стул");
        words.add("Дуб");
        words.add("Слон");
        words.add("Врач");
        words.add("Шкаф");


    }

    public static String getRandomWord() {
        String word = words.get(random.nextInt(words.size() - 1));
        return word;
    }

    public static void increaseErrorCounter() {
        counter++;


        while (true) {
            if (counter == 1) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |    " +
                                "\n__|________ " +
                                "\n|       |");


            } else if (counter == 2) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |     (_) " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |    " +
                                "\n__|________ " +
                                "\n|       |");

            } else if (counter == 3) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |     (_) " +
                                "\n  |     _|_ " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |    " +
                                "\n__|________ " +
                                "\n|       |");


            } else if (counter == 4) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |     (_) " +
                                "\n  |     _|_ " +
                                "\n  |    / | \\ " +
                                "\n  |   " +
                                "\n  |   " +
                                "\n  |    " +
                                "\n__|________ " +
                                "\n|       |");

            } else if (counter == 5) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |     (_) " +
                                "\n  |     _|_ " +
                                "\n  |    / | \\ " +
                                "\n  |      | " +
                                "\n  |   " +
                                "\n  |    " +
                                "\n__|________ " +
                                "\n|       |");

            } else if (counter == 6) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |     (_) " +
                                "\n  |     _|_ " +
                                "\n  |    / | \\ " +
                                "\n  |      | " +
                                "\n  |     / \\" +
                                "\n  |    " +
                                "\n__|________ " +
                                "\n|       |");

            } else if (counter == 7) {
                System.out.println
                        ("\n  ________" +
                                "\n  |/     |" +
                                "\n  |     (_) " +
                                "\n  |     _|_ " +
                                "\n  |    / | \\ " +
                                "\n  |      | " +
                                "\n  |     / \\" +
                                "\n  |    /   \\  " +
                                "\n__|________ " +
                                "\n|       |");


            }

            break;

        }
    }

    public static void splitWord(String word) {
        ArrayList<Character> array = new ArrayList<>();
        for (char ch : word.toCharArray()) {
            array.add(ch);
        }
        hiddenWord = array;
    }


    public static void checkLetter() {
        Scanner scanner = new Scanner(System.in);

        String word = scanner.nextLine();

        Pattern pattern = Pattern.compile("[a-zA-Z]");
        Pattern pattern1 = Pattern.compile("[0-9]");
        Matcher matcher = pattern.matcher(word);
        Matcher matcher1 = pattern1.matcher(word);


        if (matcher1.matches()) {
            System.out.println("Некорректный ввод");
            return;

        }

        if (matcher.matches()) {
            System.out.println("Некорректный ввод");
            return;
        }


        if (word.length() != 1) {
            System.out.println("Некорректный ввод");
            checkLetter();

            return;
        }

        for (char x : hiddenWord) {
            if (word.equalsIgnoreCase(String.valueOf(x))) {
                System.out.println(" " + x);
                guessedWord.add(x);
                return;

            }

        }
        if (letter.contains(word)) {
            System.out.println("Вы повторно ввели неверную букву.");

            return;
        }

        letter.add(word);

        increaseErrorCounter();

    }


    public static boolean checkGameWon() {
        List<Character> sortHiden = new ArrayList<>(hiddenWord);
        List<Character> sortGuesse = new ArrayList<>(guessedWord);

        Collections.sort(sortHiden);
        Collections.sort(sortGuesse);


        return sortHiden.equals(sortGuesse);

    }


    public static void startGame() {


        initDictionary();
        String wordriddle = getRandomWord();
        splitWord(wordriddle);

        while (true) {

            checkLetter();
            if (checkGameWon()) {
                System.out.println("Вы выйграли!");

            break;

            } else if (counter == 8) {
                System.out.println("Вы проиграли!");

                break;

            }



        }

        restart();

    }


    public static void restart () {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1.Новая игра");
        System.out.println("2.Выход");
        int coice = scanner.nextInt();

        while (true) {
                if(coice == 1) {
                    System.out.println("Введите букву...");
                    clearGameData();
                    startGame();

                    break;
                } else if (coice == 2) {
                    System.out.println("До встречи");
                    break;
            }

                }


    }


    public static void clearGameData () {
        counter = 0;
        letter.clear();
        hiddenWord.clear();
        guessedWord.clear();

    }


        public class Test {
            public static void main(String[] args) {

                    menuHello();
                    startGame();




            }
        }
    }

















