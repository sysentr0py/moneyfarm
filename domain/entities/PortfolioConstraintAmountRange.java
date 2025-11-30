package com.moneyfarm.domain.entities;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: PortfolioConstraintAmountRange.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\u000b\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "Ljava/io/Serializable;", "min", "Ljava/math/BigDecimal;", "max", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "contains", "", "value", "start", "end", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioConstraintAmountRange implements Serializable {
    private final BigDecimal max;
    private final BigDecimal min;

    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioConstraintAmountRange() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public PortfolioConstraintAmountRange(BigDecimal min, BigDecimal max) {
        Intrinsics.checkNotNullParameter(min, "min");
        Intrinsics.checkNotNullParameter(max, "max");
        this.min = min;
        this.max = max;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PortfolioConstraintAmountRange(BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bigDecimal, bigDecimal2);
        if ((i & 1) != 0) {
            bigDecimal = BigDecimal.valueOf(0.0d);
            Intrinsics.checkNotNullExpressionValue(bigDecimal, "valueOf(...)");
        }
        if ((i & 2) != 0) {
            bigDecimal2 = BigDecimal.valueOf(Double.MAX_VALUE);
            Intrinsics.checkNotNullExpressionValue(bigDecimal2, "valueOf(...)");
        }
    }

    public final boolean contains(BigDecimal value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return RangesKt.rangeTo(this.min, this.max).contains(value);
    }

    /* renamed from: start, reason: from getter */
    public final BigDecimal getMin() {
        return this.min;
    }

    /* renamed from: end, reason: from getter */
    public final BigDecimal getMax() {
        return this.max;
    }
}
