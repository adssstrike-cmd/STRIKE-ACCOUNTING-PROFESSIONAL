package com.strike.accounting

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentDao {

    @Insert
    suspend fun insert(payment: Payment): Long

    @Update
    suspend fun update(payment: Payment)

    @Delete
    suspend fun delete(payment: Payment)

    @Query("SELECT * FROM payments ORDER BY paymentDate DESC")
    fun getAll(): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE invoiceId = :invoiceId ORDER BY paymentDate")
    fun getByInvoice(invoiceId: Long): Flow<List<Payment>>

    @Query("SELECT SUM(amount) FROM payments WHERE invoiceId = :invoiceId")
    suspend fun getTotalPaid(invoiceId: Long): Long?
}
