# Втора лабораториска вежба по Софтверско инженерство

Donik Goxha\
235003

### Control Flow Graph

**searchBookByTitle**

![Control Flow Graph за searchBookByTitle](cfg_search.png)

**borrowBook**

![Control Flow Graph за borrowBook](cfg_borrow.png)

### Цикломатска комплексност

Цикломатската комплексност за `searchBookByTitle` е 6, истата ја добив преку формулата P+1, каде што P е бројот на
предикатни јазли. Во случајoв P=5 (поради `title.isEmpty()`, `for` циклусот, `equalsIgnoreCase`, `!isBorrowed`, и
`results.isEmpty()`), па цикломатската комплексност изнесува 6.

Цикломатската комплексност за `borrowBook` е 7, истата ја добив преку формулата P+1, каде што P е бројот на предикатни
јазли. Во случајoв P=6 (поради `title.isEmpty()`, `author.isEmpty()`, `for` циклусот, `equalsIgnoreCase` за наслов,
`equalsIgnoreCase` за автор, и `!isBorrowed()`), па цикломатската комплексност изнесува 7.

### Тест случаи според критериумот Every statement

За функцијата `searchBookByTitle`. Ги мапираме јазлите од CFG соодветно.

* Test 1: `title = ""` (Фрла исклучок)
* Test 2: `title = "The Hobbit"` (Книгата не е пронајдена)
* Test 3: `title = "1984"` (Книгата е пронајдена)

| Јазол / Линија  | Test 1 | Test 2 | Test 3 |
|-----------------|--------|--------|--------|
| 1 (if empty)    | *      | *      | *      |
| 2 (throw exc)   | *      |        |        |
| 3 (init list)   |        | *      | *      |
| 4 (for loop)    |        | *      | *      |
| 5 (if match)    |        | *      | *      |
| 6 (add book)    |        |        | *      |
| 7 (if empty)    |        | *      | *      |
| 8 (return null) |        | *      |        |
| 9 (return list) |        |        | *      |

Минимален број на тест случаи за ова функција според Every statement критериумот e 3.

### Тест случаи според критериумот Every branch

За функцијата `borrowBook`.

* Test 1: празен наслов/автор
* Test 2: книгата не постои во листата
* Test 3: книгата е пронајдена и успешно изнајмена
* Test 4: книгата е пронајдена, но веќе е изнајмена

| Гранка                            | Test 1 | Test 2 | Test 3 | Test 4 |
|-----------------------------------|--------|--------|--------|--------|
| title/author.isEmpty() == True    | *      |        |        |        |
| title/author.isEmpty() == False   |        | *      | *      | *      |
| For циклус (влез / Has Next)      |        | *      | *      | *      |
| For циклус (излез / Done)         |        | *      |        |        |
| Услов за наслов/автор (True)      |        |        | *      | *      |
| Услов за наслов/автор (False)     |        | *      |        |        |
| !isBorrowed() == True (Слободна)  |        |        | *      |        |
| !isBorrowed() == False (Зафатена) |        |        |        | *      |

Минимален број на тест случаи за ова функција според Every branch критериумот e 4.

### Тест случаи според критериумот Multiple condition

**За условот `if (title.isEmpty() || author.isEmpty())` во `borrowBook`:**

| Услов    | Тест случај (title, author)           |
|----------|---------------------------------------|
| T \|\| X | `borrowBook("", "George Orwell")`     |
| F \|\| T | `borrowBook("1984", "")`              |
| F \|\| F | `borrowBook("1984", "George Orwell")` |

**За условот `if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed())` во `searchBookByTitle`:**

| Услов  | Тест случај                                                        |
|--------|--------------------------------------------------------------------|
| F && X | `searchBookByTitle("The Hobbit")` (Не се совпаѓа)                  |
| T && T | `searchBookByTitle("1984")` (Се совпаѓа и не е изнајмена)          |
| T && F | `searchBookByTitle("1984")` (Се совпаѓа, но е претходно изнајмена) |

Минимален број на тест случаи за да се постигне овој критериум е 3 по услов.