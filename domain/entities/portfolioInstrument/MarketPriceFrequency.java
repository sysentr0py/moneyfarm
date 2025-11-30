package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketPriceFrequency.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/MarketPriceFrequency;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Minute", "Hour", "Day", "Month", "Year", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MarketPriceFrequency {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketPriceFrequency[] $VALUES;
    private final String value;
    public static final MarketPriceFrequency Minute = new MarketPriceFrequency("Minute", 0, "m");
    public static final MarketPriceFrequency Hour = new MarketPriceFrequency("Hour", 1, "h");
    public static final MarketPriceFrequency Day = new MarketPriceFrequency("Day", 2, "D");
    public static final MarketPriceFrequency Month = new MarketPriceFrequency("Month", 3, "M");
    public static final MarketPriceFrequency Year = new MarketPriceFrequency("Year", 4, "Y");

    private static final /* synthetic */ MarketPriceFrequency[] $values() {
        return new MarketPriceFrequency[]{Minute, Hour, Day, Month, Year};
    }

    public static EnumEntries<MarketPriceFrequency> getEntries() {
        return $ENTRIES;
    }

    public static MarketPriceFrequency valueOf(String str) {
        return (MarketPriceFrequency) Enum.valueOf(MarketPriceFrequency.class, str);
    }

    public static MarketPriceFrequency[] values() {
        return (MarketPriceFrequency[]) $VALUES.clone();
    }

    private MarketPriceFrequency(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        MarketPriceFrequency[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
