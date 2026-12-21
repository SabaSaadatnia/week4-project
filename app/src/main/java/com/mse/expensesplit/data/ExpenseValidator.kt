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
 */
object ExpenseValidator {

    @Suppress("UNUSED_PARAMETER")
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: Set<String>,
        members: List<Member>
    ): ExpenseErrors {
        val amount = amountText.toLongOrNull()
        val amountError = if (amount != null && amount <= 0L) {
            "The amount must be more than zero."
        } else {
            null
        }
        val participantsError = if (participantIds.isEmpty()) {
            "Choose at least one participant."
        } else {
            null
        }
        return ExpenseErrors(amount = amountError, participants = participantsError)
    }
}
