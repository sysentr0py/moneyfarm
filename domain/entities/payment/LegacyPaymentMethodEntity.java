package com.moneyfarm.domain.entities.payment;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LegacyPaymentMethodEntity.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/LegacyPaymentMethodEntity;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "DirectDebit", "Cash", "PSD2", "WireTransfer", "IsaTransfer", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LegacyPaymentMethodEntity implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LegacyPaymentMethodEntity[] $VALUES;
    public static final LegacyPaymentMethodEntity DirectDebit = new LegacyPaymentMethodEntity("DirectDebit", 0);
    public static final LegacyPaymentMethodEntity Cash = new LegacyPaymentMethodEntity("Cash", 1);
    public static final LegacyPaymentMethodEntity PSD2 = new LegacyPaymentMethodEntity("PSD2", 2);
    public static final LegacyPaymentMethodEntity WireTransfer = new LegacyPaymentMethodEntity("WireTransfer", 3);
    public static final LegacyPaymentMethodEntity IsaTransfer = new LegacyPaymentMethodEntity("IsaTransfer", 4);

    private static final /* synthetic */ LegacyPaymentMethodEntity[] $values() {
        return new LegacyPaymentMethodEntity[]{DirectDebit, Cash, PSD2, WireTransfer, IsaTransfer};
    }

    public static EnumEntries<LegacyPaymentMethodEntity> getEntries() {
        return $ENTRIES;
    }

    public static LegacyPaymentMethodEntity valueOf(String str) {
        return (LegacyPaymentMethodEntity) Enum.valueOf(LegacyPaymentMethodEntity.class, str);
    }

    public static LegacyPaymentMethodEntity[] values() {
        return (LegacyPaymentMethodEntity[]) $VALUES.clone();
    }

    private LegacyPaymentMethodEntity(String str, int i) {
    }

    static {
        LegacyPaymentMethodEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
