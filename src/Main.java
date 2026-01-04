public class Main {
    public static void main(String[] args) {

        int clientsAmount = 200; //сумма на счету клиента
        int addAmount = 1500; //сумма пополнения

        int bonus;
        int totalAmount;
        if (addAmount > 1000) { //при пополнении на 1000руб ровно бонусы не начисляются, по условию "более чем на 1000 рублей"
            bonus = addAmount / 100;
            totalAmount = clientsAmount + +addAmount + bonus;
        } else {
            bonus = 0;
            totalAmount = clientsAmount + addAmount;
        }

        System.out.println("Итоговая сумма на счету клиента: " + totalAmount + " руб.");
        System.out.println("Бонусов начислено: " + bonus + " руб.");

    }
}
