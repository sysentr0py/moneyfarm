package com.moneyfarm.ui.common;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.ui.CellSelection;
import defpackage.TYPE_HEADER;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderCellSelectionEmpty.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionEmpty;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/moneyfarm/ui/CellSelection;", "<init>", "(Lcom/moneyfarm/ui/CellSelection;)V", "setItem", "", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionEmpty;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderCellSelectionEmpty extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderCellSelectionEmpty(CellSelection view) {
        super(r2);
        Intrinsics.checkNotNullParameter(view, "view");
        CellSelection cellSelection = view;
        TYPE_HEADER.setRecyclerViewLayoutParams(cellSelection);
    }

    public final void setItem(FormCellSelectionEmpty item) {
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.CellSelection");
        ((CellSelection) view).setContent(item.getContent());
    }
}
