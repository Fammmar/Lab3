public class Main {
    // Точка входа в программу
    public static void main(String[] args) {
        // Создаем объект RabbitAndTurtle с двумя потоками: кролик (priority 2) и черепаха (priority 7)
        RabbitAndTurtle rt = new RabbitAndTurtle(new AnimalThread("Rabbit", 2), new AnimalThread("Turtle", 7));
        // Запускаем гонку (запуск потоков)
        rt.go();
    }
}


