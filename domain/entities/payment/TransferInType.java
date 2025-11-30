package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TransferInType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/TransferInType;", "", "<init>", "(Ljava/lang/String;I)V", "ISA", "SIPP", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TransferInType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransferInType[] $VALUES;
    public static final TransferInType ISA = new TransferInType("ISA", 0);
    public static final TransferInType SIPP = new TransferInType("SIPP", 1);

    private static final /* synthetic */ TransferInType[] $values() {
        return new TransferInType[]{ISA, SIPP};
    }

    public static EnumEntries<TransferInType> getEntries() {
        return $ENTRIES;
    }

    public static TransferInType valueOf(String str) {
        return (TransferInType) Enum.valueOf(TransferInType.class, str);
    }

    public static TransferInType[] values() {
        return (TransferInType[]) $VALUES.clone();
    }

    private TransferInType(String str, int i) {
    }

    static {
        TransferInType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
