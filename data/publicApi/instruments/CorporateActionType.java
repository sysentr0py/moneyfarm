package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CorporateActionType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/CorporateActionType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Mandatory", "Voluntary", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CorporateActionType[] $VALUES;

    @SerializedName("mandatory")
    @SerialName("mandatory")
    public static final CorporateActionType Mandatory = new CorporateActionType("Mandatory", 0, "mandatory");

    @SerializedName("voluntary")
    @SerialName("voluntary")
    public static final CorporateActionType Voluntary = new CorporateActionType("Voluntary", 1, "voluntary");
    private final String value;

    private static final /* synthetic */ CorporateActionType[] $values() {
        return new CorporateActionType[]{Mandatory, Voluntary};
    }

    public static EnumEntries<CorporateActionType> getEntries() {
        return $ENTRIES;
    }

    public static CorporateActionType valueOf(String str) {
        return (CorporateActionType) Enum.valueOf(CorporateActionType.class, str);
    }

    public static CorporateActionType[] values() {
        return (CorporateActionType[]) $VALUES.clone();
    }

    private CorporateActionType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        CorporateActionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
