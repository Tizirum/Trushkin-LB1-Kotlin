/*fun main() {
    val amount: Int = 10_000 // сумма перевода в рублях

    val commissionPercent = 0.0075 // 0,75 %
    val minCommission = 35

    val calculatedCommission = (amount * commissionPercent).toInt()
    val commission = if (calculatedCommission < minCommission) minCommission else calculatedCommission

    println("Сумма перевода: $amount руб.")
    println("Комиссия: $commission руб.")
}
*/

/*fun main() {
    val likes: Int = 61 // число лайков

    val lastDigit = likes % 10
    val lastTwoDigits = likes % 100

    val peopleWord = when {
        lastTwoDigits in 11..14 -> "человек"
        lastDigit == 1 -> "человеку"
        lastDigit in 2..4 -> "человекам"
        else -> "человек"
    }

    println("Понравилось $likes $peopleWord")
}
*/

fun main() {
    val purchaseAmount: Int = 15_000 // сумма покупки в рублях
    val isRegularCustomer: Boolean = true // постоянный пользователь?

    // 1. Основная скидка
    val baseDiscount: Int = when {
        purchaseAmount <= 1_000 -> 0
        purchaseAmount <= 10_000 -> 100
        else -> (purchaseAmount * 0.05).toInt()
    }

    val priceAfterBaseDiscount = purchaseAmount - baseDiscount

    // 2. Дополнительная скидка 1 % для постоянных пользователей
    val finalPrice = if (isRegularCustomer) {
        (priceAfterBaseDiscount * 0.99).toInt()
    } else {
        priceAfterBaseDiscount
    }

    println("Сумма покупки: $purchaseAmount руб.")
    println("Скидка: ${purchaseAmount - finalPrice} руб.")
    println("Итоговая цена: $finalPrice руб.")
}
