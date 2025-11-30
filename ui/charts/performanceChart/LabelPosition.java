package com.moneyfarm.ui.charts.performanceChart;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PerformanceChart.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/charts/performanceChart/LabelPosition;", "", "<init>", "(Ljava/lang/String;I)V", "ABOVE", "BELOW", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class LabelPosition {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LabelPosition[] $VALUES;
    public static final LabelPosition ABOVE = new LabelPosition("ABOVE", 0);
    public static final LabelPosition BELOW = new LabelPosition("BELOW", 1);

    private static final /* synthetic */ LabelPosition[] $values() {
        return new LabelPosition[]{ABOVE, BELOW};
    }

    public static EnumEntries<LabelPosition> getEntries() {
        return $ENTRIES;
    }

    public static LabelPosition valueOf(String str) {
        return (LabelPosition) Enum.valueOf(LabelPosition.class, str);
    }

    public static LabelPosition[] values() {
        return (LabelPosition[]) $VALUES.clone();
    }

    static {
        LabelPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LabelPosition(String str, int i) {
    }
}
