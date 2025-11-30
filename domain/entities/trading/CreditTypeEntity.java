package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CreditTypeEntity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/CreditTypeEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AccruedInterestWithholdingTax", "IssueDiscountWithholdingTax", "Unknown", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CreditTypeEntity implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CreditTypeEntity[] $VALUES;
    public static final CreditTypeEntity AccruedInterestWithholdingTax = new CreditTypeEntity("AccruedInterestWithholdingTax", 0, "accrued-interest-withholding-tax-credit");
    public static final CreditTypeEntity IssueDiscountWithholdingTax = new CreditTypeEntity("IssueDiscountWithholdingTax", 1, "issue-discount-withholding-tax-credit");
    public static final CreditTypeEntity Unknown = new CreditTypeEntity("Unknown", 2, "");
    private final String key;

    private static final /* synthetic */ CreditTypeEntity[] $values() {
        return new CreditTypeEntity[]{AccruedInterestWithholdingTax, IssueDiscountWithholdingTax, Unknown};
    }

    public static EnumEntries<CreditTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static CreditTypeEntity valueOf(String str) {
        return (CreditTypeEntity) Enum.valueOf(CreditTypeEntity.class, str);
    }

    public static CreditTypeEntity[] values() {
        return (CreditTypeEntity[]) $VALUES.clone();
    }

    private CreditTypeEntity(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        CreditTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
