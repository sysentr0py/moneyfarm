package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckboxState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CheckboxState;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Partial", "Filled", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CheckboxState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CheckboxState[] $VALUES;
    public static final CheckboxState Empty = new CheckboxState("Empty", 0);
    public static final CheckboxState Partial = new CheckboxState("Partial", 1);
    public static final CheckboxState Filled = new CheckboxState("Filled", 2);

    private static final /* synthetic */ CheckboxState[] $values() {
        return new CheckboxState[]{Empty, Partial, Filled};
    }

    public static EnumEntries<CheckboxState> getEntries() {
        return $ENTRIES;
    }

    public static CheckboxState valueOf(String str) {
        return (CheckboxState) Enum.valueOf(CheckboxState.class, str);
    }

    public static CheckboxState[] values() {
        return (CheckboxState[]) $VALUES.clone();
    }

    private CheckboxState(String str, int i) {
    }

    static {
        CheckboxState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
