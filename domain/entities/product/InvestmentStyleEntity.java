package com.moneyfarm.domain.entities.product;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InvestmentStyleEntity.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Classic", "Cash", "CustomBlend", "ESG", "Thematic", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InvestmentStyleEntity implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentStyleEntity[] $VALUES;
    public static final InvestmentStyleEntity Undefined = new InvestmentStyleEntity("Undefined", 0);
    public static final InvestmentStyleEntity Classic = new InvestmentStyleEntity("Classic", 1);
    public static final InvestmentStyleEntity Cash = new InvestmentStyleEntity("Cash", 2);
    public static final InvestmentStyleEntity CustomBlend = new InvestmentStyleEntity("CustomBlend", 3);
    public static final InvestmentStyleEntity ESG = new InvestmentStyleEntity("ESG", 4);
    public static final InvestmentStyleEntity Thematic = new InvestmentStyleEntity("Thematic", 5);

    private static final /* synthetic */ InvestmentStyleEntity[] $values() {
        return new InvestmentStyleEntity[]{Undefined, Classic, Cash, CustomBlend, ESG, Thematic};
    }

    public static EnumEntries<InvestmentStyleEntity> getEntries() {
        return $ENTRIES;
    }

    public static InvestmentStyleEntity valueOf(String str) {
        return (InvestmentStyleEntity) Enum.valueOf(InvestmentStyleEntity.class, str);
    }

    public static InvestmentStyleEntity[] values() {
        return (InvestmentStyleEntity[]) $VALUES.clone();
    }

    private InvestmentStyleEntity(String str, int i) {
    }

    static {
        InvestmentStyleEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
