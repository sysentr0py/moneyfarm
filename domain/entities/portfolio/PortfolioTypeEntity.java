package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PortfolioTypeEntity.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "", "order", "", "<init>", "(Ljava/lang/String;II)V", "getOrder", "()I", "GIA", "ISA", "JISA", "PIP", "SIPP", "LIFE_INSURANCE", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioTypeEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PortfolioTypeEntity[] $VALUES;
    private final int order;
    public static final PortfolioTypeEntity GIA = new PortfolioTypeEntity("GIA", 0, 1);
    public static final PortfolioTypeEntity ISA = new PortfolioTypeEntity("ISA", 1, 0);
    public static final PortfolioTypeEntity JISA = new PortfolioTypeEntity("JISA", 2, 4);
    public static final PortfolioTypeEntity PIP = new PortfolioTypeEntity("PIP", 3, 3);
    public static final PortfolioTypeEntity SIPP = new PortfolioTypeEntity("SIPP", 4, 2);
    public static final PortfolioTypeEntity LIFE_INSURANCE = new PortfolioTypeEntity("LIFE_INSURANCE", 5, 5);

    private static final /* synthetic */ PortfolioTypeEntity[] $values() {
        return new PortfolioTypeEntity[]{GIA, ISA, JISA, PIP, SIPP, LIFE_INSURANCE};
    }

    public static EnumEntries<PortfolioTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static PortfolioTypeEntity valueOf(String str) {
        return (PortfolioTypeEntity) Enum.valueOf(PortfolioTypeEntity.class, str);
    }

    public static PortfolioTypeEntity[] values() {
        return (PortfolioTypeEntity[]) $VALUES.clone();
    }

    private PortfolioTypeEntity(String str, int i, int i2) {
        this.order = i2;
    }

    public final int getOrder() {
        return this.order;
    }

    static {
        PortfolioTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
