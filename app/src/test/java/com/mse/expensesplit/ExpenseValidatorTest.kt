package com.mse.expensesplit

import com.mse.expensesplit.data.ExpenseValidator
import com.mse.expensesplit.data.Member
import org.junit.Assert.assertEquals
import org.junit.Test

class ExpenseValidatorTest {

    private val sara = Member(id = "sara", name = "Sara")

    @Test
    fun validate_zeroAmount_returnsAmountError() {
        val result = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "0",
            payerId = sara.id,
            participantIds = setOf(sara.id),
            members = listOf(sara)
        )

        assertEquals("The amount must be more than zero.", result.amount)
    }

    @Test
    fun validate_noParticipants_returnsParticipantsError() {
        val result = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "90000",
            payerId = sara.id,
            participantIds = emptySet(),
            members = listOf(sara)
        )

        assertEquals("Choose at least one participant.", result.participants)
    }

    @Test
    fun validate_blankTitle_returnsTitleError() {
        val result = ExpenseValidator.validate(
            title = "   ",
            amountText = "90000",
            payerId = sara.id,
            participantIds = setOf(sara.id),
            members = listOf(sara)
        )

        assertEquals("Enter a title.", result.title)
    }

    @Test
    fun validate_nonNumericAmount_returnsAmountError() {
        val result = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "abc",
            payerId = sara.id,
            participantIds = setOf(sara.id),
            members = listOf(sara)
        )

        assertEquals("Enter a whole number of tomans.", result.amount)
    }

    @Test
    fun validate_unknownPayer_returnsPayerError() {
        val result = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "90000",
            payerId = "unknown",
            participantIds = setOf(sara.id),
            members = listOf(sara)
        )

        assertEquals("Choose who paid.", result.payer)
    }

    @Test
    fun validate_emptyAmount_returnsAmountError() {
        val result = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "",
            payerId = sara.id,
            participantIds = setOf(sara.id),
            members = listOf(sara)
        )

        assertEquals("Enter an amount.", result.amount)
    }

    @Test
    fun validate_unknownParticipants_returnsParticipantsError() {
        val result = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "90000",
            payerId = sara.id,
            participantIds = setOf("unknown"),
            members = listOf(sara)
        )

        assertEquals("Choose at least one participant.", result.participants)
    }
}
