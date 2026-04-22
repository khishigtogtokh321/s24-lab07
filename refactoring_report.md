# Лаб 7: Drawing Системийн Рефакторингийн Тайлан

Энэхүү тайланд Drawing системд хийгдсэн өөрчлөлтүүдийг техникийн талаас нь тайлбарлаж, яагаад эдгээр нь "сайн" дизайн болохыг харууллаа.

---

## 1. Drawing.java: Код давхардал арилгасан нь

### Өмнөх код (Муу загвар):
`draw` арга нь формат бүрт зориулсан тусдаа `if-else` блоктой, тэр дотроо яг ижилхэн `for` loop-ийг давтаж байсан.
```java
if (format.equals("jpeg")) {
    try (Writer writer = new JPEGWriter(filename + ".jpeg")) {
        for (Shape shape : this.shapes) {
            Line[] lines = shape.toLines(); // Дотоод өгөгдлийг ил гаргаж байсан
            shape.draw(writer, lines);
        }
    }
} else if (format.equals("png")) {
    // Яг ижилхэн loop энд дахиад байсан...
}
```

### Шинэ код (Сайн загвар):
Бид **Factory** арга ашиглан `Writer`-ийг нэг газраас үүсгэж, зурдаг логикийг нэгтгэсэн.
```java
public void draw(String format, String filename) {
    ShapeWriter writer = createWriter(format, filename); // Factory арга
    if (writer == null) return;

    try (writer) {
        for (Shape shape : this.shapes) {
            shape.draw(writer); // Одоо илүү цэвэрхэн болсон
        }
    }
}
```
**Яагаад?** 
- **DRY (Don't Repeat Yourself):** Давхардсан логикийг нэгтгэсэн. Шинэ формат нэмэхэд зөвхөн `createWriter`-д нэг мөр нэмэхэд л хангалттай.
- **Encapsulation:** `Drawing` класс одоо дүрсүүд нь дотроо `Line[]` (зураас) болон задардагийг мэдэх шаардлагагүй болсон.

---

## 2. Shape.java: `instanceof`-ыг устгаж Полиморфизм ашигласан нь

### Өмнөх код (Муу загвар):
`Writer`-ийн төрлийг нэг бүрчлэн шалгаж, түүнд тохирсон функцийг дуудаж байсан. Энэ нь шинэ формат нэмэх бүрт `Shape`-ийг засахад хүргэдэг.
```java
if (writer instanceof JPEGWriter) {
    writer.write(line.toJPEG());
} else if (writer instanceof PNGWriter) {
    writer.write(line.toPNG());
}
```

### Шинэ код (Сайн загвар):
Бид `ShapeWriter` гэсэн хийсвэр төвшин (abstraction) ашиглаж, төрөл шалгах логикийг бүрэн устгасан.
```java
default void draw(ShapeWriter writer) {
    for (Line line : this.toLines()) {
        writer.write(line); // Полиморфизм: Writer өөрөө хэрхэн бичихээ мэднэ
    }
}
```
**Яагаад?**
- **OCP (Open/Closed Principle):** `Shape` класс нь одоо өргөтгөхөд нээлттэй (шинэ Writer нэмж болно), харин өөрчлөхөд хаалттай болсон.
- **Loose Coupling:** `Shape` болон тодорхой Writer-уудын хоорондын хамаарал багассан.

---

## 3. Writer Классууд: Хариуцлагыг зөв хуваарилсан нь

### Өмнөх код:
Writer-ууд нь зөвхөн `char[]` бичиж мэддэг байсан бөгөөд `Line` объектыг хэрхэн бичих талаар ямар ч мэдээлэлгүй байв.

### Шинэ код:
`JPEGWriter` болон `PNGWriter` нь одоо `ShapeWriter`-ийг өргөтгөж, `write(Line line)` гэдэг аргыг өөрсдийн форматаар хэрэгжүүлдэг болсон.
```java
// JPEGWriter дотор:
public void write(Line line) throws IOException {
    this.write(line.toJPEG());
}
```
**Яагаад?**
- **Inversion of Control:** Өгөгдлийг хэрхэн форматлаж бичих логик нь одоо Writer-ууддаа (өөрсөнд нь) очиж байна.

---

## Дүгнэлт
Энэхүү рефакторингийг хийснээр код илүү **мэргэжлийн (professional)**, **арчлахад хялбар (maintainable)**, мөн **өргөтгөхөд уян хатан** боллоо.
