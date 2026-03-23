fun main() {
    val purchaseAmount = 12500.0
    val isRegularCustomer = true

    val priceAfterStandardDiscount = when {
        purchaseAmount > 10_000 -> purchaseAmount * 0.95
        (purchaseAmount in 1_001.0..10_000.0) -> purchaseAmount - 100
        else -> purchaseAmount
    }

    val finalPrice = if (isRegularCustomer) {
        priceAfterStandardDiscount * 0.99
    } else {
        priceAfterStandardDiscount
    }

    println("Сумма покупки: $purchaseAmount руб.")
    println("Статус клиента: ${if (isRegularCustomer) "Постоянный" else "Обычный"}")
    println("Итоговая стоимость: $finalPrice руб.")
}