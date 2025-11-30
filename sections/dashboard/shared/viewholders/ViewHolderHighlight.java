package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailHighlightMediumCardsBinding;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.sections.dashboard.shared.models.HighlightedRow;
import com.moneyfarm.ui.InfoMediumCard;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderHighlight.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderHighlight;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailHighlightMediumCardsBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailHighlightMediumCardsBinding;)V", "bind", "", "data", "Lcom/moneyfarm/sections/dashboard/shared/models/HighlightedRow;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderHighlight extends RecyclerView.ViewHolder {
    private final EntryProductIntroDetailHighlightMediumCardsBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderHighlight(EntryProductIntroDetailHighlightMediumCardsBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    /* compiled from: ViewHolderHighlight.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderHighlight$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderHighlight;", "viewGroup", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderHighlight get(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            EntryProductIntroDetailHighlightMediumCardsBinding inflate = EntryProductIntroDetailHighlightMediumCardsBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderHighlight(inflate);
        }
    }

    public final void bind(HighlightedRow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.header.getRoot().setText(data.getHeader());
        this.binding.cards.removeAllViews();
        for (ProductUtils.MediumCardUiData mediumCardUiData : data.getCards()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InfoMediumCard infoMediumCard = new InfoMediumCard(context, null, 2, null);
            infoMediumCard.setTitle(mediumCardUiData.getTitle());
            infoMediumCard.setSubtitle(mediumCardUiData.getSubtitle());
            Integer illustration = mediumCardUiData.getIllustration();
            if (illustration != null) {
                infoMediumCard.setIllustration(illustration.intValue());
            }
            infoMediumCard.setItems(mediumCardUiData.getCardListItems());
            infoMediumCard.setCta(mediumCardUiData.getCta());
            this.binding.cards.addView(infoMediumCard);
        }
    }
}
