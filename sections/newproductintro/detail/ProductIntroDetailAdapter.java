package com.moneyfarm.sections.newproductintro.detail;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryProductIntroDetailFaqsBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailFeaturesBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailFeesTableBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailHighlightMediumCardsBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailInstrumentsCollectionBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailMarkdownSectionBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailMediumCardsBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailNotificationsBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailSmallCardsBinding;
import com.moneyfarm.databinding.EntryProductIntroDetailSmallCardsSliderBinding;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroDetailAdapter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aBb\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R>\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onInstrumentClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "product", "", "onDiscoverClick", "Lkotlin/Function1;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailAdapter extends ListAdapter<ProductIntro.Section, RecyclerView.ViewHolder> {
    private final Function1<XOProductEntity, Unit> onDiscoverClick;
    private final Function2<String, XOProductEntity, Unit> onInstrumentClick;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final DiffUtil.ItemCallback<ProductIntro.Section> DIFF_CALLBACK = new DiffUtil.ItemCallback<ProductIntro.Section>() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailAdapter$Companion$DIFF_CALLBACK$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(ProductIntro.Section oldItem, ProductIntro.Section newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getClass(), newItem.getClass());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(ProductIntro.Section oldItem, ProductIntro.Section newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductIntroDetailAdapter(Function2<? super String, ? super XOProductEntity, Unit> onInstrumentClick, Function1<? super XOProductEntity, Unit> onDiscoverClick) {
        super(DIFF_CALLBACK);
        Intrinsics.checkNotNullParameter(onInstrumentClick, "onInstrumentClick");
        Intrinsics.checkNotNullParameter(onDiscoverClick, "onDiscoverClick");
        this.onInstrumentClick = onInstrumentClick;
        this.onDiscoverClick = onDiscoverClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ProductIntro.Section item = getItem(position);
        if (item instanceof ProductIntro.MarkdownSection) {
            return R.layout.entry_product_intro_detail_markdown_section;
        }
        if (item instanceof ProductIntro.MediumCards) {
            return R.layout.entry_product_intro_detail_medium_cards;
        }
        if (item instanceof ProductIntro.HighlightMediumCards) {
            return R.layout.entry_product_intro_detail_highlight_medium_cards;
        }
        if (item instanceof ProductIntro.SmallCards) {
            return R.layout.entry_product_intro_detail_small_cards;
        }
        if (item instanceof ProductIntro.SmallCardsSlider) {
            return R.layout.entry_product_intro_detail_small_cards_slider;
        }
        if (item instanceof ProductIntro.Faqs) {
            return R.layout.entry_product_intro_detail_faqs;
        }
        if (item instanceof ProductIntro.Notifications) {
            return R.layout.entry_product_intro_detail_notifications;
        }
        if (item instanceof ProductIntro.Features) {
            return R.layout.entry_product_intro_detail_features;
        }
        if (item instanceof ProductIntro.InstrumentsCollection) {
            return R.layout.entry_product_intro_detail_instruments_collection;
        }
        if (item instanceof ProductIntro.FeesTable) {
            return R.layout.entry_product_intro_detail_fees_table;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == R.layout.entry_product_intro_detail_markdown_section) {
            EntryProductIntroDetailMarkdownSectionBinding inflate = EntryProductIntroDetailMarkdownSectionBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductIntroDetailMarkdownSectionViewHolder(inflate);
        }
        if (viewType == R.layout.entry_product_intro_detail_medium_cards) {
            EntryProductIntroDetailMediumCardsBinding inflate2 = EntryProductIntroDetailMediumCardsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new ProductIntroDetailMediumCardsViewHolder(inflate2);
        }
        if (viewType == R.layout.entry_product_intro_detail_highlight_medium_cards) {
            EntryProductIntroDetailHighlightMediumCardsBinding inflate3 = EntryProductIntroDetailHighlightMediumCardsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new ProductIntroDetailHighlightMediumCardsViewHolder(inflate3);
        }
        if (viewType == R.layout.entry_product_intro_detail_small_cards) {
            EntryProductIntroDetailSmallCardsBinding inflate4 = EntryProductIntroDetailSmallCardsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new ProductIntroDetailSmallCardsViewHolder(inflate4);
        }
        if (viewType == R.layout.entry_product_intro_detail_small_cards_slider) {
            EntryProductIntroDetailSmallCardsSliderBinding inflate5 = EntryProductIntroDetailSmallCardsSliderBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
            return new ProductIntroDetailSmallCardsSliderViewHolder(inflate5);
        }
        if (viewType == R.layout.entry_product_intro_detail_faqs) {
            EntryProductIntroDetailFaqsBinding inflate6 = EntryProductIntroDetailFaqsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
            return new ProductIntroDetailFaqsViewHolder(inflate6);
        }
        if (viewType == R.layout.entry_product_intro_detail_notifications) {
            EntryProductIntroDetailNotificationsBinding inflate7 = EntryProductIntroDetailNotificationsBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
            return new ProductIntroDetailNotificationsViewHolder(inflate7);
        }
        if (viewType == R.layout.entry_product_intro_detail_features) {
            EntryProductIntroDetailFeaturesBinding inflate8 = EntryProductIntroDetailFeaturesBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)");
            return new ProductIntroDetailFeaturesViewHolder(inflate8);
        }
        if (viewType == R.layout.entry_product_intro_detail_instruments_collection) {
            EntryProductIntroDetailInstrumentsCollectionBinding inflate9 = EntryProductIntroDetailInstrumentsCollectionBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate9, "inflate(...)");
            return new ProductIntroDetailInstrumentsCollectionViewHolder(inflate9, this.onInstrumentClick, this.onDiscoverClick);
        }
        if (viewType == R.layout.entry_product_intro_detail_fees_table) {
            EntryProductIntroDetailFeesTableBinding inflate10 = EntryProductIntroDetailFeesTableBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate10, "inflate(...)");
            return new ProductIntroDetailFeesTableViewHolder(inflate10);
        }
        throw new IllegalArgumentException("ViewHolder with viewType " + viewType + " is not supported");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ProductIntroDetailMarkdownSectionViewHolder) {
            ProductIntro.Section section = getCurrentList().get(position);
            Intrinsics.checkNotNull(section, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.MarkdownSection");
            ((ProductIntroDetailMarkdownSectionViewHolder) holder).bind((ProductIntro.MarkdownSection) section);
            return;
        }
        if (holder instanceof ProductIntroDetailMediumCardsViewHolder) {
            ProductIntro.Section section2 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section2, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.MediumCards");
            ((ProductIntroDetailMediumCardsViewHolder) holder).bind((ProductIntro.MediumCards) section2);
            return;
        }
        if (holder instanceof ProductIntroDetailHighlightMediumCardsViewHolder) {
            ProductIntro.Section section3 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section3, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.HighlightMediumCards");
            ((ProductIntroDetailHighlightMediumCardsViewHolder) holder).bind((ProductIntro.HighlightMediumCards) section3);
            return;
        }
        if (holder instanceof ProductIntroDetailSmallCardsViewHolder) {
            ProductIntro.Section section4 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section4, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.SmallCards");
            ((ProductIntroDetailSmallCardsViewHolder) holder).bind((ProductIntro.SmallCards) section4);
            return;
        }
        if (holder instanceof ProductIntroDetailSmallCardsSliderViewHolder) {
            ProductIntro.Section section5 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section5, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.SmallCardsSlider");
            ((ProductIntroDetailSmallCardsSliderViewHolder) holder).bind((ProductIntro.SmallCardsSlider) section5);
            return;
        }
        if (holder instanceof ProductIntroDetailFaqsViewHolder) {
            ProductIntro.Section section6 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section6, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.Faqs");
            ((ProductIntroDetailFaqsViewHolder) holder).bind((ProductIntro.Faqs) section6);
            return;
        }
        if (holder instanceof ProductIntroDetailNotificationsViewHolder) {
            ProductIntro.Section section7 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section7, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.Notifications");
            ((ProductIntroDetailNotificationsViewHolder) holder).bind((ProductIntro.Notifications) section7);
            return;
        }
        if (holder instanceof ProductIntroDetailFeaturesViewHolder) {
            ProductIntro.Section section8 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section8, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.Features");
            ((ProductIntroDetailFeaturesViewHolder) holder).bind((ProductIntro.Features) section8);
        } else if (holder instanceof ProductIntroDetailInstrumentsCollectionViewHolder) {
            ProductIntro.Section section9 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section9, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.InstrumentsCollection");
            ((ProductIntroDetailInstrumentsCollectionViewHolder) holder).bind((ProductIntro.InstrumentsCollection) section9);
        } else if (holder instanceof ProductIntroDetailFeesTableViewHolder) {
            ProductIntro.Section section10 = getCurrentList().get(position);
            Intrinsics.checkNotNull(section10, "null cannot be cast to non-null type com.moneyfarm.sections.newproductintro.detail.data.ProductIntro.FeesTable");
            ((ProductIntroDetailFeesTableViewHolder) holder).bind((ProductIntro.FeesTable) section10);
        }
    }

    /* compiled from: ProductIntroDetailAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailAdapter$Companion;", "", "<init>", "()V", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$Section;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DiffUtil.ItemCallback<ProductIntro.Section> getDIFF_CALLBACK() {
            return ProductIntroDetailAdapter.DIFF_CALLBACK;
        }
    }
}
