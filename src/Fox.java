import java.util.Scanner;
    // Класс Fox
public class Fox {
        // Свойства (поля)
        private String nickname;  // Кличка
        private String name;      // Название вида
        private String color;     // Цвет
        private String habitat;   // Среда обитания

        //Конструктор
        public Fox(String nickname, String name, String color, String habitat) {
            this.nickname = nickname;
            this.name = name;
            this.color = color;
            this.habitat = habitat;
        }

        // Геттеры и Сеттеры
        public String getNickname() {
            return nickname;
        }

        public void setNickname(String nickname) {
            this.nickname = nickname;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }

        public String getHabitat() {
            return habitat;
        }

        public void setHabitat(String habitat) {
            this.habitat = habitat;
        }

        public String toString() {
            return " Кличка: " + nickname +
                    ", Вид: " + name +
                    ", Цвет: " + color +
                    ", Среда обитания: " + habitat;
        }
        //  Действия лисы:

        // Лиса охотится
        public void hunt() {
            System.out.println("Лиса "+nickname+" вышла на охоту. Её среда обитания "+habitat+".");
            System.out.println(nickname+" поймала мышь. Ням-ням.");
        }
        // Лиса спит
        public void sleep() {
            System.out.println(nickname+" залезла в нору и уснула.");
        }
        // Лиса линяет
        public void molt() {
            System.out.println("Лиса "+nickname+" относится к виду "+name+". Её среда обитания "+habitat+". ");
            System.out.println("Зимой цвет теплой шубки - "+color+". Но летом шубка меняет цвет на серый.");
        }

        //  Главный метод
        public static void main(String[] args) {

            // Создание объектов клаccа Fox
            Fox myFox = new Fox("Алиса", "обычная лиса", "Рыжий", "Евразия, Северная Америка");
            Fox fennecFox = new Fox("Зури", "фенек", "светло-песочный", "пустыни Северной Африки");
            Fox arcticFox = new Fox("Полярный", "песец", "белый", "тундра, арктические побережья");

            // Вывод описания лис
            Scanner scanner = new Scanner(System.in);
            System.out.println(myFox);
            System.out.println(fennecFox);
            System.out.println(arcticFox);

            // Вызов действий
            myFox.hunt();
            arcticFox.molt();
            fennecFox.sleep();
        }
}

