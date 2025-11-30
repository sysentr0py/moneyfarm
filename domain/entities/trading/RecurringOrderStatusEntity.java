package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RecurringOrderStatusEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/RecurringOrderStatusEntity;", "", "<init>", "(Ljava/lang/String;I)V", "Active", "Cancelled", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RecurringOrderStatusEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecurringOrderStatusEntity[] $VALUES;
    public static final RecurringOrderStatusEntity Active = new RecurringOrderStatusEntity("Active", 0);
    public static final RecurringOrderStatusEntity Cancelled = new RecurringOrderStatusEntity("Cancelled", 1);

    private static final /* synthetic */ RecurringOrderStatusEntity[] $values() {
        return new RecurringOrderStatusEntity[]{Active, Cancelled};
    }

    public static EnumEntries<RecurringOrderStatusEntity> getEntries() {
        return $ENTRIES;
    }

    public static RecurringOrderStatusEntity valueOf(String str) {
        return (RecurringOrderStatusEntity) Enum.valueOf(RecurringOrderStatusEntity.class, str);
    }

    public static RecurringOrderStatusEntity[] values() {
        return (RecurringOrderStatusEntity[]) $VALUES.clone();
    }

    private RecurringOrderStatusEntity(String str, int i) {
    }

    static {
        RecurringOrderStatusEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
