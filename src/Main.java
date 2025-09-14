public class Main {
    public static void main(String[] args) {
        // Переменная для стоимости билета
        int ticketPrice = 13676;

        // Переменная для количества рублей за одну милю
        int rublesPerMile = 20;

        // Рассчитываем количество бонусных миль
        int bonusMiles = ticketPrice / rublesPerMile;

        // Выводим результат на экран
        System.out.println("За билет стоимостью " + ticketPrice + " рублей");
        System.out.println("Начислено бонусных миль: " + bonusMiles);
    }
}