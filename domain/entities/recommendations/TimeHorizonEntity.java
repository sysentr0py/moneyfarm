package com.moneyfarm.domain.entities.recommendations;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: TimeHorizonEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "", "defaultYear", "", "yearRange", "Lkotlin/ranges/IntRange;", "<init>", "(ILkotlin/ranges/IntRange;)V", "getDefaultYear", "()I", "getYearRange", "()Lkotlin/ranges/IntRange;", "Short", "Medium", "Long", "VeryLong", "Undefined", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Long;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Medium;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Short;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Undefined;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$VeryLong;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class TimeHorizonEntity {
    private final int defaultYear;
    private final IntRange yearRange;

    public /* synthetic */ TimeHorizonEntity(int i, IntRange intRange, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, intRange);
    }

    /* compiled from: TimeHorizonEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Short;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "defaultYear", "", "years", "Lkotlin/ranges/IntRange;", "<init>", "(ILkotlin/ranges/IntRange;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Short extends TimeHorizonEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Short(int i, IntRange years) {
            super(i, years, null);
            Intrinsics.checkNotNullParameter(years, "years");
        }
    }

    private TimeHorizonEntity(int i, IntRange intRange) {
        this.defaultYear = i;
        this.yearRange = intRange;
    }

    public final int getDefaultYear() {
        return this.defaultYear;
    }

    public final IntRange getYearRange() {
        return this.yearRange;
    }

    /* compiled from: TimeHorizonEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Medium;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "defaultYear", "", "years", "Lkotlin/ranges/IntRange;", "<init>", "(ILkotlin/ranges/IntRange;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Medium extends TimeHorizonEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Medium(int i, IntRange years) {
            super(i, years, null);
            Intrinsics.checkNotNullParameter(years, "years");
        }
    }

    /* compiled from: TimeHorizonEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Long;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "defaultYear", "", "years", "Lkotlin/ranges/IntRange;", "<init>", "(ILkotlin/ranges/IntRange;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Long extends TimeHorizonEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Long(int i, IntRange years) {
            super(i, years, null);
            Intrinsics.checkNotNullParameter(years, "years");
        }
    }

    /* compiled from: TimeHorizonEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$VeryLong;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "defaultYear", "", "years", "Lkotlin/ranges/IntRange;", "<init>", "(ILkotlin/ranges/IntRange;)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class VeryLong extends TimeHorizonEntity {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VeryLong(int i, IntRange years) {
            super(i, years, null);
            Intrinsics.checkNotNullParameter(years, "years");
        }
    }

    /* compiled from: TimeHorizonEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity$Undefined;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Undefined extends TimeHorizonEntity {
        public static final Undefined INSTANCE = new Undefined();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Undefined)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 516526967;
        }

        public String toString() {
            return "Undefined";
        }

        private Undefined() {
            super(0, new IntRange(0, 0), null);
        }
    }
}
