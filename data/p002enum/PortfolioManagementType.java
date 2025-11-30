package com.moneyfarm.data.p002enum;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.InvestmentStrategyKt;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioManagementType.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/enum/PortfolioManagementType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "creationKey", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getCreationKey", "DISCRETIONARY", "ADVISORY", "XO", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioManagementType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioManagementType[] $VALUES;
    private final String creationKey;
    private final String key;
    public static final PortfolioManagementType DISCRETIONARY = new PortfolioManagementType("DISCRETIONARY", 0, InvestmentStrategyKt.DISCRETIONARY_KEY, "Discretionary");
    public static final PortfolioManagementType ADVISORY = new PortfolioManagementType("ADVISORY", 1, InvestmentStrategyKt.ADVISORY_KEY, "Advisory");
    public static final PortfolioManagementType XO = new PortfolioManagementType("XO", 2, "xo", "XO");

    private static final /* synthetic */ PortfolioManagementType[] $values() {
        return new PortfolioManagementType[]{DISCRETIONARY, ADVISORY, XO};
    }

    public static EnumEntries<PortfolioManagementType> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioManagementType valueOf(String str) {
        return (PortfolioManagementType) Enum.valueOf(PortfolioManagementType.class, str);
    }

    public static PortfolioManagementType[] values() {
        return (PortfolioManagementType[]) $VALUES.clone();
    }

    private PortfolioManagementType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.creationKey = str3;
    }

    public final String getCreationKey() {
        return this.creationKey;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        PortfolioManagementType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
