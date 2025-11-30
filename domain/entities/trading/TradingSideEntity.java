package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingSideEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingSideEntity;", "", "<init>", "(Ljava/lang/String;I)V", "Sell", "Buy", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingSideEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradingSideEntity[] $VALUES;
    public static final TradingSideEntity Sell = new TradingSideEntity("Sell", 0);
    public static final TradingSideEntity Buy = new TradingSideEntity("Buy", 1);

    private static final /* synthetic */ TradingSideEntity[] $values() {
        return new TradingSideEntity[]{Sell, Buy};
    }

    public static EnumEntries<TradingSideEntity> getEntries() {
        return $ENTRIES;
    }

    public static TradingSideEntity valueOf(String str) {
        return (TradingSideEntity) Enum.valueOf(TradingSideEntity.class, str);
    }

    public static TradingSideEntity[] values() {
        return (TradingSideEntity[]) $VALUES.clone();
    }

    private TradingSideEntity(String str, int i) {
    }

    static {
        TradingSideEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
