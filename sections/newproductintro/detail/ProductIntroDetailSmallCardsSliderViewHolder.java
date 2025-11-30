package com.moneyfarm.sections.newproductintro.detail;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailSmallCardsSliderBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailSmallCardsSliderItemBinding;
import com.moneyfarm.databinding.UiComponentInfoSmallCardBinding;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailSmallCardsSliderViewHolder;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailSmallCardsSliderViewHolder.kt */
@Metadata(d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailSmallCardsSliderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailSmallCardsSliderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryProductIntroDetailSmallCardsSliderBinding;)V", "mAdapter", "com/moneyfarm/sections/newproductintro/detail/ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1;", "bind", "", "data", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardsSlider;", "CardViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailSmallCardsSliderViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryProductIntroDetailSmallCardsSliderBinding binding;
    private final ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1 mAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailSmallCardsSliderViewHolder(EntryProductIntroDetailSmallCardsSliderBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1 productIntroDetailSmallCardsSliderViewHolder$mAdapter$1 = new ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1(this);
        this.mAdapter = productIntroDetailSmallCardsSliderViewHolder$mAdapter$1;
        RecyclerView recyclerView = binding.scrollableContent;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(productIntroDetailSmallCardsSliderViewHolder$mAdapter$1);
        new PagerSnapHelper().attachToRecyclerView(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProductIntroDetailSmallCardsSliderViewHolder.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailSmallCardsSliderViewHolder$CardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mParent", "Landroid/view/ViewGroup;", "mBinding", "Lcom/moneyfarm/databinding/EntryProductIntroDetailSmallCardsSliderItemBinding;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/EntryProductIntroDetailSmallCardsSliderItemBinding;)V", "getMParent", "()Landroid/view/ViewGroup;", "getMBinding", "()Lcom/moneyfarm/databinding/EntryProductIntroDetailSmallCardsSliderItemBinding;", "bind", "", "item", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "measuredChild", "Lkotlin/Function0;", "Lkotlin/Pair;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class CardViewHolder extends RecyclerView.ViewHolder {
        private final EntryProductIntroDetailSmallCardsSliderItemBinding mBinding;
        private final ViewGroup mParent;

        public final ViewGroup getMParent() {
            return this.mParent;
        }

        public final EntryProductIntroDetailSmallCardsSliderItemBinding getMBinding() {
            return this.mBinding;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ CardViewHolder(ViewGroup viewGroup, EntryProductIntroDetailSmallCardsSliderItemBinding entryProductIntroDetailSmallCardsSliderItemBinding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(viewGroup, entryProductIntroDetailSmallCardsSliderItemBinding);
            if ((i & 2) != 0) {
                entryProductIntroDetailSmallCardsSliderItemBinding = EntryProductIntroDetailSmallCardsSliderItemBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(entryProductIntroDetailSmallCardsSliderItemBinding, "inflate(...)");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardViewHolder(ViewGroup mParent, EntryProductIntroDetailSmallCardsSliderItemBinding mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mParent, "mParent");
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.mParent = mParent;
            this.mBinding = mBinding;
        }

        public final void bind(ProductIntro.SmallCardItem item, final Function0<Pair<Integer, Integer>> measuredChild) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(measuredChild, "measuredChild");
            InfoSmallCard infoSmallCard = this.mBinding.card;
            infoSmallCard.setTitle(item.getTitle());
            infoSmallCard.setText(item.getText());
            infoSmallCard.setIllustration(item.getIllustration());
            InfoSmallCard.setLinkCTA$default(infoSmallCard, item.getCtaText(), null, null, item.getCtaAction(), 6, null);
            this.mParent.post(new Runnable() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailSmallCardsSliderViewHolder$CardViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ProductIntroDetailSmallCardsSliderViewHolder.CardViewHolder.bind$lambda$5(Function0.this, this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$5(Function0 function0, CardViewHolder cardViewHolder) {
            Pair pair = (Pair) function0.invoke();
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            ConstraintLayout root = cardViewHolder.mBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = intValue;
                constraintLayout.setLayoutParams(layoutParams);
                CardView root2 = UiComponentInfoSmallCardBinding.bind(cardViewHolder.mBinding.card.getChildAt(0)).getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                CardView cardView = root2;
                ViewGroup.LayoutParams layoutParams2 = cardView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = intValue2;
                    cardView.setLayoutParams(layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    public final void bind(ProductIntro.SmallCardsSlider data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.header.getRoot().setText(data.getHeader());
        this.mAdapter.setItems(data.getCards());
    }
}
