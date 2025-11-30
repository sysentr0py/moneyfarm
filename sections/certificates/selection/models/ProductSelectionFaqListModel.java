package com.moneyfarm.sections.certificates.selection.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionViewHolderType;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionFaqListModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionFaqListModel;", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "items", "", "Lcom/moneyfarm/ui/FaqList$Item;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/List;)V", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "getItems", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionFaqListModel extends AbsProductSelectViewHolderModel {
    public static final int $stable = 8;
    private final List<FaqList.Item> items;
    private final ViewHolderState viewHolderState;

    public final List<FaqList.Item> getItems() {
        return this.items;
    }

    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductSelectionFaqListModel(ViewHolderState viewHolderState, List<? extends FaqList.Item> items) {
        super(viewHolderState, null, ProductSelectionViewHolderType.FaqList.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(items, "items");
        this.viewHolderState = viewHolderState;
        this.items = items;
    }
}
