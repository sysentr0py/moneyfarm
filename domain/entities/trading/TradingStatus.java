package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingStatus.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingStatus;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Pending", "Accepted", "PartiallyFilled", "Filled", "Rejected", "Expired", "PartiallyFilledExpired", "Cancelled", "PartiallyFilledCancelled", "MissingResource", "Unknown", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingStatus implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradingStatus[] $VALUES;
    private final String key;
    public static final TradingStatus Pending = new TradingStatus("Pending", 0, "pending");
    public static final TradingStatus Accepted = new TradingStatus("Accepted", 1, "accepted");
    public static final TradingStatus PartiallyFilled = new TradingStatus("PartiallyFilled", 2, "partially-filled");
    public static final TradingStatus Filled = new TradingStatus("Filled", 3, "filled");
    public static final TradingStatus Rejected = new TradingStatus("Rejected", 4, "rejected");
    public static final TradingStatus Expired = new TradingStatus("Expired", 5, "expired");
    public static final TradingStatus PartiallyFilledExpired = new TradingStatus("PartiallyFilledExpired", 6, "partially-filled-expired");
    public static final TradingStatus Cancelled = new TradingStatus("Cancelled", 7, "cancelled");
    public static final TradingStatus PartiallyFilledCancelled = new TradingStatus("PartiallyFilledCancelled", 8, "partially-filled-cancelled");
    public static final TradingStatus MissingResource = new TradingStatus("MissingResource", 9, "missing-resources");
    public static final TradingStatus Unknown = new TradingStatus("Unknown", 10, "");

    private static final /* synthetic */ TradingStatus[] $values() {
        return new TradingStatus[]{Pending, Accepted, PartiallyFilled, Filled, Rejected, Expired, PartiallyFilledExpired, Cancelled, PartiallyFilledCancelled, MissingResource, Unknown};
    }

    public static EnumEntries<TradingStatus> getEntries() {
        return $ENTRIES;
    }

    public static TradingStatus valueOf(String str) {
        return (TradingStatus) Enum.valueOf(TradingStatus.class, str);
    }

    public static TradingStatus[] values() {
        return (TradingStatus[]) $VALUES.clone();
    }

    private TradingStatus(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        TradingStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
