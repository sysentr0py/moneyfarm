package com.moneyfarm.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BigDecimalExt.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"roundToMultiple", "Ljava/math/BigDecimal;", "multiple", "roundingMode", "Ljava/math/RoundingMode;", "domain_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BigDecimalExtKt {
    public static final BigDecimal roundToMultiple(BigDecimal bigDecimal, BigDecimal multiple, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        Intrinsics.checkNotNullParameter(multiple, "multiple");
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        BigDecimal divide = bigDecimal.divide(multiple, 0, roundingMode);
        Intrinsics.checkNotNullExpressionValue(divide, "divide(...)");
        BigDecimal multiply = divide.multiply(multiple);
        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        return multiply;
    }

    public static /* synthetic */ BigDecimal roundToMultiple$default(BigDecimal bigDecimal, BigDecimal bigDecimal2, RoundingMode roundingMode, int i, Object obj) {
        if ((i & 2) != 0) {
            roundingMode = RoundingMode.HALF_UP;
        }
        return roundToMultiple(bigDecimal, bigDecimal2, roundingMode);
    }
}
