package com.moneyfarm.sections.newproductintro;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductIntroType.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "setOfEnabledPortfolioType", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;)V", "getKey", "()Ljava/lang/String;", "getSetOfEnabledPortfolioType", "()Ljava/util/Set;", "GIA", "GIA_XO", "ISA", "ISA_CASH", "ISA_XO", "JISA", "PIP", "SIPP", "SIPPv2", "GIA_ADVICE_AND_EXECUTION", "LIFE_INSURANCE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductIntroType[] $VALUES;
    private final String key;
    private final Set<PortfolioTypeEntity> setOfEnabledPortfolioType;
    public static final ProductIntroType GIA = new ProductIntroType("GIA", 0, InvestmentTypeKt.GIA_KEY, SetsKt.setOf(PortfolioTypeEntity.GIA));
    public static final ProductIntroType GIA_XO = new ProductIntroType("GIA_XO", 1, "share-investing/gia", SetsKt.setOf(PortfolioTypeEntity.GIA));
    public static final ProductIntroType ISA = new ProductIntroType("ISA", 2, InvestmentTypeKt.ISA_KEY, SetsKt.setOf(PortfolioTypeEntity.ISA));
    public static final ProductIntroType ISA_CASH = new ProductIntroType("ISA_CASH", 3, "isa-cash", SetsKt.setOf(PortfolioTypeEntity.ISA));
    public static final ProductIntroType ISA_XO = new ProductIntroType("ISA_XO", 4, "share-investing/isa", SetsKt.setOf(PortfolioTypeEntity.ISA));
    public static final ProductIntroType JISA = new ProductIntroType("JISA", 5, InvestmentTypeKt.JISA_KEY, SetsKt.setOf(PortfolioTypeEntity.JISA));
    public static final ProductIntroType PIP = new ProductIntroType("PIP", 6, InvestmentTypeKt.PIP_KEY, SetsKt.setOf(PortfolioTypeEntity.PIP));
    public static final ProductIntroType SIPP = new ProductIntroType("SIPP", 7, InvestmentTypeKt.SIPP_KEY, SetsKt.setOf(PortfolioTypeEntity.SIPP));
    public static final ProductIntroType SIPPv2 = new ProductIntroType("SIPPv2", 8, "sipp-v2", SetsKt.setOf(PortfolioTypeEntity.SIPP));
    public static final ProductIntroType GIA_ADVICE_AND_EXECUTION = new ProductIntroType("GIA_ADVICE_AND_EXECUTION", 9, "advice-and-execution/gia", SetsKt.setOf(PortfolioTypeEntity.GIA));
    public static final ProductIntroType LIFE_INSURANCE = new ProductIntroType("LIFE_INSURANCE", 10, "life-insurance", SetsKt.setOf(PortfolioTypeEntity.LIFE_INSURANCE));

    private static final /* synthetic */ ProductIntroType[] $values() {
        return new ProductIntroType[]{GIA, GIA_XO, ISA, ISA_CASH, ISA_XO, JISA, PIP, SIPP, SIPPv2, GIA_ADVICE_AND_EXECUTION, LIFE_INSURANCE};
    }

    public static EnumEntries<ProductIntroType> getEntries() {
        return $ENTRIES;
    }

    public static ProductIntroType valueOf(String str) {
        return (ProductIntroType) Enum.valueOf(ProductIntroType.class, str);
    }

    public static ProductIntroType[] values() {
        return (ProductIntroType[]) $VALUES.clone();
    }

    private ProductIntroType(String str, int i, String str2, Set set) {
        this.key = str2;
        this.setOfEnabledPortfolioType = set;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    public final Set<PortfolioTypeEntity> getSetOfEnabledPortfolioType() {
        return this.setOfEnabledPortfolioType;
    }

    static {
        ProductIntroType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
