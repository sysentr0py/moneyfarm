package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PaymentOrderFrequencyTypeEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/PaymentOrderFrequencyTypeEntity;", "", "<init>", "(Ljava/lang/String;I)V", "Monthly", "OneOff", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaymentOrderFrequencyTypeEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentOrderFrequencyTypeEntity[] $VALUES;
    public static final PaymentOrderFrequencyTypeEntity Monthly = new PaymentOrderFrequencyTypeEntity("Monthly", 0);
    public static final PaymentOrderFrequencyTypeEntity OneOff = new PaymentOrderFrequencyTypeEntity("OneOff", 1);

    private static final /* synthetic */ PaymentOrderFrequencyTypeEntity[] $values() {
        return new PaymentOrderFrequencyTypeEntity[]{Monthly, OneOff};
    }

    public static EnumEntries<PaymentOrderFrequencyTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static PaymentOrderFrequencyTypeEntity valueOf(String str) {
        return (PaymentOrderFrequencyTypeEntity) Enum.valueOf(PaymentOrderFrequencyTypeEntity.class, str);
    }

    public static PaymentOrderFrequencyTypeEntity[] values() {
        return (PaymentOrderFrequencyTypeEntity[]) $VALUES.clone();
    }

    private PaymentOrderFrequencyTypeEntity(String str, int i) {
    }

    static {
        PaymentOrderFrequencyTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
