package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TradingOrder.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/MissingResource;", "", "<init>", "(Ljava/lang/String;I)V", "EX_ANTE_REPORT", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MissingResource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MissingResource[] $VALUES;

    @SerializedName("ex-ante-report")
    @SerialName("ex-ante-report")
    public static final MissingResource EX_ANTE_REPORT = new MissingResource("EX_ANTE_REPORT", 0);

    private static final /* synthetic */ MissingResource[] $values() {
        return new MissingResource[]{EX_ANTE_REPORT};
    }

    public static EnumEntries<MissingResource> getEntries() {
        return $ENTRIES;
    }

    public static MissingResource valueOf(String str) {
        return (MissingResource) Enum.valueOf(MissingResource.class, str);
    }

    public static MissingResource[] values() {
        return (MissingResource[]) $VALUES.clone();
    }

    private MissingResource(String str, int i) {
    }

    static {
        MissingResource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
