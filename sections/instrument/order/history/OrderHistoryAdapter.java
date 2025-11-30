package com.moneyfarm.sections.instrument.order.history;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import coil3.ImageLoader;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSearchHeaderDateItemBinding;
import com.moneyfarm.databinding.UiComponentSearchItemBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter.BaseSearch;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;
import com.moneyfarm.ui.CellSelectionDetailedCardSliceWithLogo;
import com.moneyfarm.ui.TagView;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderHistoryAdapter.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u0003:\u0004\u0017\u0018\u0019\u001aB1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u001e\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0014\u001a\u00020\u0012H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "Landroidx/paging/PagingDataAdapter;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseViewHolder;", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "imageLoader", "Lcoil3/ImageLoader;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;Lcoil3/ImageLoader;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", "position", "onBindViewHolder", "holder", "BaseViewHolder", "SearchViewHolder", "HeaderDateViewHolder", "BaseSearch", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderHistoryAdapter<T extends BaseSearch> extends PagingDataAdapter<T, BaseViewHolder<? extends T>> {
    public static final int $stable = 8;
    private final ImageLoader imageLoader;
    private final Function1<T, Unit> onClick;

    /* compiled from: OrderHistoryAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "", "SearchItem", "HeaderDate", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$HeaderDate;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$SearchItem;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface BaseSearch {

        /* compiled from: OrderHistoryAdapter.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$HeaderDate;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "text", "", "getText", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface HeaderDate extends BaseSearch {
            String getText();
        }

        /* compiled from: OrderHistoryAdapter.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0005R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0005R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\rR\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\rR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u0014\u0010\u001f\u001a\u0004\u0018\u00010 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00020$X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$SearchItem;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "header", "", "getHeader", "()Ljava/lang/String;", "text", "getText", "footer", "getFooter", "iconRes", "", "getIconRes", "()Ljava/lang/Integer;", "iconUrl", "getIconUrl", "iconPlaceholderRes", "getIconPlaceholderRes", "()I", "valueLabel", "getValueLabel", "footerLabel", "getFooterLabel", "ctaLabel", "getCtaLabel", "iconSize", "getIconSize", "valueColor", "getValueColor", "footerColor", "getFooterColor", "ctaStyle", "Lcom/moneyfarm/ds/components/models/LinkStyle;", "getCtaStyle", "()Lcom/moneyfarm/ds/components/models/LinkStyle;", "promoTag", "", "getPromoTag", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface SearchItem extends BaseSearch {
            String getCtaLabel();

            LinkStyle getCtaStyle();

            String getFooter();

            Integer getFooterColor();

            String getFooterLabel();

            String getHeader();

            int getIconPlaceholderRes();

            Integer getIconRes();

            Integer getIconSize();

            String getIconUrl();

            boolean getPromoTag();

            String getText();

            Integer getValueColor();

            String getValueLabel();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OrderHistoryAdapter(DiffUtil.ItemCallback<T> diffCallback, ImageLoader imageLoader, Function1<? super T, Unit> onClick) {
        super(diffCallback, (CoroutineContext) null, (CoroutineContext) null, 6, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.imageLoader = imageLoader;
        this.onClick = onClick;
    }

    /* compiled from: OrderHistoryAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000*\n\b\u0001\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseViewHolder;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getView", "()Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static class BaseViewHolder<T extends BaseSearch> extends RecyclerView.ViewHolder {
        public static final int $stable = 8;
        private final View view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
        }

        public final View getView() {
            return this.view;
        }
    }

    /* compiled from: OrderHistoryAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ7\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$SearchViewHolder;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$SearchItem;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentSearchItemBinding;", "imageLoader", "Lcoil3/ImageLoader;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentSearchItemBinding;Lcoil3/ImageLoader;)V", "bind", "", "item", "firstSlice", "", "lastSlice", "onClick", "Lkotlin/Function1;", "(Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$SearchItem;ZZLkotlin/jvm/functions/Function1;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class SearchViewHolder<T extends BaseSearch.SearchItem> extends BaseViewHolder<T> {
        public static final int $stable = 8;
        private final UiComponentSearchItemBinding binding;
        private final ImageLoader imageLoader;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SearchViewHolder(UiComponentSearchItemBinding binding, ImageLoader imageLoader) {
            super(r0);
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            CellSelectionDetailedCardSliceWithLogo root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.binding = binding;
            this.imageLoader = imageLoader;
        }

        public final void bind(final T item, boolean firstSlice, boolean lastSlice, final Function1<? super T, Unit> onClick) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo = this.binding.searchItem;
            CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo2 = cellSelectionDetailedCardSliceWithLogo;
            CellSelectionDetailed.setHeader$default(cellSelectionDetailedCardSliceWithLogo2, item.getHeader(), false, 2, null);
            cellSelectionDetailedCardSliceWithLogo.setText(item.getText());
            cellSelectionDetailedCardSliceWithLogo.setFooter(item.getFooter(), true);
            cellSelectionDetailedCardSliceWithLogo.setupSlice(firstSlice, lastSlice, false);
            CellSelectionDetailedCardSliceWithLogo cellSelectionDetailedCardSliceWithLogo3 = cellSelectionDetailedCardSliceWithLogo;
            CellSelectionDetailedCardSlice.setValueLabel$default(cellSelectionDetailedCardSliceWithLogo3, item.getValueLabel(), null, item.getValueColor(), null, true, 10, null);
            CellSelectionDetailedCardSlice.setFooterLabel$default(cellSelectionDetailedCardSliceWithLogo3, item.getFooterLabel(), null, item.getFooterColor(), null, 10, null);
            String ctaLabel = item.getCtaLabel();
            LinkStyle ctaStyle = item.getCtaStyle();
            if (ctaStyle == null) {
                ctaStyle = LinkStyle.Small;
            }
            cellSelectionDetailedCardSliceWithLogo.setCta(ctaLabel, ctaStyle);
            Integer iconRes = item.getIconRes();
            if (iconRes != null) {
                CellSelectionDetailed.setIcon$default(cellSelectionDetailedCardSliceWithLogo2, iconRes.intValue(), null, 2, null);
                Integer iconSize = item.getIconSize();
                int intValue = iconSize != null ? iconSize.intValue() : R.dimen.IconSize32;
                isNotAttached.setImageResourceSize(cellSelectionDetailedCardSliceWithLogo.getIconView(), intValue, intValue);
            }
            cellSelectionDetailedCardSliceWithLogo.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.order.history.OrderHistoryAdapter$SearchViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(item);
                }
            });
            cellSelectionDetailedCardSliceWithLogo.getLogoView().setVisibility(0);
            cellSelectionDetailedCardSliceWithLogo.setImageUrl(this.imageLoader, item.getIconUrl(), item.getIconPlaceholderRes());
            if (item.getPromoTag()) {
                cellSelectionDetailedCardSliceWithLogo.setTag(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13614getDiscoverExecutionOnlyTableBadgesPromoJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, HugeIcons.INSTANCE.getIcon("gift-card"));
            } else {
                cellSelectionDetailedCardSliceWithLogo.hideTag();
            }
        }
    }

    /* compiled from: OrderHistoryAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001¢\u0006\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$HeaderDateViewHolder;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$HeaderDate;", "Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentSearchHeaderDateItemBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentSearchHeaderDateItemBinding;)V", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentSearchHeaderDateItemBinding;", "bind", "", "item", "(Lcom/moneyfarm/sections/instrument/order/history/OrderHistoryAdapter$BaseSearch$HeaderDate;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class HeaderDateViewHolder<T extends BaseSearch.HeaderDate> extends BaseViewHolder<T> {
        public static final int $stable = 8;
        private final UiComponentSearchHeaderDateItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public HeaderDateViewHolder(UiComponentSearchHeaderDateItemBinding binding) {
            super(r0);
            Intrinsics.checkNotNullParameter(binding, "binding");
            TextView root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.binding = binding;
        }

        public final UiComponentSearchHeaderDateItemBinding getBinding() {
            return this.binding;
        }

        public final void bind(T item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.header.setText(item.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder<T> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == R.layout.ui_component_search_item) {
            UiComponentSearchItemBinding inflate = UiComponentSearchItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new SearchViewHolder(inflate, this.imageLoader);
        }
        if (viewType == R.layout.ui_component_search_header_date_item) {
            UiComponentSearchHeaderDateItemBinding inflate2 = UiComponentSearchHeaderDateItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new HeaderDateViewHolder(inflate2);
        }
        throw new IllegalStateException("ViewHolder with viewType " + viewType + " is not supported");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        BaseSearch baseSearch = (BaseSearch) getItem(position);
        if (baseSearch instanceof BaseSearch.HeaderDate) {
            return R.layout.ui_component_search_header_date_item;
        }
        if (baseSearch instanceof BaseSearch.SearchItem) {
            return R.layout.ui_component_search_item;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder<? extends T> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        BaseSearch baseSearch = (BaseSearch) getItem(position);
        if (baseSearch != null) {
            if (baseSearch instanceof BaseSearch.SearchItem) {
                SearchViewHolder searchViewHolder = holder instanceof SearchViewHolder ? (SearchViewHolder) holder : null;
                if (searchViewHolder != null) {
                    searchViewHolder.bind((BaseSearch.SearchItem) baseSearch, position == 0, position == getGlobalSize() - 1, this.onClick);
                    return;
                }
                return;
            }
            if (!(baseSearch instanceof BaseSearch.HeaderDate)) {
                throw new NoWhenBranchMatchedException();
            }
            HeaderDateViewHolder headerDateViewHolder = holder instanceof HeaderDateViewHolder ? (HeaderDateViewHolder) holder : null;
            if (headerDateViewHolder != null) {
                headerDateViewHolder.bind((BaseSearch.HeaderDate) baseSearch);
            }
        }
    }
}
