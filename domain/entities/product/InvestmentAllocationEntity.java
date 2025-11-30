package com.moneyfarm.domain.entities.product;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InvestmentAllocationEntity.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Fixed", PortfolioUnlockActivity.PortfolioUnlockFragment.MANAGED_STRING_KEY, "ManagedComponents", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvestmentAllocationEntity implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentAllocationEntity[] $VALUES;
    public static final InvestmentAllocationEntity Undefined = new InvestmentAllocationEntity("Undefined", 0);
    public static final InvestmentAllocationEntity Fixed = new InvestmentAllocationEntity("Fixed", 1);
    public static final InvestmentAllocationEntity Managed = new InvestmentAllocationEntity(PortfolioUnlockActivity.PortfolioUnlockFragment.MANAGED_STRING_KEY, 2);
    public static final InvestmentAllocationEntity ManagedComponents = new InvestmentAllocationEntity("ManagedComponents", 3);

    private static final /* synthetic */ InvestmentAllocationEntity[] $values() {
        return new InvestmentAllocationEntity[]{Undefined, Fixed, Managed, ManagedComponents};
    }

    public static EnumEntries<InvestmentAllocationEntity> getEntries() {
        return $ENTRIES;
    }

    public static InvestmentAllocationEntity valueOf(String str) {
        return (InvestmentAllocationEntity) Enum.valueOf(InvestmentAllocationEntity.class, str);
    }

    public static InvestmentAllocationEntity[] values() {
        return (InvestmentAllocationEntity[]) $VALUES.clone();
    }

    private InvestmentAllocationEntity(String str, int i) {
    }

    static {
        InvestmentAllocationEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
