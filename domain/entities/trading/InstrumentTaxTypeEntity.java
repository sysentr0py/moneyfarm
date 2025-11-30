package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentTaxTypeEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/InstrumentTaxTypeEntity;", "", "<init>", "(Ljava/lang/String;I)V", "WithholdingTaxAccruedInterest", "WithholdingTaxIssueDiscount", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTaxTypeEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentTaxTypeEntity[] $VALUES;
    public static final InstrumentTaxTypeEntity WithholdingTaxAccruedInterest = new InstrumentTaxTypeEntity("WithholdingTaxAccruedInterest", 0);
    public static final InstrumentTaxTypeEntity WithholdingTaxIssueDiscount = new InstrumentTaxTypeEntity("WithholdingTaxIssueDiscount", 1);

    private static final /* synthetic */ InstrumentTaxTypeEntity[] $values() {
        return new InstrumentTaxTypeEntity[]{WithholdingTaxAccruedInterest, WithholdingTaxIssueDiscount};
    }

    public static EnumEntries<InstrumentTaxTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentTaxTypeEntity valueOf(String str) {
        return (InstrumentTaxTypeEntity) Enum.valueOf(InstrumentTaxTypeEntity.class, str);
    }

    public static InstrumentTaxTypeEntity[] values() {
        return (InstrumentTaxTypeEntity[]) $VALUES.clone();
    }

    private InstrumentTaxTypeEntity(String str, int i) {
    }

    static {
        InstrumentTaxTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
