package com.moneyfarm.data.publicApi;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.SerialName;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InvestmentAllocation.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Fixed", PortfolioUnlockActivity.PortfolioUnlockFragment.MANAGED_STRING_KEY, "ManagedComponents", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvestmentAllocation implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentAllocation[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final InvestmentAllocation DEFAULT;

    @SerializedName(InvestmentAllocationKt.FIXED_KEY)
    @SerialName(InvestmentAllocationKt.FIXED_KEY)
    public static final InvestmentAllocation Fixed = new InvestmentAllocation("Fixed", 0, InvestmentAllocationKt.FIXED_KEY);

    @SerializedName(InvestmentAllocationKt.MANAGED_KEY)
    @SerialName(InvestmentAllocationKt.MANAGED_KEY)
    public static final InvestmentAllocation Managed;

    @SerializedName(InvestmentAllocationKt.MANAGED_COMPONENTS_KEY)
    @SerialName(InvestmentAllocationKt.MANAGED_COMPONENTS_KEY)
    public static final InvestmentAllocation ManagedComponents;
    private final String key;

    private static final /* synthetic */ InvestmentAllocation[] $values() {
        return new InvestmentAllocation[]{Fixed, Managed, ManagedComponents};
    }

    public static EnumEntries<InvestmentAllocation> getEntries() {
        return $ENTRIES;
    }

    public static InvestmentAllocation valueOf(String str) {
        return (InvestmentAllocation) Enum.valueOf(InvestmentAllocation.class, str);
    }

    public static InvestmentAllocation[] values() {
        return (InvestmentAllocation[]) $VALUES.clone();
    }

    private InvestmentAllocation(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        InvestmentAllocation investmentAllocation = new InvestmentAllocation(PortfolioUnlockActivity.PortfolioUnlockFragment.MANAGED_STRING_KEY, 1, InvestmentAllocationKt.MANAGED_KEY);
        Managed = investmentAllocation;
        ManagedComponents = new InvestmentAllocation("ManagedComponents", 2, InvestmentAllocationKt.MANAGED_COMPONENTS_KEY);
        InvestmentAllocation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        DEFAULT = investmentAllocation;
    }

    /* compiled from: InvestmentAllocation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/data/publicApi/InvestmentAllocation$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "getDEFAULT", "()Lcom/moneyfarm/data/publicApi/InvestmentAllocation;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvestmentAllocation getDEFAULT() {
            return InvestmentAllocation.DEFAULT;
        }
    }
}
