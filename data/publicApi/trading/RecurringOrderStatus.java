package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RecurringOrderStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/RecurringOrderStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Active", "Cancelled", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RecurringOrderStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecurringOrderStatus[] $VALUES;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    @SerialName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    public static final RecurringOrderStatus Active = new RecurringOrderStatus("Active", 0, AppMeasurementSdk.ConditionalUserProperty.ACTIVE);

    @SerializedName("cancelled")
    @SerialName("cancelled")
    public static final RecurringOrderStatus Cancelled = new RecurringOrderStatus("Cancelled", 1, "cancelled");
    private final String value;

    private static final /* synthetic */ RecurringOrderStatus[] $values() {
        return new RecurringOrderStatus[]{Active, Cancelled};
    }

    public static EnumEntries<RecurringOrderStatus> getEntries() {
        return $ENTRIES;
    }

    public static RecurringOrderStatus valueOf(String str) {
        return (RecurringOrderStatus) Enum.valueOf(RecurringOrderStatus.class, str);
    }

    public static RecurringOrderStatus[] values() {
        return (RecurringOrderStatus[]) $VALUES.clone();
    }

    private RecurringOrderStatus(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        RecurringOrderStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
