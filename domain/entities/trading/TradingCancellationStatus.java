package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingStatus.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/TradingCancellationStatus;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Active", "Requested", "Sent", "Acknowledged", "Complete", "Rejected", "Unknown", "cancellationIsInProgress", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingCancellationStatus implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TradingCancellationStatus[] $VALUES;
    private final String key;

    @Deprecated(message = "Active status is deprecated, but still used, phase out accordingly")
    public static final TradingCancellationStatus Active = new TradingCancellationStatus("Active", 0, AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
    public static final TradingCancellationStatus Requested = new TradingCancellationStatus("Requested", 1, "requested");
    public static final TradingCancellationStatus Sent = new TradingCancellationStatus("Sent", 2, "sent");
    public static final TradingCancellationStatus Acknowledged = new TradingCancellationStatus("Acknowledged", 3, "acknowledged");
    public static final TradingCancellationStatus Complete = new TradingCancellationStatus("Complete", 4, "completed");
    public static final TradingCancellationStatus Rejected = new TradingCancellationStatus("Rejected", 5, "rejected");
    public static final TradingCancellationStatus Unknown = new TradingCancellationStatus("Unknown", 6, "");

    private static final /* synthetic */ TradingCancellationStatus[] $values() {
        return new TradingCancellationStatus[]{Active, Requested, Sent, Acknowledged, Complete, Rejected, Unknown};
    }

    public static EnumEntries<TradingCancellationStatus> getEntries() {
        return $ENTRIES;
    }

    public static TradingCancellationStatus valueOf(String str) {
        return (TradingCancellationStatus) Enum.valueOf(TradingCancellationStatus.class, str);
    }

    public static TradingCancellationStatus[] values() {
        return (TradingCancellationStatus[]) $VALUES.clone();
    }

    private TradingCancellationStatus(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        TradingCancellationStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final boolean cancellationIsInProgress() {
        return CollectionsKt.listOf((Object[]) new TradingCancellationStatus[]{Complete, Requested, Sent, Acknowledged, Active}).contains(this);
    }
}
