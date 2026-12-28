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

    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: Set<String>,
        members: List<Member>
    ): ExpenseErrors {
        val titleError = if (title.isBlank()) {
            "Enter a title."
        } else {
            null
        }
        val amount = amountText.toLongOrNull()
        val amountError = when {
            amountText.isBlank() -> "Enter an amount."
            amount == null -> "Enter a whole number of tomans."
            amount <= 0L -> "The amount must be more than zero."
            else -> null
        }
        val memberIds = members.map { it.id }.toSet()
        val payerError = if (payerId == null || payerId !in memberIds) {
            "Choose who paid."
        } else {
            null
        }
        val participantsError = if (participantIds.none { it in memberIds }) {
            "Choose at least one participant."
        } else {
            null
        }
        return ExpenseErrors(
            title = titleError,
            amount = amountError,
            payer = payerError,
            participants = participantsError
        )
    }
}
