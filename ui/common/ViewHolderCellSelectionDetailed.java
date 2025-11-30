package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.SelectionDetailedView;
import defpackage.TYPE_HEADER;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderCellSelectionDetailed.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailed;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "<init>", "(Lcom/moneyfarm/ui/CellSelectionDetailed;)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedView;", "getMContent", "()Lcom/moneyfarm/ui/SelectionDetailedView;", "setItem", "", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class ViewHolderCellSelectionDetailed extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final SelectionDetailedView mContent;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderCellSelectionDetailed(CellSelectionDetailed view) {
        super(r0);
        Intrinsics.checkNotNullParameter(view, "view");
        CellSelectionDetailed cellSelectionDetailed = view;
        TYPE_HEADER.setRecyclerViewLayoutParams(cellSelectionDetailed);
        this.mContent = view.getContent();
    }

    public final SelectionDetailedView getMContent() {
        return this.mContent;
    }

    public final void setItem(FormCellSelectionDetailed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.mContent.setStyle(item.getSelectionViewStyle());
        this.mContent.setBadgeText(item.getBadge());
        SelectionDetailedView.setHeader$default(this.mContent, item.getHeader(), null, false, 6, null);
        SelectionDetailedView.setText$default(this.mContent, item.getText(), null, null, 6, null);
        SelectionDetailedView.setFooter$default(this.mContent, item.getFooter(), null, false, 6, null);
        TYPE_HEADER.setupSelectionBaseView(this.mContent, item);
    }
}
