package com.moneyfarm.sections.certificates.selection.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionViewHolderType;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionTalkToConsultantModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionTalkToConsultantModel;", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "callback", "Lkotlin/Function0;", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lkotlin/jvm/functions/Function0;)V", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "getCallback", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionTalkToConsultantModel extends AbsProductSelectViewHolderModel {
    public static final int $stable = 8;
    private final Function0<Unit> callback;
    private final ViewHolderState viewHolderState;

    public final Function0<Unit> getCallback() {
        return this.callback;
    }

    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSelectionTalkToConsultantModel(ViewHolderState viewHolderState, Function0<Unit> callback) {
        super(viewHolderState, null, ProductSelectionViewHolderType.TalkToConsultant.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.viewHolderState = viewHolderState;
        this.callback = callback;
    }
}
