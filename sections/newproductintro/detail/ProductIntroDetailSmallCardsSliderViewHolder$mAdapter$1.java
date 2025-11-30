package com.moneyfarm.sections.newproductintro.detail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryProductIntroDetailSmallCardsSliderBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailSmallCardsSliderItemBinding;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailSmallCardsSliderViewHolder;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.InfoSmallCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailSmallCardsSliderViewHolder.kt */
@Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bH\u0002J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0019"}, d2 = {"com/moneyfarm/sections/newproductintro/detail/ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mItems", "", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$SmallCardItem;", "mItemWidth", "", "Ljava/lang/Integer;", "mItemHeight", "measuredChild", "Lkotlin/Pair;", "setItems", "", "items", "", "onCreateViewHolder", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailSmallCardsSliderViewHolder$CardViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Integer mItemHeight;
    private Integer mItemWidth;
    private final List<ProductIntro.SmallCardItem> mItems = new ArrayList();
    final /* synthetic */ ProductIntroDetailSmallCardsSliderViewHolder this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1(ProductIntroDetailSmallCardsSliderViewHolder productIntroDetailSmallCardsSliderViewHolder) {
        this.this$0 = productIntroDetailSmallCardsSliderViewHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> measuredChild() {
        EntryProductIntroDetailSmallCardsSliderBinding entryProductIntroDetailSmallCardsSliderBinding;
        EntryProductIntroDetailSmallCardsSliderBinding entryProductIntroDetailSmallCardsSliderBinding2;
        EntryProductIntroDetailSmallCardsSliderBinding entryProductIntroDetailSmallCardsSliderBinding3;
        int measuredWidth;
        int i;
        ProductIntroDetailSmallCardsSliderViewHolder productIntroDetailSmallCardsSliderViewHolder = this.this$0;
        if (this.mItems.size() <= 1) {
            measuredWidth = -1;
            i = -2;
        } else {
            entryProductIntroDetailSmallCardsSliderBinding = productIntroDetailSmallCardsSliderViewHolder.binding;
            LayoutInflater from = LayoutInflater.from(entryProductIntroDetailSmallCardsSliderBinding.scrollableContent.getContext());
            entryProductIntroDetailSmallCardsSliderBinding2 = productIntroDetailSmallCardsSliderViewHolder.binding;
            EntryProductIntroDetailSmallCardsSliderItemBinding inflate = EntryProductIntroDetailSmallCardsSliderItemBinding.inflate(from, entryProductIntroDetailSmallCardsSliderBinding2.scrollableContent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            Integer num = this.mItemWidth;
            if (num != null) {
                measuredWidth = num.intValue();
            } else {
                entryProductIntroDetailSmallCardsSliderBinding3 = productIntroDetailSmallCardsSliderViewHolder.binding;
                measuredWidth = (int) (entryProductIntroDetailSmallCardsSliderBinding3.scrollableContent.getMeasuredWidth() * 0.85f);
                this.mItemWidth = Integer.valueOf(measuredWidth);
            }
            Integer num2 = this.mItemHeight;
            if (num2 != null) {
                i = num2.intValue();
            } else {
                Iterator<T> it = this.mItems.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                ProductIntro.SmallCardItem smallCardItem = (ProductIntro.SmallCardItem) it.next();
                InfoSmallCard infoSmallCard = inflate.card;
                infoSmallCard.setTitle(smallCardItem.getTitle());
                infoSmallCard.setText(smallCardItem.getText());
                infoSmallCard.setIllustration(smallCardItem.getIllustration());
                InfoSmallCard.setLinkCTA$default(infoSmallCard, smallCardItem.getCtaText(), null, null, smallCardItem.getCtaAction(), 6, null);
                inflate.getRoot().measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = inflate.getRoot().getMeasuredHeight();
                while (it.hasNext()) {
                    ProductIntro.SmallCardItem smallCardItem2 = (ProductIntro.SmallCardItem) it.next();
                    InfoSmallCard infoSmallCard2 = inflate.card;
                    infoSmallCard2.setTitle(smallCardItem2.getTitle());
                    infoSmallCard2.setText(smallCardItem2.getText());
                    infoSmallCard2.setIllustration(smallCardItem2.getIllustration());
                    InfoSmallCard.setLinkCTA$default(infoSmallCard2, smallCardItem2.getCtaText(), null, null, smallCardItem2.getCtaAction(), 6, null);
                    inflate.getRoot().measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int measuredHeight2 = inflate.getRoot().getMeasuredHeight();
                    if (measuredHeight < measuredHeight2) {
                        measuredHeight = measuredHeight2;
                    }
                }
                this.mItemHeight = Integer.valueOf(measuredHeight);
                i = measuredHeight;
            }
        }
        return TuplesKt.to(Integer.valueOf(measuredWidth), Integer.valueOf(i));
    }

    public final void setItems(List<ProductIntro.SmallCardItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.mItemWidth = null;
        this.mItemHeight = null;
        List<ProductIntro.SmallCardItem> list = this.mItems;
        list.clear();
        list.addAll(items);
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ProductIntroDetailSmallCardsSliderViewHolder.CardViewHolder(parent, null, 2, 0 == true ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ProductIntroDetailSmallCardsSliderViewHolder.CardViewHolder) {
            ((ProductIntroDetailSmallCardsSliderViewHolder.CardViewHolder) holder).bind(this.mItems.get(position), new ProductIntroDetailSmallCardsSliderViewHolder$mAdapter$1$onBindViewHolder$1(this));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.mItems.size();
    }
}
