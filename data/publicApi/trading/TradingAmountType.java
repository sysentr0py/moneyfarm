package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingAmountType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/TradingAmountType;", "", "<init>", "(Ljava/lang/String;I)V", "Quantity", "Money", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingAmountType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradingAmountType[] $VALUES;

    @SerializedName("quantity")
    @SerialName("quantity")
    public static final TradingAmountType Quantity = new TradingAmountType("Quantity", 0);

    @SerializedName("money")
    @SerialName("money")
    public static final TradingAmountType Money = new TradingAmountType("Money", 1);

    private static final /* synthetic */ TradingAmountType[] $values() {
        return new TradingAmountType[]{Quantity, Money};
    }

    public static EnumEntries<TradingAmountType> getEntries() {
        return $ENTRIES;
    }

    public static TradingAmountType valueOf(String str) {
        return (TradingAmountType) Enum.valueOf(TradingAmountType.class, str);
    }

    public static TradingAmountType[] values() {
        return (TradingAmountType[]) $VALUES.clone();
    }

    private TradingAmountType(String str, int i) {
    }

    static {
        TradingAmountType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
