package org.example

//fun calculateTotal(price: Double, quantity: Int): Double {
//    // quantity Int olduğu için Double'a açıkça dönüştürüyoruz.
//    val total = price * quantity.toDouble()
//
//    // Hesaplanan değeri fonksiyonun çağrıldığı yere gönderiyoruz.
//    return total
//}
//
//fun calculateSquare (number:Int) : Int{
//    return number * number
//}


//fun printStartMessage() {
//    println("Baslangic")
//}



//fun isPositive(number: Int): Boolean =
//    number > 0 //daha kısa hali yazımı
//fun canDivide(divisor: Int): Boolean =
//    divisor != 0
//fun isInRange(number:Int , minimum:Int ,maximum :Int): Boolean =
//    number in minimum..maximum
//fun isEven(number :Int):Boolean =
//    number%2==0



//const val, derleme zamanında bilinen gerçek sabitler için kullanılır.
//const val TAX_RATE = 0.20//const val fonksiyon içinde tanımlanamaz


//if sonucunu fonksiyondan dönmek
//fun findLargerNumber(first:Int,second:Int):Int =
//    if (first>second) first else second

//when sonucunu fonksiyondan dönmek
//fun classifyNumber(number:Int):String{
//    return when {
//        number < 0 -> "Negative"
//        number == 0 -> "Zero"
//        else -> "Positive"
//    }
//}//bu fonksiyonun range ile yazım şekli
//fun classifyScore(score:Int ):String =
//    when(score){
//        in 0..49 -> "Failed"
//        in 50..69 -> "Average"
//        in 70..84 -> "Good"
//        in 85..100 -> "Excellent"
//        else -> "Invalid"
//    }
//Buradaki String değerler yalnızca kategoriyi temsil ediyor. String parçalama yapılmıyor.

//fun calculatePrice(
//    price:Double,
//    quantity:Int,
//    discountRate:Double = 0.0) :Double{
//    // discountRate gönderilmezse 0.0 kullanılır.
//    val subtotal = price * quantity
//    val discount = subtotal *discountRate
//
//    return subtotal - discount
//}

//fun calculateArea(side :Double):Double{
//    //karenin alanı
//    return side*side
//}
//fun calculateArea(width:Double,height :Double):Double=
//    return width* height //dikdörtgenin alanı


//fun sumAll (vararg numbers :Int):Int{
//    var total=0
//
//    //numbers fonksiyon içinde Array gibi kullanılır
//    for(number in numbers){
//        total +=number
//
//    }
//    return total
//}




//# Local function
//
//Bir fonksiyonun içinde başka bir fonksiyon tanımlanabilir.
//fun calculateFinalPrice(price: Double , taxRate:Double):Double{
////taxRate:vergi oranı
////bu fonksiyon sadece calculateFinalPrice içinde kullanılarbilir
//fun calculateTax():Double{
//    return price* taxRate
//}
//    val tax = calculateTax()
//    return price+tax
//}

//***************
//Global: Bir fonksiyonun veya sınıfın dışında tanımlanır, birçok yerden erişilebilir.
//Mutable: Değiştirilebilir demektir. Kotlin’de genellikle var.
//State: Programın o anki durumunu tutan veridir.


//Pure function aynı girdiler için her zaman aynı sonucu üretir ve dış dünyayı değiştirmez.:
//fun calculatePercentage(value: Double , percentage: Double):Double{
//    // Sadece parametrelerini kullanır.
//    // Global state değiştirmez.
//    // Konsola yazmaz.
//    return value * percentage
//}
//pure olmayan fonksiyon:
//var calculationCount = 0
//fun calculatePercentagee(
//    value: Double,
//    percentage: Double
//): Double {
//    // Fonksiyon dışarıdaki state'i değiştiriyor.
//    calculationCount++
//
//    println("Calculation started")
//
//    return value * percentage
//}
//Bu fonksiyon iki farklı side effect yapıyor:
//
//- Global değişken değiştiriyor.
//- Konsola çıktı yazıyor.


fun main() {


   // val calculateFP =calculateFinalPrice(5.20,1.00)


//    val total = sumAll(10,10,10,10,10,10,10)
//    println(total)
//    //Array göndermek için spread operatörü kullanılır:
//    val numbers = intArrayOf(10, 20, 30)
//    // * operatörü array elemanlarını ayrı argümanlar olarak açar.
//    val result = sumAll(*numbers)
//    println(result)





//    // Tek parametreli fonksiyon seçilir.
//    val squareArea = calculateArea(5.0)
//
//    // İki parametreli fonksiyon seçilir.
//    val rectangleArea = calculateArea(5.0, 8.0)
//
//    println(squareArea)
//    println(rectangleArea)


//    val normalPrice = calculatePrice(price = 100.0 ,quantity=2 )
//    //discountRate açıkça gönderildi
//    val discountedPrice = calculatePrice( price =100.0,quantity =2 , discountRate = 0.10)
//    println(normalPrice)
//    println(discountedPrice)



//val enbuyk=findLargerNumber(5,2)
//println(enbuyk)




//    val pozitive =isPositive(10)
//    val isEven = isEven(7)
//    println(pozitive) //ture
//    println(isEven) //false




//iki türlüde yazılabilir
//    println(calculateTotal(3.5,2))
//
//    val result = calculateTotal(49.90, 3)
//    println(result)
//
//    val square = calculateSquare(5)
//    println(square)
//    // İster başka hesaplamada kullanırız.
//    val doubledSquare = square * 2



    //printStartMessage()

    //val productCount = 100
    //val productCount: Int = 100 : burada açık tip yazımı vardır
    //println(productCount)
    //productCount = 150 : bu kod çalışmaz//val, değişkene yeniden değer atanmasını engeller.

//    var currentStock = 100
//    currentStock = 80
//    currentStock = 120
//    println(currentStock)//120 oldu // var değişkeni sonradan değştirilebilir

    //Bu çalışır. Çünkü `val`, listenin içeriğini immutable yapmadı. Yalnızca `numbers`
    // değişkeninin başka bir listeyi göstermesini engelledi.
    //val numbers = mutableListOf(10,20,30)
    //numbers.add(40)
    //numbers = mutableListOf(50, 60) -> bu çalışmac
    //println(numbers)

//    val price = 100.0
//    val tax = price * TAX_RATE
//    println(tax) //20
//
//    val stockCount :Int =250
//    val minimumStock :Int=30
//
//    val totalRecordCount:Long=5_000_000_000L //sondaki L değeri long oldugunu belirtir,alt çizgiler okunusu kolaylaştırır
//
//    val productPrice:Double = 149.90
//    val weight:Double =24.5
//
//    val temperature :Float = 36.5f //f yi yazmazsan kotlin bunu Double kabul eder
//
//    val isActive : Boolean =true
//    val hasStock : Boolean =false

//    val categoryCode: Char = 'A'
//    val productName: String = "Laptop"
//
//    //kotlin verilen değer bakarak tipi anlayabilir:
//    //val price: Double = 49.90
//    //val active: Boolean = true
//    //val price = 49.90
//    //val active = true
//
//    val count :Int =10
//    val longCount:Long = count.toLong() //açık dönüşüm bu şekilde olması
//
//    val number = 10 //bu sayı için dönüşümler aşağıdaki gibi
//    val asLong = number.toLong()
//    val asDouble = number.toDouble()
//    val asFloat = number.toFloat()
//    val asString = number.toString()
//
//    val price = 19.99 //Double->Int
//    val wholePrice = price.toInt()
//    println(wholePrice) //sonuc :19


}