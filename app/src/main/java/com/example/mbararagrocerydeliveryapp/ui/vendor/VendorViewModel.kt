package com.example.mbararagrocerydeliveryapp.ui.vendor

import androidx.lifecycle.ViewModel
import com.example.mbararagrocerydeliveryapp.data.model.OrderItem
import com.example.mbararagrocerydeliveryapp.data.model.OrderStatus
import com.example.mbararagrocerydeliveryapp.data.model.Product
import com.example.mbararagrocerydeliveryapp.data.model.SampleData
import com.example.mbararagrocerydeliveryapp.data.model.SubOrder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class VendorViewModel : ViewModel() {
    private val _isStallOpen = MutableStateFlow(true)
    val isStallOpen: StateFlow<Boolean> = _isStallOpen.asStateFlow()

    private val _todayEarningsUGX = MutableStateFlow(125000.0)
    val todayEarningsUGX: StateFlow<Double> = _todayEarningsUGX.asStateFlow()

    private val _completedOrdersCount = MutableStateFlow(8)
    val completedOrdersCount: StateFlow<Int> = _completedOrdersCount.asStateFlow()

    private val _vendorProducts = MutableStateFlow<List<Product>>(
        SampleData.sampleProducts.ifEmpty {
            listOf(
                Product(
                    productId = "p1",
                    vendorId = "v1",
                    vendorName = "Central Market Stall",
                    name = "Fresh Matooke Bunch",
                    description = "Large green Matooke bunch directly from Rwampara farms.",
                    priceUGX = 18000.0,
                    category = "Produce",
                    unit = "bunch",
                    imageUrl = "🍌",
                    isAvailable = true,
                    stockQuantity = 25
                ),
                Product(
                    productId = "p2",
                    vendorId = "v1",
                    vendorName = "Central Market Stall",
                    name = "Fresh Red Tomatoes",
                    description = "Ripe tomatoes sold per kilogram.",
                    priceUGX = 3500.0,
                    category = "Produce",
                    unit = "kg",
                    imageUrl = "🍅",
                    isAvailable = true,
                    stockQuantity = 50
                )
            )
        }
    )
    val vendorProducts: StateFlow<List<Product>> = _vendorProducts.asStateFlow()

    private val _subOrders = MutableStateFlow<List<SubOrder>>(
        listOf(
            SubOrder(
                subOrderId = "sub-101",
                mainOrderId = "MB-9821",
                vendorId = "v1",
                vendorName = "Central Market Stall #12",
                items = listOf(
                    OrderItem(productId = "p1", productName = "Fresh Matooke Bunch", quantity = 1, unitPriceUGX = 18000.0, totalPriceUGX = 18000.0),
                    OrderItem(productId = "p2", productName = "Fresh Red Tomatoes", quantity = 2, unitPriceUGX = 3500.0, totalPriceUGX = 7000.0)
                ),
                subtotalUGX = 25000.0,
                status = OrderStatus.PLACED
            ),
            SubOrder(
                subOrderId = "sub-102",
                mainOrderId = "MB-9830",
                vendorId = "v1",
                vendorName = "Central Market Stall #12",
                items = listOf(
                    OrderItem(productId = "p7", productName = "Dry Kidney Beans (Nambale)", quantity = 3, unitPriceUGX = 4500.0, totalPriceUGX = 13500.0)
                ),
                subtotalUGX = 13500.0,
                status = OrderStatus.ACCEPTED
            )
        )
    )
    val subOrders: StateFlow<List<SubOrder>> = _subOrders.asStateFlow()

    fun toggleStallStatus(isOpen: Boolean) {
        _isStallOpen.value = isOpen
    }

    fun toggleProductAvailability(productId: String, isAvailable: Boolean) {
        _vendorProducts.value = _vendorProducts.value.map { p ->
            if (p.productId == productId) p.copy(isAvailable = isAvailable) else p
        }
    }

    fun updateProductPrice(productId: String, newPriceUGX: Double) {
        _vendorProducts.value = _vendorProducts.value.map { p ->
            if (p.productId == productId) p.copy(priceUGX = newPriceUGX) else p
        }
    }

    fun addProduct(
        name: String,
        priceUGX: Double,
        unit: String,
        category: String,
        description: String = "",
        imageUrl: String = ""
    ) {
        val newProduct = Product(
            productId = "p-" + UUID.randomUUID().toString().take(6),
            vendorId = "v1",
            vendorName = "Central Market Stall",
            name = name,
            description = if (description.isBlank()) "Fresh local $name from Mbarara market." else description,
            priceUGX = priceUGX,
            unit = unit,
            category = category,
            imageUrl = if (imageUrl.isBlank()) "🥦" else imageUrl,
            isAvailable = true,
            stockQuantity = 50
        )
        _vendorProducts.value = _vendorProducts.value + newProduct
    }

    fun removeProduct(productId: String) {
        _vendorProducts.value = _vendorProducts.value.filter { it.productId != productId }
    }

    fun updateSubOrderStatus(subOrderId: String, newStatus: OrderStatus) {
        _subOrders.value = _subOrders.value.map { o ->
            if (o.subOrderId == subOrderId) o.copy(status = newStatus) else o
        }
    }
}
