package com.eca.aldia.core.data.mapper

import com.eca.aldia.core.data.db.entity.CategoryEntity
import com.eca.aldia.core.data.db.entity.OccurrenceEntity
import com.eca.aldia.core.data.db.entity.PaymentEntity
import com.eca.aldia.core.data.db.entity.ReminderEntity
import com.eca.aldia.core.domain.model.BillInfo
import com.eca.aldia.core.domain.model.Category
import com.eca.aldia.core.domain.model.Money
import com.eca.aldia.core.domain.model.Occurrence
import com.eca.aldia.core.domain.model.OccurrenceStatus
import com.eca.aldia.core.domain.model.Payment
import com.eca.aldia.core.domain.model.Reminder
import com.eca.aldia.core.domain.model.ReminderKind

fun Category.toEntity() = CategoryEntity(id = id, name = name, isBuiltIn = isBuiltIn)

fun CategoryEntity.toDomain() = Category(id = id, name = name, isBuiltIn = isBuiltIn)

fun Reminder.toEntity() = ReminderEntity(
    id = id,
    kind = kind.name,
    title = title,
    firstDueAt = DateTimeCodec.encode(firstDueAt),
    recurrence = RecurrenceCodec.encode(recurrence),
    alertMinutes = AlertsCodec.encode(alerts),
    categoryId = categoryId,
    notes = notes,
    billProvider = billInfo?.provider,
    billUsualAmountCents = billInfo?.usualAmount?.cents,
    billAmountApproximate = billInfo?.isAmountApproximate ?: false,
    isArchived = isArchived,
)

fun ReminderEntity.toDomain(): Reminder {
    val kind = ReminderKind.valueOf(kind)
    return Reminder(
        id = id,
        kind = kind,
        title = title,
        firstDueAt = DateTimeCodec.decode(firstDueAt),
        recurrence = RecurrenceCodec.decode(recurrence),
        alerts = AlertsCodec.decode(alertMinutes),
        categoryId = categoryId,
        notes = notes,
        // Un recibo siempre vuelve con BillInfo (aunque esté vacío); los demás tipos, sin él.
        billInfo = if (kind == ReminderKind.BILL) {
            BillInfo(
                provider = billProvider,
                usualAmount = billUsualAmountCents?.let(::Money),
                isAmountApproximate = billAmountApproximate,
            )
        } else {
            null
        },
        isArchived = isArchived,
    )
}

fun Occurrence.toEntity() = OccurrenceEntity(
    id = id,
    reminderId = reminderId,
    dueAt = DateTimeCodec.encode(dueAt),
    status = status.name,
    amountCents = amount?.cents,
    completedAt = completedAt?.let(DateTimeCodec::encode),
    snoozedUntil = snoozedUntil?.let(DateTimeCodec::encode),
)

fun OccurrenceEntity.toDomain() = Occurrence(
    id = id,
    reminderId = reminderId,
    dueAt = DateTimeCodec.decode(dueAt),
    status = OccurrenceStatus.valueOf(status),
    amount = amountCents?.let(::Money),
    completedAt = completedAt?.let(DateTimeCodec::decode),
    snoozedUntil = snoozedUntil?.let(DateTimeCodec::decode),
)

fun Payment.toEntity() = PaymentEntity(
    id = id,
    reminderId = reminderId,
    title = title,
    amountCents = amount.cents,
    paidAt = DateTimeCodec.encode(paidAt),
)

fun PaymentEntity.toDomain() = Payment(
    id = id,
    reminderId = reminderId,
    title = title,
    amount = Money(amountCents),
    paidAt = DateTimeCodec.decode(paidAt),
)
