package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CellFormItemType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ui/common/CellFormItemType;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "InputAmount", "InputPhone", "InputSecure", "InputText", "SelectionBase", "Selection", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class CellFormItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CellFormItemType[] $VALUES;
    public static final CellFormItemType Empty = new CellFormItemType("Empty", 0);
    public static final CellFormItemType InputAmount = new CellFormItemType("InputAmount", 1);
    public static final CellFormItemType InputPhone = new CellFormItemType("InputPhone", 2);
    public static final CellFormItemType InputSecure = new CellFormItemType("InputSecure", 3);
    public static final CellFormItemType InputText = new CellFormItemType("InputText", 4);
    public static final CellFormItemType SelectionBase = new CellFormItemType("SelectionBase", 5);
    public static final CellFormItemType Selection = new CellFormItemType("Selection", 6);

    private static final /* synthetic */ CellFormItemType[] $values() {
        return new CellFormItemType[]{Empty, InputAmount, InputPhone, InputSecure, InputText, SelectionBase, Selection};
    }

    public static EnumEntries<CellFormItemType> getEntries() {
        return $ENTRIES;
    }

    public static CellFormItemType valueOf(String str) {
        return (CellFormItemType) Enum.valueOf(CellFormItemType.class, str);
    }

    public static CellFormItemType[] values() {
        return (CellFormItemType[]) $VALUES.clone();
    }

    private CellFormItemType(String str, int i) {
    }

    static {
        CellFormItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
