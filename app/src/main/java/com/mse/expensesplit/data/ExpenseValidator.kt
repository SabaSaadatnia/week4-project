package com.mse.expensesplit.data

/**
 * Field errors for an expense that has not been saved yet.
 * A null field means that field is valid.
 */
data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

/**
 * Checks an expense form before it is saved.
 *
 * Stub only: the signature is in place, but validation rules are not implemented.
 */
object ExpenseValidator {

    @Suppress("UNUSED_PARAMETER")
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: Set<String>,
        members: List<Member>
    ): ExpenseErrors = ExpenseErrors()
}
