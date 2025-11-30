package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PerformanceTypeEntity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "MoneyWeighted", "TimeWeighted", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PerformanceTypeEntity implements KeyEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PerformanceTypeEntity[] $VALUES;
    public static final PerformanceTypeEntity MoneyWeighted = new PerformanceTypeEntity("MoneyWeighted", 0, "money-weighted");
    public static final PerformanceTypeEntity TimeWeighted = new PerformanceTypeEntity("TimeWeighted", 1, "time-weighted");
    private final String key;

    private static final /* synthetic */ PerformanceTypeEntity[] $values() {
        return new PerformanceTypeEntity[]{MoneyWeighted, TimeWeighted};
    }

    public static EnumEntries<PerformanceTypeEntity> getEntries() {
        return $ENTRIES;
    }

    public static PerformanceTypeEntity valueOf(String str) {
        return (PerformanceTypeEntity) Enum.valueOf(PerformanceTypeEntity.class, str);
    }

    public static PerformanceTypeEntity[] values() {
        return (PerformanceTypeEntity[]) $VALUES.clone();
    }

    private PerformanceTypeEntity(String str, int i, String str2) {
        this.key = str2;
    }

    @Override // com.moneyfarm.domain.KeyEnum
    public String getKey() {
        return this.key;
    }

    static {
        PerformanceTypeEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
