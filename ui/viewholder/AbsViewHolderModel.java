package com.moneyfarm.ui.viewholder;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/viewholder/AbsViewHolderModel;", "", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "itemWeight", "", "viewHolderId", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;ILjava/lang/String;)V", "getState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "getItemWeight", "()I", "getViewHolderId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsViewHolderModel {
    public static final int $stable = 0;
    private final int itemWeight;
    private final ViewHolderState state;
    private final String viewHolderId;

    public AbsViewHolderModel(ViewHolderState state, int i, String viewHolderId) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(viewHolderId, "viewHolderId");
        this.state = state;
        this.itemWeight = i;
        this.viewHolderId = viewHolderId;
    }

    public final int getItemWeight() {
        return this.itemWeight;
    }

    public final ViewHolderState getState() {
        return this.state;
    }

    public final String getViewHolderId() {
        return this.viewHolderId;
    }
}
