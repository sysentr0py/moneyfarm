package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.i18n.MfStringUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Marker;

/* compiled from: PerformanceUtils.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u001e\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a/\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\n\u001a1\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"getPerformance", "Lkotlin/Pair;", "", "", "", "useColors", "", "getPerformanceHolding", "pricePerformanceValue", "currencyCode", "(DLjava/lang/Double;Ljava/lang/String;)Lkotlin/Pair;", "getPerformanceHoldingArrows", "getPerformanceColor", "positive", "(Ljava/lang/Boolean;)I", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PerformanceUtilsKt {
    public static final Pair<String, Integer> getPerformance(double d, boolean z) {
        String str;
        String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(d);
        int performanceColor = getPerformanceColor(null);
        if (d == 0.0d) {
            str = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        } else if (StringsKt.startsWith$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 2, (Object) null)) {
            if (z) {
                performanceColor = getPerformanceColor(false);
            }
            str = StringsKt.replace$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "↓ ", false, 4, (Object) null);
        } else if (StringsKt.startsWith$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
            if (z) {
                performanceColor = getPerformanceColor(true);
            }
            str = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "↑ ", false, 4, (Object) null);
        } else {
            if (z) {
                performanceColor = getPerformanceColor(true);
            }
            str = "↑ " + formatPerformance;
        }
        return new Pair<>(str, Integer.valueOf(performanceColor));
    }

    public static final Pair<String, Integer> getPerformanceHolding(double d, Double d2, String str) {
        String str2;
        int performanceColor;
        Character ch = null;
        if (d2 != null) {
            str2 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, Math.abs(d2.doubleValue()), false, false, str, false, 22, (Object) null);
        } else {
            str2 = null;
        }
        String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(d);
        if (d == 0.0d) {
            performanceColor = getPerformanceColor(null);
            formatPerformance = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        } else if (StringsKt.startsWith$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 2, (Object) null)) {
            ch = '-';
            performanceColor = getPerformanceColor(false);
            formatPerformance = StringsKt.replace$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null);
        } else if (StringsKt.startsWith$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
            ch = '+';
            performanceColor = getPerformanceColor(true);
            formatPerformance = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        } else {
            ch = '+';
            performanceColor = getPerformanceColor(true);
        }
        StringBuilder sb = new StringBuilder();
        if (ch != null) {
            sb.append(ch.charValue());
        }
        if (str2 != null) {
            sb.append(str2);
            sb.append(" (" + ((Object) formatPerformance) + ")");
        } else {
            sb.append(formatPerformance);
        }
        return new Pair<>(sb.toString(), Integer.valueOf(performanceColor));
    }

    public static /* synthetic */ Pair getPerformanceHoldingArrows$default(double d, Double d2, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return getPerformanceHoldingArrows(d, d2, str);
    }

    public static final Pair<String, Integer> getPerformanceHoldingArrows(double d, Double d2, String str) {
        String str2;
        int performanceColor;
        Character ch = null;
        if (d2 != null) {
            str2 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, Math.abs(d2.doubleValue()), false, false, str, false, 22, (Object) null);
        } else {
            str2 = null;
        }
        String formatPerformance = MfStringUtils.INSTANCE.formatPerformance(d);
        if (d == 0.0d) {
            performanceColor = getPerformanceColor(null);
            formatPerformance = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        } else if (StringsKt.startsWith$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 2, (Object) null)) {
            ch = (char) 8595;
            performanceColor = getPerformanceColor(false);
            formatPerformance = StringsKt.replace$default(formatPerformance, InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, "", false, 4, (Object) null);
        } else if (StringsKt.startsWith$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
            ch = (char) 8593;
            performanceColor = getPerformanceColor(true);
            formatPerformance = StringsKt.replace$default(formatPerformance, Marker.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        } else {
            ch = (char) 8593;
            performanceColor = getPerformanceColor(true);
        }
        StringBuilder sb = new StringBuilder();
        if (ch != null) {
            sb.append(ch.charValue() + StringUtils.SPACE);
        }
        if (str2 != null) {
            sb.append(str2);
            sb.append(" (" + ((Object) formatPerformance) + ")");
        } else {
            sb.append(formatPerformance);
        }
        return new Pair<>(sb.toString(), Integer.valueOf(performanceColor));
    }

    public static final int getPerformanceColor(Boolean bool) {
        return Intrinsics.areEqual((Object) bool, (Object) true) ? R.color.TextLabelPositive : Intrinsics.areEqual((Object) bool, (Object) false) ? R.color.TextLabelNegative : R.color.TextLabelLight;
    }
}
