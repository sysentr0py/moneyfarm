package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PensionInboxViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/account/pension/NavigationDirection;", "", "<init>", "(Ljava/lang/String;I)V", "Forward", "Backward", "Fade", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class NavigationDirection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NavigationDirection[] $VALUES;
    public static final NavigationDirection Forward = new NavigationDirection("Forward", 0);
    public static final NavigationDirection Backward = new NavigationDirection("Backward", 1);
    public static final NavigationDirection Fade = new NavigationDirection("Fade", 2);

    private static final /* synthetic */ NavigationDirection[] $values() {
        return new NavigationDirection[]{Forward, Backward, Fade};
    }

    public static EnumEntries<NavigationDirection> getEntries() {
        return $ENTRIES;
    }

    public static NavigationDirection valueOf(String str) {
        return (NavigationDirection) Enum.valueOf(NavigationDirection.class, str);
    }

    public static NavigationDirection[] values() {
        return (NavigationDirection[]) $VALUES.clone();
    }

    static {
        NavigationDirection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private NavigationDirection(String str, int i) {
    }
}
