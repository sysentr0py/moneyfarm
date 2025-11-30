package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ColoredArea.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ds/composables/ColoredAreaBorder;", "", "<init>", "(Ljava/lang/String;I)V", "Top", "Bottom", "Both", "None", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ColoredAreaBorder {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ColoredAreaBorder[] $VALUES;
    public static final ColoredAreaBorder Top = new ColoredAreaBorder("Top", 0);
    public static final ColoredAreaBorder Bottom = new ColoredAreaBorder("Bottom", 1);
    public static final ColoredAreaBorder Both = new ColoredAreaBorder("Both", 2);
    public static final ColoredAreaBorder None = new ColoredAreaBorder("None", 3);

    private static final /* synthetic */ ColoredAreaBorder[] $values() {
        return new ColoredAreaBorder[]{Top, Bottom, Both, None};
    }

    public static EnumEntries<ColoredAreaBorder> getEntries() {
        return $ENTRIES;
    }

    public static ColoredAreaBorder valueOf(String str) {
        return (ColoredAreaBorder) Enum.valueOf(ColoredAreaBorder.class, str);
    }

    public static ColoredAreaBorder[] values() {
        return (ColoredAreaBorder[]) $VALUES.clone();
    }

    static {
        ColoredAreaBorder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ColoredAreaBorder(String str, int i) {
    }
}
