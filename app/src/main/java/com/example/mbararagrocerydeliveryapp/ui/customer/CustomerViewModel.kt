package com.example.mbararagrocerydeliveryapp.ui.customer

import androidx.lifecycle.ViewModel
import com.example.mbararagrocerydeliveryapp.data.model.MainOrder
import com.example.mbararagrocerydeliveryapp.data.model.Product
import com.example.mbararagrocerydeliveryapp.data.model.SampleData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CustomerCartItem(
    val product: Product,
    val quantity: Int
)

class CustomerViewModel : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(SampleData.sampleProducts)
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _cartItems = MutableStateFlow<Map<String, CustomerCartItem>>(emptyMap())
    val cartItems: StateFlow<Map<String, CustomerCartItem>> = _cartItems.asStateFlow()

    private val _placedOrder = MutableStateFlow<MainOrder?>(null)
    val placedOrder: StateFlow<MainOrder?> = _placedOrder.asStateFlow()

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun searchProducts(query: String) {
        _searchQuery.value = query
    }

    fun addToCart(product: Product) {
        val current = _cartItems.value.toMutableMap()
        val existing = current[product.productId]
        if (existing != null) {
            current[product.productId] = existing.copy(quantity = existing.quantity + 1)
        } else {
            current[product.productId] = CustomerCartItem(product = product, quantity = 1)
        }
        _cartItems.value = current
    }

    fun removeFromCart(productId: String) {
        val current = _cartItems.value.toMutableMap()
        val existing = current[productId] ?: return
        if (existing.quantity > 1) {
            current[productId] = existing.copy(quantity = existing.quantity - 1)
        } else {
            current.remove(productId)
        }
        _cartItems.value = current
    }

    fun clearCart() {
        _cartItems.value = emptyMap()
    }

    fun getFilteredProducts(): List<Product> {
        val category = _selectedCategory.value
        val query = _searchQuery.value.lowercase().trim()

        return _products.value.filter { p ->
            val matchesCategory = (category == "All" || p.category.equals(category, ignoreCase = true))
            val matchesQuery = query.isEmpty() ||
                    p.name.lowercase().contains(query) ||
                    p.vendorName.lowercase().contains(query) ||
                    p.category.lowercase().contains(query)
            matchesCategory && matchesQuery
        }
    }

    fun calculateSubtotalUGX(): Double {
        return _cartItems.value.values.sumOf { it.product.priceUGX * it.quantity }
    }

    fun placeOrder(paymentMethod: String, address: String): MainOrder {
        val order = MainOrder(
            orderId = "MB-" + (1000..9999).random(),
            deliveryAddress = if (address.isBlank()) "Mbarara Town Center" else address,
            totalAmountUGX = calculateSubtotalUGX() + 2000.0,
            paymentMethod = paymentMethod,
            createdAt = System.currentTimeMillis()
        )
        _placedOrder.value = order
        clearCart()
        return order
    }
}
