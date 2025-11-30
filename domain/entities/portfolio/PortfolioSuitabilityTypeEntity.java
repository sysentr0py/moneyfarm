package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioSuitabilityTypeEntity.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioSuitabilityTypeEntity;", "", "<init>", "(Ljava/lang/String;I)V", "UnsuitableConservative", "SuitableConservative", "SuitableLowerRisk", "SuitableRecommendedRisk", "SuitableHigherRisk", "SuitableAggressive", "UnsuitableAggressive", "isSuitable", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioSuitabilityTypeEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioSuitabilityTypeEntity[] $VALUES;
    public static final PortfolioSuitabilityTypeEntity UnsuitableConservative = new PortfolioSuitabilityTypeEntity("UnsuitableConservative", 0);
    public static final PortfolioSuitabilityTypeEntity SuitableConservative = new PortfolioSuitabilityTypeEntity("SuitableConservative", 1);
    public static final PortfolioSuitabilityTypeEntity SuitableLowerRisk = new PortfolioSuitabilityTypeEntity("SuitableLowerRisk", 2);
    public static final PortfolioSuitabilityTypeEntity SuitableRecommendedRisk = new PortfolioSuitabilityTypeEntity("SuitableRecommendedRisk", 3);
    public static final PortfolioSuitabilityTypeEntity SuitableHigherRisk = new PortfolioSuitabilityTypeEntity("SuitableHigherRisk", 4);
    public static final PortfolioSuitabilityTypeEntity SuitableAggressive = new PortfolioSuitabilityTypeEntity("SuitableAggressive", 5);
    public static final PortfolioSuitabilityTypeEntity UnsuitableAggressive = new PortfolioSuitabilityTypeEntity("UnsuitableAggressive", 6);

    private static final /* synthetic */ PortfolioSuitabilityTypeEntity[] $values() {
        return new PortfolioSuitabilityTypeEntity[]{UnsuitableConservative, SuitableConservative, SuitableLowerRisk, SuitableRecommendedRisk, SuitableHigherRisk, SuitableAggressive, UnsuitableAggressive};
    }

    public static EnumEntries<PortfolioSuitabilityTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioSuitabilityTypeEntity valueOf(String str) {
        return (PortfolioSuitabilityTypeEntity) Enum.valueOf(PortfolioSuitabilityTypeEntity.class, str);
    }

    public static PortfolioSuitabilityTypeEntity[] values() {
        return (PortfolioSuitabilityTypeEntity[]) $VALUES.clone();
    }

    private PortfolioSuitabilityTypeEntity(String str, int i) {
    }

    static {
        PortfolioSuitabilityTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final boolean isSuitable() {
        return !CollectionsKt.listOf((Object[]) new PortfolioSuitabilityTypeEntity[]{SuitableAggressive, UnsuitableAggressive, UnsuitableConservative}).contains(this);
    }
}
