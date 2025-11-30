package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CorporateActionDecisionStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionDecisionStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Approved", "Cancelled", "Completed", "Confirmed", "Preliminary", "Withdrawn", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionDecisionStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CorporateActionDecisionStatus[] $VALUES;

    @SerializedName("approved")
    @SerialName("approved")
    public static final CorporateActionDecisionStatus Approved = new CorporateActionDecisionStatus("Approved", 0, "approved");

    @SerializedName("cancelled")
    @SerialName("cancelled")
    public static final CorporateActionDecisionStatus Cancelled = new CorporateActionDecisionStatus("Cancelled", 1, "cancelled");

    @SerializedName("completed")
    @SerialName("completed")
    public static final CorporateActionDecisionStatus Completed = new CorporateActionDecisionStatus("Completed", 2, "completed");

    @SerializedName("confirmed")
    @SerialName("confirmed")
    public static final CorporateActionDecisionStatus Confirmed = new CorporateActionDecisionStatus("Confirmed", 3, "confirmed");

    @SerializedName("preliminary")
    @SerialName("preliminary")
    public static final CorporateActionDecisionStatus Preliminary = new CorporateActionDecisionStatus("Preliminary", 4, "preliminary");

    @SerializedName("withdrawn")
    @SerialName("withdrawn")
    public static final CorporateActionDecisionStatus Withdrawn = new CorporateActionDecisionStatus("Withdrawn", 5, "withdrawn");
    private final String value;

    private static final /* synthetic */ CorporateActionDecisionStatus[] $values() {
        return new CorporateActionDecisionStatus[]{Approved, Cancelled, Completed, Confirmed, Preliminary, Withdrawn};
    }

    public static EnumEntries<CorporateActionDecisionStatus> getEntries() {
        return $ENTRIES;
    }

    public static CorporateActionDecisionStatus valueOf(String str) {
        return (CorporateActionDecisionStatus) Enum.valueOf(CorporateActionDecisionStatus.class, str);
    }

    public static CorporateActionDecisionStatus[] values() {
        return (CorporateActionDecisionStatus[]) $VALUES.clone();
    }

    private CorporateActionDecisionStatus(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        CorporateActionDecisionStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
