package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.sections.dashboard.shared.models.MediumCardRow;
import com.moneyfarm.ui.InfoMediumCard;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderMediumCard.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderMediumCard;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "card", "Lcom/moneyfarm/ui/InfoMediumCard;", "<init>", "(Lcom/moneyfarm/ui/InfoMediumCard;)V", "bind", "", "row", "Lcom/moneyfarm/sections/dashboard/shared/models/MediumCardRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderMediumCard extends RecyclerView.ViewHolder {
    private final InfoMediumCard card;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderMediumCard(InfoMediumCard card) {
        super(card);
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
    }

    /* compiled from: ViewHolderMediumCard.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderMediumCard$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderMediumCard;", "viewGroup", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderMediumCard get(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewHolderMediumCard viewHolderMediumCard = new ViewHolderMediumCard(new InfoMediumCard(context, null, 2, null));
            View view = viewHolderMediumCard.itemView;
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
            layoutParams.leftMargin = viewGroup.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
            layoutParams.rightMargin = layoutParams.leftMargin;
            view.setLayoutParams(layoutParams);
            return viewHolderMediumCard;
        }
    }

    public final void bind(MediumCardRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        ProductUtils.MediumCardUiData data = row.getData();
        InfoMediumCard infoMediumCard = this.card;
        infoMediumCard.setTitle(data.getTitle());
        infoMediumCard.setSubtitle(data.getSubtitle());
        Integer illustration = data.getIllustration();
        if (illustration != null) {
            infoMediumCard.setIllustration(illustration.intValue());
        }
        infoMediumCard.setItems(data.getCardListItems());
        infoMediumCard.setCta(data.getCta());
    }
}
