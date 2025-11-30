package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CorporateActionStatus.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionStatus;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Upcoming", "Active", "Complete", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionStatus implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CorporateActionStatus[] $VALUES;
    private final String key;

    @SerializedName("upcoming")
    @SerialName("upcoming")
    public static final CorporateActionStatus Upcoming = new CorporateActionStatus("Upcoming", 0, "upcoming");

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    @SerialName(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)
    public static final CorporateActionStatus Active = new CorporateActionStatus("Active", 1, AppMeasurementSdk.ConditionalUserProperty.ACTIVE);

    @SerializedName("complete")
    @SerialName("complete")
    public static final CorporateActionStatus Complete = new CorporateActionStatus("Complete", 2, "complete");

    private static final /* synthetic */ CorporateActionStatus[] $values() {
        return new CorporateActionStatus[]{Upcoming, Active, Complete};
    }

    public static EnumEntries<CorporateActionStatus> getEntries() {
        return $ENTRIES;
    }

    public static CorporateActionStatus valueOf(String str) {
        return (CorporateActionStatus) Enum.valueOf(CorporateActionStatus.class, str);
    }

    public static CorporateActionStatus[] values() {
        return (CorporateActionStatus[]) $VALUES.clone();
    }

    private CorporateActionStatus(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        CorporateActionStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
