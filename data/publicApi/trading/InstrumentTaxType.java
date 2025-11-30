package com.moneyfarm.data.publicApi.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentTaxType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxType;", "", "<init>", "(Ljava/lang/String;I)V", "WithholdingTaxAccruedInterest", "WithholdingTaxIssueDiscount", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InstrumentTaxType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentTaxType[] $VALUES;

    @SerializedName("withholding-tax-accrued-interest")
    @SerialName("withholding-tax-accrued-interest")
    public static final InstrumentTaxType WithholdingTaxAccruedInterest = new InstrumentTaxType("WithholdingTaxAccruedInterest", 0);

    @SerializedName("withholding-tax-issue-discount")
    @SerialName("withholding-tax-issue-discount")
    public static final InstrumentTaxType WithholdingTaxIssueDiscount = new InstrumentTaxType("WithholdingTaxIssueDiscount", 1);

    private static final /* synthetic */ InstrumentTaxType[] $values() {
        return new InstrumentTaxType[]{WithholdingTaxAccruedInterest, WithholdingTaxIssueDiscount};
    }

    public static EnumEntries<InstrumentTaxType> getEntries() {
        return $ENTRIES;
    }

    public static InstrumentTaxType valueOf(String str) {
        return (InstrumentTaxType) Enum.valueOf(InstrumentTaxType.class, str);
    }

    public static InstrumentTaxType[] values() {
        return (InstrumentTaxType[]) $VALUES.clone();
    }

    private InstrumentTaxType(String str, int i) {
    }

    static {
        InstrumentTaxType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
