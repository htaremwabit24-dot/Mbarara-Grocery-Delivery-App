package com.example.mbararagrocerydeliveryapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM cached_products")
    fun getAllCachedProducts(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM cached_products WHERE category = :category")
    fun getProductsByCategory(category: String): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun cacheProducts(products: List<ProductEntity>)

    @Query("DELETE FROM cached_products")
    suspend fun clearProductsCache()
}
