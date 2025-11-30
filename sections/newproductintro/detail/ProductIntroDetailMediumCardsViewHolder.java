package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailMediumCardsBinding;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.InfoMediumCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailMediumCardsViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailMediumCardsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailMediumCardsBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailMediumCardsBinding;)V", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$MediumCards;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailMediumCardsViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryProductIntroDetailMediumCardsBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailMediumCardsViewHolder(EntryProductIntroDetailMediumCardsBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(ProductIntro.MediumCards data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.header.getRoot().setText(data.getHeader());
        this.binding.cards.removeAllViews();
        for (ProductIntro.MediumCardItem mediumCardItem : data.getCards()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InfoMediumCard infoMediumCard = new InfoMediumCard(context, null, 2, null);
            infoMediumCard.setTitle(mediumCardItem.getTitle());
            infoMediumCard.setSubtitle(mediumCardItem.getSubtitle());
            Integer illustration = mediumCardItem.getIllustration();
            if (illustration != null) {
                infoMediumCard.setIllustration(illustration.intValue());
            }
            infoMediumCard.setItems(mediumCardItem.getCardListItems());
            infoMediumCard.setCta(mediumCardItem.getCta());
            this.binding.cards.addView(infoMediumCard);
        }
    }
}
