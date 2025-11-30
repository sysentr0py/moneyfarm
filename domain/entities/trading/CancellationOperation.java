package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingStatus.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/CancellationOperation;", "", "<init>", "(Ljava/lang/String;I)V", "Cancel", "PlaceOrderAgain", "None", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CancellationOperation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CancellationOperation[] $VALUES;
    public static final CancellationOperation Cancel = new CancellationOperation("Cancel", 0);
    public static final CancellationOperation PlaceOrderAgain = new CancellationOperation("PlaceOrderAgain", 1);
    public static final CancellationOperation None = new CancellationOperation("None", 2);

    private static final /* synthetic */ CancellationOperation[] $values() {
        return new CancellationOperation[]{Cancel, PlaceOrderAgain, None};
    }

    public static EnumEntries<CancellationOperation> getEntries() {
        return $ENTRIES;
    }

    public static CancellationOperation valueOf(String str) {
        return (CancellationOperation) Enum.valueOf(CancellationOperation.class, str);
    }

    public static CancellationOperation[] values() {
        return (CancellationOperation[]) $VALUES.clone();
    }

    private CancellationOperation(String str, int i) {
    }

    static {
        CancellationOperation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
