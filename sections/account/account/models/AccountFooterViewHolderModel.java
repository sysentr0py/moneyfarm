package com.moneyfarm.sections.account.account.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountFooterViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountFooterViewHolderModel;", "Lcom/moneyfarm/sections/account/account/models/AbsAccountViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "versionText", "", "debugText", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/lang/String;)V", "getVersionText", "()Ljava/lang/String;", "getDebugText", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountFooterViewHolderModel extends AbsAccountViewHolderModel {
    public static final int $stable = 0;
    private final String debugText;
    private final String versionText;

    public /* synthetic */ AccountFooterViewHolderModel(ViewHolderState viewHolderState, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2);
    }

    public final String getDebugText() {
        return this.debugText;
    }

    public final String getVersionText() {
        return this.versionText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountFooterViewHolderModel(ViewHolderState state, String versionText, String str) {
        super(AccountViewHolderType.Footer, state, 2, "footer");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(versionText, "versionText");
        this.versionText = versionText;
        this.debugText = str;
    }
}
