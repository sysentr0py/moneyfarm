package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingTypeEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "", "<init>", "(Ljava/lang/String;I)V", "Market", "Limit", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingTypeEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradingTypeEntity[] $VALUES;
    public static final TradingTypeEntity Market = new TradingTypeEntity("Market", 0);
    public static final TradingTypeEntity Limit = new TradingTypeEntity("Limit", 1);

    private static final /* synthetic */ TradingTypeEntity[] $values() {
        return new TradingTypeEntity[]{Market, Limit};
    }

    public static EnumEntries<TradingTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static TradingTypeEntity valueOf(String str) {
        return (TradingTypeEntity) Enum.valueOf(TradingTypeEntity.class, str);
    }

    public static TradingTypeEntity[] values() {
        return (TradingTypeEntity[]) $VALUES.clone();
    }

    private TradingTypeEntity(String str, int i) {
    }

    static {
        TradingTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
