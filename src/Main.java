import java.util.Scanner;

public class Main {
    public static void main() {
        Shedule shedule = new Shedule();

        while (true) {
            int command = printMenu();

            switch (command) {
                case 1:
                    String addLine = getAdd();
                    String[] addArray = addLine.split(" ");
                    try{
                        shedule.add(Integer.parseInt(addArray[0]), Integer.parseInt(addArray[1]), addArray[2]);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    String printLine = getPrint();
                    try{
                        shedule.printDay(Integer.parseInt(printLine));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    String delLine = getDelete();
                    String[] delArray = delLine.split(" ");
                    try{
                        shedule.delete(Integer.parseInt(delArray[0]), Integer.parseInt(delArray[1]));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    shedule.printAll();
                    break;
                case 5:
                    String str = getTitle();
                    shedule.findTitle(str);
                    break;
                case 6:
                    shedule.printStats();
                    break;
                default:
                    System.out.println("Неизвестная команда.");
            }
        }
    }

    public static int printMenu() {
        Scanner in = new Scanner(System.in);

        System.out.println("""
                1) Добавить предмет в расписание
                2) Вывести расписание за день
                3) Удалить предмет из расписания
                4) Вывести расписание на всю неделю
                5) Найти предмет по названию
                6) Статистика за неделю
                """);
        System.out.print("Введите команду -> ");

        return in.nextInt();
    }

    public static String getAdd() {
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите через пробел номер дня недели, номер пары и предмет -> ");
        return in.nextLine();
    }

    public static String getDelete() {
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите через пробел номер дня недели, номер пары -> ");
        return in.nextLine();
    }

    public static String printAll() {
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите через пробел номер дня недели, номер пары -> ");
        return in.nextLine();
    }

    public static String getPrint() {
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите номер дня недели -> ");
        return in.nextLine();
    }

    public static String getTitle() {
        Scanner in = new Scanner(System.in);
        System.out.printf("Введите названия предмета -> ");
        return in.nextLine();
    }
}
