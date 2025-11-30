package com.moneyfarm.sections.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PensionInfoScreen.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/pension/BottomSheetIds;", "", "<init>", "(Ljava/lang/String;I)V", "FAQ1", "FAQ2", "FAQ3", "WebRedirect", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BottomSheetIds {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BottomSheetIds[] $VALUES;
    public static final BottomSheetIds FAQ1 = new BottomSheetIds("FAQ1", 0);
    public static final BottomSheetIds FAQ2 = new BottomSheetIds("FAQ2", 1);
    public static final BottomSheetIds FAQ3 = new BottomSheetIds("FAQ3", 2);
    public static final BottomSheetIds WebRedirect = new BottomSheetIds("WebRedirect", 3);

    private static final /* synthetic */ BottomSheetIds[] $values() {
        return new BottomSheetIds[]{FAQ1, FAQ2, FAQ3, WebRedirect};
    }

    public static EnumEntries<BottomSheetIds> getEntries() {
        return $ENTRIES;
    }

    public static BottomSheetIds valueOf(String str) {
        return (BottomSheetIds) Enum.valueOf(BottomSheetIds.class, str);
    }

    public static BottomSheetIds[] values() {
        return (BottomSheetIds[]) $VALUES.clone();
    }

    static {
        BottomSheetIds[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BottomSheetIds(String str, int i) {
    }
}
