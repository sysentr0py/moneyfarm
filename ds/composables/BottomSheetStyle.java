package com.moneyfarm.ds.composables;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BottomSheetContent.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ds/composables/BottomSheetStyle;", "", "<init>", "(Ljava/lang/String;I)V", Profile.DEFAULT_PROFILE_NAME, "Modal", TypedValues.Custom.NAME, "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BottomSheetStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BottomSheetStyle[] $VALUES;
    public static final BottomSheetStyle Default = new BottomSheetStyle(Profile.DEFAULT_PROFILE_NAME, 0);
    public static final BottomSheetStyle Modal = new BottomSheetStyle("Modal", 1);
    public static final BottomSheetStyle Custom = new BottomSheetStyle(TypedValues.Custom.NAME, 2);

    private static final /* synthetic */ BottomSheetStyle[] $values() {
        return new BottomSheetStyle[]{Default, Modal, Custom};
    }

    public static EnumEntries<BottomSheetStyle> getEntries() {
        return $ENTRIES;
    }

    public static BottomSheetStyle valueOf(String str) {
        return (BottomSheetStyle) Enum.valueOf(BottomSheetStyle.class, str);
    }

    public static BottomSheetStyle[] values() {
        return (BottomSheetStyle[]) $VALUES.clone();
    }

    static {
        BottomSheetStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BottomSheetStyle(String str, int i) {
    }
}
