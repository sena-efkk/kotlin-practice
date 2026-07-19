package org.example
//Kurallar:
//- Hesaplama fonksiyonlarında `println` kullanma.
//- Global `var` kullanma.
//- Boolean fonksiyonlarını soru gibi isimlendir.
//- Basit fonksiyonlarda expression body kullan.
//- Geçersiz girdiler için guard clause kullan.
//- Aynı tipte çok sayıda parametre varsa named argument ile çağır.
//- `main` yalnızca fonksiyonları çağırıp sonuçları kontrol etsin.

//calculatePercentage:
// calculatePercentage, verilen bir değerin belirli yüzdesini hesaplamak demektir.
//fun calculatePercentage(
//    baseValue: Double,
//    percentageRate: Double
//): Double {
//
//    require(baseValue >= 0.0) {
//        "Ana değer negatif olamaz."
//    }
//
//    require(percentageRate >= 0.0) {
//        "Yüzde oranı negatif olamaz."
//    }
//
//    return baseValue * percentageRate / 100.0
//}
//
////calculateFinalValue:nihai değeri hesapla:burada yüzdelik artış sonrası nihai değerin istendiğini varsayalım.
//// Burada yüzdelik artış sonrası değer hesaplandığını varsayıyoruz.
//fun calculateFinalValue(
//    value: Double,
//    percentage: Double
//): Double =
//    value + calculatePercentage(
//        baseValue = value,
//        percentageRate = percentage
//    )

//fun calculateTotal(
//    price: Double,
//    quantity: Int
//): Double {
//    require(price >= 0.0) {
//        "Fiyat negatif olamaz."
//    }
////guard clause açısından doğru. require ise daha güvenli
//    require(quantity > 0) {
//        "Miktar sıfırdan büyük olmalıdır."
//    }
//
//    return price * quantity
//}
//
////calculateAverage
//fun calculateAverage(
//    total: Double,
//    count: Int
//): Double {
//    require(count > 0) {
//        "Eleman sayısı sıfırdan büyük olmalıdır."
//    }
//    return total / count
//}
//
////calculateSum
//fun calculateSum(firstNumber: Int, secondNumber: Int)=
//    firstNumber + secondNumber
//
////findMaximum
//fun findMaximum(firstNumber: Int, secondNumber: Int): Int =
//    if (firstNumber < secondNumber) secondNumber else firstNumber
////Kotlin’in hazır fonksiyonu da vardır:
//
//fun findMaximum(
//    firstNumber: Int,
//    secondNumber: Int
//): Int = maxOf(firstNumber, secondNumber)


//findMinimum
//fun findMinimum(firstNumber: Int, secondNumber: Int): Int =
//    if (firstNumber < secondNumber) firstNumber else secondNumber
//
////isEven
//fun isEven(number: Int): Boolean =
//    number % 2 == 0
//
////isPositive
//fun isPositive(number: Int): Boolean =
//    number > 0
//
////isInRange
//fun isInRange(
//    number: Int,
//    minimum: Int,
//    maximum: Int
//): Boolean {
//    require(minimum <= maximum) {
//        "Minimum değer maksimum değerden büyük olamaz."
//    }
//
//    return number in minimum..maximum
//}


fun main() {
//    println(calculateSum(4, 3))
//    println(findMaximum(90, 1))
//    println(findMinimum(100, 10000))
//    println(isEven(24))
//    println(isPositive(-9))
//
//    val average = calculateAverage(
//        total = 300.0,
//        count = 3
//    )
//    println(average)
//
//    println("Bu aralıktamı sayi : " + isInRange(33, 9, 100))

//    val result = calculatePercentage(
//        value = 200.0,
//        percentage = 10.0
//    )
//
//    println(result)
}