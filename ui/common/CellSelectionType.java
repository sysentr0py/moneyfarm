package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CellSelectionType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/common/CellSelectionType;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Detailed", "DetailedWithCTA", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellSelectionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CellSelectionType[] $VALUES;
    public static final CellSelectionType Empty = new CellSelectionType("Empty", 0);
    public static final CellSelectionType Detailed = new CellSelectionType("Detailed", 1);
    public static final CellSelectionType DetailedWithCTA = new CellSelectionType("DetailedWithCTA", 2);

    private static final /* synthetic */ CellSelectionType[] $values() {
        return new CellSelectionType[]{Empty, Detailed, DetailedWithCTA};
    }

    public static EnumEntries<CellSelectionType> getEntries() {
        return $ENTRIES;
    }

    public static CellSelectionType valueOf(String str) {
        return (CellSelectionType) Enum.valueOf(CellSelectionType.class, str);
    }

    public static CellSelectionType[] values() {
        return (CellSelectionType[]) $VALUES.clone();
    }

    private CellSelectionType(String str, int i) {
    }

    static {
        CellSelectionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
