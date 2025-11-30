package com.moneyfarm.sections.thematics.fragments.portfolioSelector.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FrequencyType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/FrequencyType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MONTHLY", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FrequencyType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FrequencyType[] $VALUES;
    public static final FrequencyType MONTHLY = new FrequencyType("MONTHLY", 0, "monthly");
    private final String value;

    private static final /* synthetic */ FrequencyType[] $values() {
        return new FrequencyType[]{MONTHLY};
    }

    public static EnumEntries<FrequencyType> getEntries() {
        return $ENTRIES;
    }

    public static FrequencyType valueOf(String str) {
        return (FrequencyType) Enum.valueOf(FrequencyType.class, str);
    }

    public static FrequencyType[] values() {
        return (FrequencyType[]) $VALUES.clone();
    }

    private FrequencyType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        FrequencyType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
