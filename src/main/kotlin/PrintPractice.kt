package org.example
//Kurallar:
//- Hesaplama fonksiyonlarında `println` kullanma.
//- Global `var` kullanma.
//- Boolean fonksiyonlarını soru gibi isimlendir.
//- Basit fonksiyonlarda expression body kullan.
//- Geçersiz girdiler için guard clause kullan.
//- Aynı tipte çok sayıda parametre varsa named argument ile çağır.
//- `main` yalnızca fonksiyonları çağırıp sonuçları kontrol etsin.

//calculatePercentage

//calculateFinalValue:nihai değeri hesapla


fun calculateTotal(price:Double,quantity :Int):Double{
    if (price<0){
        return 0.0
    }
    if (quantity<=0){
        return 0.0
    }
    return price * quantity
}

//calculateAverage
fun calculateAverage(price:Double,quantity:Int,amount:Int):Double {
    if (amount <=0){
        return 0.0
    }
    return  calculateTotal(price,quantity)/amount
}

//calculateSum
fun calculateSum(number:Int,number2:Int):Int=
    number+number2

//findMaximum
fun findMaximum(number:Int,number2:Int):Int =
    if (number<number2) number2 else number

//findMinimum
fun findMinimum(number :Int,number2:Int):Int =
    if(number<number2) number else number2

//isEven
fun isEven(number:Int):Boolean =
    number%2==0

//isPositive
fun isPositive(number :Int):Boolean=
    number>0

//isInRange
fun isInRange(number:Int):Boolean{

}



fun main() {
    println(calculateSum(4,3))
    println(findMaximum(90,1))
    println(findMinimum(100,10000))
    println(isEven(24))
    println(isPositive(-9))




}