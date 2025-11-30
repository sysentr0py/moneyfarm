package com.moneyfarm.sections.account.account.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountPackageViewHolderModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/account/account/models/AccountPackageViewHolderModel;", "Lcom/moneyfarm/sections/account/account/models/AbsAccountViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "title", "", "subtitle", "imageRes", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getImageRes", "()I", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountPackageViewHolderModel extends AbsAccountViewHolderModel {
    public static final int $stable = 0;
    private final int imageRes;
    private final Function0<Unit> onClick;
    private final String subtitle;
    private final String title;

    public /* synthetic */ AccountPackageViewHolderModel(ViewHolderState viewHolderState, String str, String str2, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? new Function0() { // from class: com.moneyfarm.sections.account.account.models.AccountPackageViewHolderModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0);
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPackageViewHolderModel(ViewHolderState state, String title, String subtitle, int i, Function0<Unit> onClick) {
        super(AccountViewHolderType.Package, state, 0, "package-card");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.title = title;
        this.subtitle = subtitle;
        this.imageRes = i;
        this.onClick = onClick;
    }
}
