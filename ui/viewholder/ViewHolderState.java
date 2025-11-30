package com.moneyfarm.ui.viewholder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.trackers.WaitingScreenTracker;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ViewHolderState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_READY", WaitingScreenTracker.WaitingTaskTypes.TASK_TYPE_LOADING, "READY", "ERROR", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewHolderState[] $VALUES;
    public static final ViewHolderState NOT_READY = new ViewHolderState("NOT_READY", 0);
    public static final ViewHolderState LOADING = new ViewHolderState(WaitingScreenTracker.WaitingTaskTypes.TASK_TYPE_LOADING, 1);
    public static final ViewHolderState READY = new ViewHolderState("READY", 2);
    public static final ViewHolderState ERROR = new ViewHolderState("ERROR", 3);

    private static final /* synthetic */ ViewHolderState[] $values() {
        return new ViewHolderState[]{NOT_READY, LOADING, READY, ERROR};
    }

    public static EnumEntries<ViewHolderState> getEntries() {
        return $ENTRIES;
    }

    public static ViewHolderState valueOf(String str) {
        return (ViewHolderState) Enum.valueOf(ViewHolderState.class, str);
    }

    public static ViewHolderState[] values() {
        return (ViewHolderState[]) $VALUES.clone();
    }

    private ViewHolderState(String str, int i) {
    }

    static {
        ViewHolderState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
