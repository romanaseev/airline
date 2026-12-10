# Система бронирования авиабилетов

Консольная программа на Java: выбор маршрута, покупка и возврат билета у трёх авиакомпаний.

## Запуск

Нужен JDK 17 или новее. В папке с файлами:

```bash
javac *.java
java Main
```

## Меню

1. Показать все рейсы
2. Выбрать маршрут и купить билет (откуда → куда → рейс → ФИО и паспорт)
3. Мои билеты
4. Вернуть билет
0. Выход (во вложенных списках 0 - назад)

Данные хранятся в памяти и пропадают после выхода.

## Классы

| Класс                              | Что делает                                            |
| ---------------------------------- | ----------------------------------------------------- |
| `Main`                             | Меню и ввод пользователя                              |
| `BookingFacade`                    | Фасад: всё, что можно сделать в системе               |
| `Airline`                          | Абстрактная авиакомпания с шаблонным методом `book()` |
| `Aeroflot`, `S7Airlines`, `Pobeda` | Конкретные авиакомпании                               |
| `Flight`                           | Рейс и количество мест                                |
| `Ticket`                           | Купленный билет                                       |
| `Passenger`                        | Пассажир                                              |

## Паттерн «Шаблонный метод»

`Airline.book()` задаёт один порядок бронирования для всех компаний:

1. проверить, есть ли места;
2. занять место;
3. рассчитать цену - `calculatePrice()`;
4. оформить билет с номером - `getCode()`.

Метод объявлен `final`, поэтому наследник не может поменять порядок шагов. Он переопределяет только сами шаги:

| Компания    | Цена               | Возврат | Код |
| ----------- | ------------------ | ------- | --- |
| Аэрофлот    | базовая + 500 руб. | 90%     | SU  |
| S7 Airlines | базовая            | 80%     | S7  |
| Победа      | базовая − 20%      | 50%     | DP  |

Чтобы добавить новую компанию, нужно создать наследника `Airline`, реализовать четыре метода и добавить его в конструктор `BookingFacade`. Код бронирования и меню менять не нужно.

## Паттерн «Фасад»

`Main` вызывает только простые методы `BookingFacade`: `findFlights()`, `buyTicket()`, `returnTicket()` и другие. Поиск нужной авиакомпании, создание пассажира, шаги бронирования и хранение билетов скрыты внутри.

## Принципы ООП

- **Инкапсуляция** - поля `private`, состояние меняется только через методы.
- **Наследование** - три компании наследуют `Airline`.
- **Полиморфизм** - фасад вызывает `book()` и `refund()` у `Airline`, а цена и возврат считаются по правилам конкретной компании.
- **Абстракция** - `Airline` описывает, что должна уметь любая компания.

## UML-диаграмма классов

![UML](uml.png)

`-` приватный, `+` публичный, `#` protected (виден наследникам).

| Связь                             | Где                                                                           |
| --------------------------------- | ----------------------------------------------------------------------------- |
| Наследование (пустой треугольник) | `Aeroflot`, `S7Airlines`, `Pobeda` → `Airline`                                |
| Композиция (закрашенный ромб)     | `BookingFacade` создаёт `Airline`, `Airline` создаёт `Flight`                 |
| Агрегация (пустой ромб)           | `BookingFacade` хранит `Ticket`                                               |
| Ассоциация (сплошная стрелка)     | `Ticket` → `Flight`, `Passenger`                                              |
| Зависимость (пунктир)             | `Main` → `BookingFacade`, `Airline` → `Ticket`, `BookingFacade` → `Passenger` |

### Mermaid

```mermaid
classDiagram
    class Main {
        - in: Scanner
        - system: BookingFacade
        + main(args: String[]): void
        - showFlights(): void
        - buyTicket(): void
        - showTickets(): void
        - returnTicket(): void
        - choose(items: List~String~): int
        - readNumber(prompt: String, min: int, max: int): int
        - readText(prompt: String): String
    }
    class BookingFacade {
        - airlines: List~Airline~
        - tickets: Map~String,Ticket~
        + getDepartureCities(): List~String~
        + getArrivalCities(from: String): List~String~
        + findFlights(from: String, to: String): List~Flight~
        + getAllFlights(): List~Flight~
        + describe(flight: Flight): String
        + buyTicket(flight: Flight, name: String, passport: String): Ticket
        + getTickets(): List~Ticket~
        + returnTicket(id: String): int
        - findAirline(flight: Flight): Airline
    }
    class Airline {
        <<abstract>>
        - name: String
        - flights: List~Flight~
        - ticketCounter: int
        + getName(): String
        + getFlights(): List~Flight~
        + owns(flight: Flight): boolean
        + addFlight(number: String, from: String, to: String, basePrice: int, seats: int): void
        + book(flight: Flight, passenger: Passenger): Ticket
        + refund(ticket: Ticket): int
        + calculatePrice(flight: Flight): int
        # calculateRefund(paid: int): int
        # getCode(): String
        + getTariffInfo(): String
    }
    class Aeroflot {
        + calculatePrice(flight: Flight): int
        # calculateRefund(paid: int): int
        # getCode(): String
        + getTariffInfo(): String
    }
    class S7Airlines {
        + calculatePrice(flight: Flight): int
        # calculateRefund(paid: int): int
        # getCode(): String
        + getTariffInfo(): String
    }
    class Pobeda {
        + calculatePrice(flight: Flight): int
        # calculateRefund(paid: int): int
        # getCode(): String
        + getTariffInfo(): String
    }
    class Flight {
        - number: String
        - from: String
        - to: String
        - basePrice: int
        - freeSeats: int
        + getNumber(): String
        + getFrom(): String
        + getTo(): String
        + getBasePrice(): int
        + getFreeSeats(): int
        + hasSeats(): boolean
        + takeSeat(): void
        + releaseSeat(): void
        + toString(): String
    }
    class Ticket {
        - id: String
        - passenger: Passenger
        - flight: Flight
        - price: int
        - returned: boolean
        + getId(): String
        + getFlight(): Flight
        + getPrice(): int
        + isReturned(): boolean
        + markReturned(): void
        + toString(): String
    }
    class Passenger {
        - name: String
        - passport: String
        + toString(): String
    }
    Airline <|-- Aeroflot
    Airline <|-- S7Airlines
    Airline <|-- Pobeda
    BookingFacade *-- Airline
    BookingFacade o-- Ticket
    Airline *-- Flight
    Ticket --> Flight
    Ticket --> Passenger
    Main ..> BookingFacade
    Airline ..> Ticket
    BookingFacade ..> Passenger
```
