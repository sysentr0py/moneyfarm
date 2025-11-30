package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StickyButton.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ds/composables/StickyButtonOrientation;", "", "<init>", "(Ljava/lang/String;I)V", "Horizontal", "Vertical", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StickyButtonOrientation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StickyButtonOrientation[] $VALUES;
    public static final StickyButtonOrientation Horizontal = new StickyButtonOrientation("Horizontal", 0);
    public static final StickyButtonOrientation Vertical = new StickyButtonOrientation("Vertical", 1);

    private static final /* synthetic */ StickyButtonOrientation[] $values() {
        return new StickyButtonOrientation[]{Horizontal, Vertical};
    }

    public static EnumEntries<StickyButtonOrientation> getEntries() {
        return $ENTRIES;
    }

    public static StickyButtonOrientation valueOf(String str) {
        return (StickyButtonOrientation) Enum.valueOf(StickyButtonOrientation.class, str);
    }

    public static StickyButtonOrientation[] values() {
        return (StickyButtonOrientation[]) $VALUES.clone();
    }

    static {
        StickyButtonOrientation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StickyButtonOrientation(String str, int i) {
    }
}
