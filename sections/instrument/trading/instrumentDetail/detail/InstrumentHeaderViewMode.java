package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingInstrumentHeader.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/detail/InstrumentHeaderViewMode;", "", "<init>", "(Ljava/lang/String;I)V", "Trading", "InstrumentDetails", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentHeaderViewMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentHeaderViewMode[] $VALUES;
    public static final InstrumentHeaderViewMode Trading = new InstrumentHeaderViewMode("Trading", 0);
    public static final InstrumentHeaderViewMode InstrumentDetails = new InstrumentHeaderViewMode("InstrumentDetails", 1);

    private static final /* synthetic */ InstrumentHeaderViewMode[] $values() {
        return new InstrumentHeaderViewMode[]{Trading, InstrumentDetails};
    }

    public static EnumEntries<InstrumentHeaderViewMode> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentHeaderViewMode valueOf(String str) {
        return (InstrumentHeaderViewMode) Enum.valueOf(InstrumentHeaderViewMode.class, str);
    }

    public static InstrumentHeaderViewMode[] values() {
        return (InstrumentHeaderViewMode[]) $VALUES.clone();
    }

    private InstrumentHeaderViewMode(String str, int i) {
    }

    static {
        InstrumentHeaderViewMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
