package com.moneyfarm.sections.account.account.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.AbsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAccountViewHolderModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AbsAccountViewHolderModel;", "Lcom/moneyfarm/ui/viewholder/AbsViewHolderModel;", "viewHolderType", "Lcom/moneyfarm/sections/account/account/models/AccountViewHolderType;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "itemWeight", "", "viewHolderId", "", "<init>", "(Lcom/moneyfarm/sections/account/account/models/AccountViewHolderType;Lcom/moneyfarm/ui/viewholder/ViewHolderState;ILjava/lang/String;)V", "getViewHolderType", "()Lcom/moneyfarm/sections/account/account/models/AccountViewHolderType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsAccountViewHolderModel extends AbsViewHolderModel {
    public static final int $stable = 0;
    private final AccountViewHolderType viewHolderType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsAccountViewHolderModel(AccountViewHolderType viewHolderType, ViewHolderState state, int i, String viewHolderId) {
        super(state, i, viewHolderId);
        Intrinsics.checkNotNullParameter(viewHolderType, "viewHolderType");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(viewHolderId, "viewHolderId");
        this.viewHolderType = viewHolderType;
    }

    public final AccountViewHolderType getViewHolderType() {
        return this.viewHolderType;
    }
}
