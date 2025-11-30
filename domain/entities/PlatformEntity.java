package com.moneyfarm.domain.entities;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PlatformEntity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/PlatformEntity;", "", "<init>", "(Ljava/lang/String;I)V", "IT", "GB", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PlatformEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlatformEntity[] $VALUES;
    public static final PlatformEntity IT = new PlatformEntity("IT", 0);
    public static final PlatformEntity GB = new PlatformEntity("GB", 1);

    private static final /* synthetic */ PlatformEntity[] $values() {
        return new PlatformEntity[]{IT, GB};
    }

    public static EnumEntries<PlatformEntity> getEntries() {
        return $ENTRIES;
    }

    public static PlatformEntity valueOf(String str) {
        return (PlatformEntity) Enum.valueOf(PlatformEntity.class, str);
    }

    public static PlatformEntity[] values() {
        return (PlatformEntity[]) $VALUES.clone();
    }

    private PlatformEntity(String str, int i) {
    }

    static {
        PlatformEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
