package com.moneyfarm.ui.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TimeFrame.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/models/TimeFrameType;", "", "<init>", "(Ljava/lang/String;I)V", "Discretionary", "XO", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TimeFrameType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimeFrameType[] $VALUES;
    public static final TimeFrameType Discretionary = new TimeFrameType("Discretionary", 0);
    public static final TimeFrameType XO = new TimeFrameType("XO", 1);

    private static final /* synthetic */ TimeFrameType[] $values() {
        return new TimeFrameType[]{Discretionary, XO};
    }

    public static EnumEntries<TimeFrameType> getEntries() {
        return $ENTRIES;
    }

    public static TimeFrameType valueOf(String str) {
        return (TimeFrameType) Enum.valueOf(TimeFrameType.class, str);
    }

    public static TimeFrameType[] values() {
        return (TimeFrameType[]) $VALUES.clone();
    }

    private TimeFrameType(String str, int i) {
    }

    static {
        TimeFrameType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
