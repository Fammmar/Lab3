public class AnimalThread extends Thread {
    String name;      // имя животного (потока)
    int priority;     // приоритет потока (используется для определения важности)

    // Конструктор класса, принимает имя и приоритет
    public AnimalThread(String name, int priority){
        this.name = name;
        // Проверяем, что приоритет в пределах от 1 до 10, иначе ставим 5 по умолчанию
        if(priority > 0 && priority <= 10){
            this.priority = priority;
        } else {
            this.priority = 5;
        }
    }

    // Переопределяем метод run(), который выполняется при старте потока
    @Override
    public void run(){
        for(int i = 1; i <= 40; i++){  // цикл от 1 до 40 (имитация шагов "гонки")
            try {
                // Выводим в консоль имя и текущий шаг
                System.out.println(name + ": " + i);
                // Пауза в 100 миллисекунд, чтобы поток не бежал слишком быстро
                Thread.sleep(100);
            } catch (Exception e){
                // Обработка прерывания потока
                System.out.println("Поток прерван");
            }
        }
    }
}
