package com.moneyfarm.data.p002enum;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioAction.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/enum/PortfolioAction;", "", "<init>", "(Ljava/lang/String;I)V", "Rename", "Delete", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioAction[] $VALUES;
    public static final PortfolioAction Rename = new PortfolioAction("Rename", 0);
    public static final PortfolioAction Delete = new PortfolioAction("Delete", 1);

    private static final /* synthetic */ PortfolioAction[] $values() {
        return new PortfolioAction[]{Rename, Delete};
    }

    public static EnumEntries<PortfolioAction> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioAction valueOf(String str) {
        return (PortfolioAction) Enum.valueOf(PortfolioAction.class, str);
    }

    public static PortfolioAction[] values() {
        return (PortfolioAction[]) $VALUES.clone();
    }

    private PortfolioAction(String str, int i) {
    }

    static {
        PortfolioAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
