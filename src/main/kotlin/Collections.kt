package org.example
//- Bir sayı listesinden yalnızca belirlenen alt ve üst sınır arasında kalan değerler seçilecek.
//- Seçilen değerler belirlenen katsayıyla dönüştürülecek.
//- Dönüştürülen değerlerde tekrar eden sonuçlar kaldırılacak.
//- Sonuçlar büyükten küçüğe sıralanacak.
//- En yüksek ilk üç sonuç alınacak.
//- En az bir sonucun belirlenen kritik eşiği geçip geçmediği kontrol edilecek.
//- Bütün sonuçların pozitif olup olmadığı kontrol edilecek.
//- Sonuçların toplamı hesaplanacak.
//- Koşulu sağlayan ve sağlamayan değerler iki ayrı gruba ayrılacak.

fun main() {

    val numbers = listOf(3, 2, 12, 10, 12, -42)

    val lowerBound = 0
    val upperBound = 15
    val multiplier = 3
    val criticalThreshold = 25

    val results = numbers
        .filter { number ->
            number in lowerBound..upperBound
        }
        .map { number ->
            number * multiplier
        }
        .distinct()
        .sortedDescending()
        .take(3)

    val hasCriticalResult = results.any { number ->
        number > criticalThreshold
    }

    val areAllPositive = results.all { number ->
        number > 0
    }

    val total = results.sum()

    val groupedResults = results.partition { number ->
        number > criticalThreshold
    }

    val criticalResults = groupedResults.first
    val normalResults = groupedResults.second
    println("Sonuçlar: $results")
    println("Kritik eşiği geçen var mı: $hasCriticalResult")
    println("Bütün sonuçlar pozitif mi: $areAllPositive")
    println("Toplam: $total")
    println("Kritik eşiği geçenler: $criticalResults")
    println("Kritik eşiği geçmeyenler: $normalResults")


//Array, belirli sayıda elemanı indekslerle tutar.
//    val numbers = arrayOf(10, 20, 30, 40)
//    //array içindeki eleman sayııs
//    val size = numbers.size
//    //ilk elemanın idexi sıfırdır
//    var firstNumber =numbers[0]
//    //ikinci elemanıın indexi 1 dir
//    var secondNumber =numbers[1]
////Array değişkeni val olsa bile içindeki eleman değiştirilebilir.
//    numbers[1]=200
//    //ama şu yapılamaz : numbers = arrayOf(50, 60)
//    for (number in numbers) {
//        // Her turda doğrudan eleman gelir.
//        println(number )
//    }

//val → Referans değişemez.
//Array → İçindeki elemanlar değişebilir.

// Belirli tipte Array oluşturmak:
//    val names : Array<String> = arrayOf("A","B","C","D")
//    val prices :Array<Double> = arrayOf(10.5 , 20.5 ,30.5)
//    //Kotlin genellikle tipi kendisi çıkarabilir:
//    //val names = arrayOf("A", "B", "C")
//    //val prices = arrayOf(10.5, 20.5, 30.5)
//    //Kotlin’de özel sayısal Array türleri bulunur:
//    //val numbers: IntArray = intArrayOf(10, 20, 30)  *
//    //val prices: DoubleArray = doubleArrayOf(10.5, 20.5)  *
//    //val statuses: BooleanArray = booleanArrayOf(true, false, true)
//    //Bunların amacı JVM üzerinde sayıları daha verimli tutmaktır.
//
//    val squares = Array(5) { index ->
//        //// index sırasıyla 0, 1, 2, 3, 4 olur.
//        index * index
//    }
//    for (square in squares) {
//        // Her turda doğrudan eleman gelir.
//        println(square )
//    }











}