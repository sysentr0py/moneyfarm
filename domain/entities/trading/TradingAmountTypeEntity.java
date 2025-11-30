package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingAmountTypeEntity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingAmountTypeEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Quantity", "Money", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingAmountTypeEntity implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradingAmountTypeEntity[] $VALUES;
    private final String key;
    public static final TradingAmountTypeEntity Quantity = new TradingAmountTypeEntity("Quantity", 0, "quantity");
    public static final TradingAmountTypeEntity Money = new TradingAmountTypeEntity("Money", 1, "money");

    private static final /* synthetic */ TradingAmountTypeEntity[] $values() {
        return new TradingAmountTypeEntity[]{Quantity, Money};
    }

    public static EnumEntries<TradingAmountTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static TradingAmountTypeEntity valueOf(String str) {
        return (TradingAmountTypeEntity) Enum.valueOf(TradingAmountTypeEntity.class, str);
    }

    public static TradingAmountTypeEntity[] values() {
        return (TradingAmountTypeEntity[]) $VALUES.clone();
    }

    private TradingAmountTypeEntity(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        TradingAmountTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
