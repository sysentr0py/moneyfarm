package com.moneyfarm.sections.productintro;

import androidx.constraintlayout.widget.ConstraintLayout;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/productintro/ProductIntroType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "setOfEnabledPortfolioType", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;)V", "getKey", "()Ljava/lang/String;", "getSetOfEnabledPortfolioType", "()Ljava/util/Set;", "THEMATICS", "GS", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroType implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductIntroType[] $VALUES;
    private final String key;
    private final Set<PortfolioTypeEntity> setOfEnabledPortfolioType;
    public static final ProductIntroType THEMATICS = new ProductIntroType("THEMATICS", 0, "THEMATICS", SetsKt.setOf((Object[]) new PortfolioTypeEntity[]{PortfolioTypeEntity.GIA, PortfolioTypeEntity.ISA}));
    public static final ProductIntroType GS = new ProductIntroType("GS", 1, "GS", SetsKt.setOf(PortfolioTypeEntity.GIA));

    private static final /* synthetic */ ProductIntroType[] $values() {
        return new ProductIntroType[]{THEMATICS, GS};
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
