package com.moneyfarm.domain.interactor.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoField;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderFirstExecutionDateUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase;", "", "<init>", "()V", "invoke", "Ljava/time/Instant;", "dayOfMonth", "", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RecurringOrderFirstExecutionDateUseCase {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public final Instant invoke(int dayOfMonth) {
        LocalDate localDate;
        Companion companion = INSTANCE;
        LocalDate localDateAtUtc = companion.getLocalDateAtUtc();
        if (localDateAtUtc.get(ChronoField.DAY_OF_MONTH) >= dayOfMonth) {
            localDate = localDateAtUtc.plusMonths(1L);
            Intrinsics.checkNotNullExpressionValue(localDate, "plusMonths(...)");
        } else {
            localDate = localDateAtUtc;
        }
        LocalDate withDayOfMonth = localDate.withDayOfMonth(dayOfMonth);
        Intrinsics.checkNotNullExpressionValue(withDayOfMonth, "withDayOfMonth(...)");
        if (withDayOfMonth.compareTo((ChronoLocalDate) companion.addWorkingDays(localDateAtUtc, 3)) < 0) {
            withDayOfMonth = withDayOfMonth.plusMonths(1L);
            Intrinsics.checkNotNullExpressionValue(withDayOfMonth, "plusMonths(...)");
        }
        Instant instant = withDayOfMonth.atStartOfDay().toInstant(ZoneOffset.UTC);
        Intrinsics.checkNotNullExpressionValue(instant, "toInstant(...)");
        return instant;
    }

    /* compiled from: RecurringOrderFirstExecutionDateUseCase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\f\u0010\t\u001a\u00020\n*\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/interactor/trading/RecurringOrderFirstExecutionDateUseCase$Companion;", "", "<init>", "()V", "getLocalDateAtUtc", "Ljava/time/LocalDate;", "addWorkingDays", "workingDays", "", "isWorkingDay", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LocalDate getLocalDateAtUtc() {
            LocalDate now = LocalDate.now(ZoneOffset.UTC);
            Intrinsics.checkNotNullExpressionValue(now, "now(...)");
            return now;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LocalDate addWorkingDays(LocalDate localDate, int i) {
            int i2 = 0;
            while (i2 < i) {
                localDate = localDate.plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(localDate, "plusDays(...)");
                if (isWorkingDay(localDate)) {
                    i2++;
                }
            }
            return localDate;
        }

        private final boolean isWorkingDay(LocalDate localDate) {
            return !CollectionsKt.listOf((Object[]) new DayOfWeek[]{DayOfWeek.SATURDAY, DayOfWeek.SUNDAY}).contains(localDate.getDayOfWeek());
        }
    }
}
