public class RabbitAndTurtle {
    AnimalThread rabbit;  // объект-поток "кролик"
    AnimalThread turtle;  // объект-поток "черепаха"

    // Конструктор класса принимает два потока и сохраняет их
    public RabbitAndTurtle(AnimalThread rabbit, AnimalThread turtle){
        this.rabbit = rabbit;
        this.turtle = turtle;
    }

    // Метод запускает оба потока
    public void go(){
        rabbit.start();  // запускаем поток "кролика"
        turtle.start();  // запускаем поток "черепахи"
    }
}


/*
- Класс AnimalThread описывает поток с именем и приоритетом, который выводит свои номера от 1 до 40 с задержкой.
- Класс RabbitAndTurtle содержит два таких потока и запускает их одновременно.
- В Main создается объект гонки с двумя потоками и запускается.
 */


