package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/HistoricalPerformanceInfo;", "", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "Month", "Year", "Year5", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class HistoricalPerformanceInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HistoricalPerformanceInfo[] $VALUES;
    public static final HistoricalPerformanceInfo Month = new HistoricalPerformanceInfo("Month", 0, MfSSmithersKey.INSTANCE.m15218x4a23e6ce());
    public static final HistoricalPerformanceInfo Year = new HistoricalPerformanceInfo("Year", 1, MfSSmithersKey.INSTANCE.m15219xa95b843b());
    public static final HistoricalPerformanceInfo Year5 = new HistoricalPerformanceInfo("Year5", 2, MfSSmithersKey.INSTANCE.m15217xdb6ca80d());
    private final String title;

    private static final /* synthetic */ HistoricalPerformanceInfo[] $values() {
        return new HistoricalPerformanceInfo[]{Month, Year, Year5};
    }

    public static EnumEntries<HistoricalPerformanceInfo> getEntries() {
        return $ENTRIES;
    }

    public static HistoricalPerformanceInfo valueOf(String str) {
        return (HistoricalPerformanceInfo) Enum.valueOf(HistoricalPerformanceInfo.class, str);
    }

    public static HistoricalPerformanceInfo[] values() {
        return (HistoricalPerformanceInfo[]) $VALUES.clone();
    }

    private HistoricalPerformanceInfo(String str, int i, String str2) {
        this.title = str2;
    }

    /* renamed from: getTitle-JxLJQgU, reason: not valid java name and from getter */
    public final String getTitle() {
        return this.title;
    }

    static {
        HistoricalPerformanceInfo[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
