import java.util.Scanner;

public class GymManager {



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hall hall = new Hall(false, 0);

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("Введите команду:\n" +
                    "1. Открыть зал\n" +
                    "2. Закрыть зал\n" +
                    "3. Добавить тренера\n" +
                    "4. Выйти из программы\n");

            int selection = scanner.nextInt();

            switch (selection) {
                case 1:
                    hall.open();
                    break;
                case 2:
                    hall.close();
                    break;
                case 3:
                    Coach coach = new Coach();
                    System.out.println("Введите имя: ");
                    coach.setFirstName(scanner.next());
                    System.out.println("Введите фамилию: ");
                    coach.setFamilyName(scanner.next());
                    System.out.println("Введите день рождения: ");
                    coach.setBirthDate(scanner.nextInt());
                    System.out.println("Введите месяц рождения: ");
                    coach.setBirthMonth(scanner.nextInt());
                    System.out.println("Введите год рождения: ");
                    coach.setBirthYear(scanner.nextInt());
                    hall.addCoach(coach);
                    break;
                case 4:
                    System.out.println("Прорамма завершена. До свидания!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Команда не поддерживается");

            }


        }

    }


}
