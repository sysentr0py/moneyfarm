package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.sections.dashboard.shared.models.SelectionDetailedRow;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderSelectionDetailed.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSelectionDetailed;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "item", "Lcom/moneyfarm/ui/SelectionDetailedView;", "<init>", "(Lcom/moneyfarm/ui/SelectionDetailedView;)V", "setItem", "", "row", "Lcom/moneyfarm/sections/dashboard/shared/models/SelectionDetailedRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderSelectionDetailed extends RecyclerView.ViewHolder {
    private final SelectionDetailedView item;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderSelectionDetailed(SelectionDetailedView item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }

    /* compiled from: ViewHolderSelectionDetailed.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSelectionDetailed$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderSelectionDetailed;", "viewGroup", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderSelectionDetailed get(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewHolderSelectionDetailed viewHolderSelectionDetailed = new ViewHolderSelectionDetailed(new SelectionDetailedView(context, null, 0, 6, null));
            View view = viewHolderSelectionDetailed.itemView;
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
            layoutParams.leftMargin = viewGroup.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
            layoutParams.rightMargin = layoutParams.leftMargin;
            view.setLayoutParams(layoutParams);
            return viewHolderSelectionDetailed;
        }
    }

    public final void setItem(SelectionDetailedRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        SelectionDetailedView selectionDetailedView = this.item;
        SelectionDetailedView.setHeader$default(selectionDetailedView, row.getTitle(), null, false, 6, null);
        SelectionDetailedView.setText$default(selectionDetailedView, row.getText(), null, row.getTextStyle(), 2, null);
        SelectionDetailedView.setFooter$default(selectionDetailedView, row.getFooter(), null, false, 6, null);
        Illustration illustration = row.getIllustration();
        if (illustration instanceof Illustration.Drawable) {
            SelectionBaseView.setIcon$default(selectionDetailedView, ((Illustration.Drawable) row.getIllustration()).m11297unboximpl(), null, 2, null);
        } else if (illustration instanceof Illustration.Icon) {
            SelectionBaseView.setUniconsIconWithRoundBG$default(selectionDetailedView, ((Illustration.Icon) row.getIllustration()).m11304unboximpl(), 0, 0, com.moneyfarm.designSystem.R.color.InterfaceFeedbackTipStrong, com.moneyfarm.designSystem.R.color.InterfaceFeedbackTipLightest, null, 38, null);
        } else if (!(illustration instanceof Illustration.Url) && illustration != null) {
            throw new NoWhenBranchMatchedException();
        }
        selectionDetailedView.setBadges(row.getTags());
        SelectionBaseView.showChevron$default(selectionDetailedView, false, 1, null);
        selectionDetailedView.setOnClickListener(row.getListener());
    }
}
