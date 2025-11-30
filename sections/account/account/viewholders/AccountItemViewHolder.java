package com.moneyfarm.sections.account.account.viewholders;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.sections.account.account.models.AccountItemViewHolderModel;
import com.moneyfarm.ui.SpacerView;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountItemViewHolder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/account/account/viewholders/AccountItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "linearLayout", "Landroid/widget/LinearLayout;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/widget/LinearLayout;Landroid/view/ViewGroup;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/account/account/models/AccountItemViewHolderModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AccountItemViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final LinearLayout linearLayout;
    private final ViewGroup parent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountItemViewHolder(LinearLayout linearLayout, ViewGroup parent) {
        super(linearLayout);
        Intrinsics.checkNotNullParameter(linearLayout, "linearLayout");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.linearLayout = linearLayout;
        this.parent = parent;
    }

    public final void setItem(AccountItemViewHolderModel item) {
        SpacerView spacerView;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getState() != ViewHolderState.READY) {
            return;
        }
        this.linearLayout.removeAllViews();
        int i = 0;
        for (Object obj : item.getItems()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ViewHolderCellSelectionDetailedCardSlice.CellEntry cellEntry = (AccountItemViewHolderModel.SectionItem) obj;
            if (cellEntry instanceof AccountItemViewHolderModel.SectionItem.ClickableItem) {
                ViewHolderCellSelectionDetailedCardSlice viewHolderCellSelectionDetailedCardSlice = new ViewHolderCellSelectionDetailedCardSlice(this.parent);
                ViewHolderCellSelectionDetailedCardSlice.setItem$default(viewHolderCellSelectionDetailedCardSlice, (ViewHolderCellSelectionDetailedCardSlice.Entry) cellEntry, !setItem$hasPrev(item, i), !setItem$hasNext(item, i), ((AccountItemViewHolderModel.SectionItem.ClickableItem) cellEntry).getHasDetails(), false, false, false, b.p, null);
                spacerView = viewHolderCellSelectionDetailedCardSlice.itemView;
            } else {
                if (!(cellEntry instanceof AccountItemViewHolderModel.SectionItem.Spacer)) {
                    throw new NoWhenBranchMatchedException();
                }
                Context context = this.parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                SpacerView spacerView2 = new SpacerView(context, null, 0, 6, null);
                spacerView2.setHeight(R.dimen.CommonMargin24);
                spacerView = spacerView2;
            }
            this.linearLayout.addView(spacerView);
            i = i2;
        }
    }

    private static final boolean setItem$hasPrev(AccountItemViewHolderModel accountItemViewHolderModel, int i) {
        return CollectionsKt.getOrNull(accountItemViewHolderModel.getItems(), i - 1) instanceof AccountItemViewHolderModel.SectionItem.ClickableItem;
    }

    private static final boolean setItem$hasNext(AccountItemViewHolderModel accountItemViewHolderModel, int i) {
        return CollectionsKt.getOrNull(accountItemViewHolderModel.getItems(), i + 1) instanceof AccountItemViewHolderModel.SectionItem.ClickableItem;
    }
}
