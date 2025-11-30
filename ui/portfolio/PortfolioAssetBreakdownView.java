package com.moneyfarm.ui.portfolio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BounceInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.moneyfarm.core.utils.ChartDataSetAnimator;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.AssetBreakdownCardBinding;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategoryNewBinding;
import com.moneyfarm.databinding.UiComponentPortfolioAssetBreakdownViewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAssetBreakdownView.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u0017\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u001e\u0010\u0019\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002JD\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\b\u0001\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioAssetBreakdownView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioAssetBreakdownViewBinding;", "dataSetAnimatorAssetBreakdownCard", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "setup", "", "header", "", "assetClasses", "", "Lcom/moneyfarm/ui/portfolio/PortfolioAssetBreakdownView$ItemUI;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "onCardClickListener", "Landroid/view/View$OnClickListener;", "setupChart", "assets", "setupChartSummaries", "addSummaryDescription", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "title", "description", "colorRes", "", "weight", "", "ItemUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioAssetBreakdownView extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentPortfolioAssetBreakdownViewBinding binding;
    private final ChartDataSetAnimator dataSetAnimatorAssetBreakdownCard;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioAssetBreakdownView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioAssetBreakdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioAssetBreakdownViewBinding inflate = UiComponentPortfolioAssetBreakdownViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        PieChart compositionChart = inflate.compositionBreakdownPieChartContainer.compositionChart;
        Intrinsics.checkNotNullExpressionValue(compositionChart, "compositionChart");
        this.dataSetAnimatorAssetBreakdownCard = new ChartDataSetAnimator(compositionChart, 750L, new BounceInterpolator());
        PieChart pieChart = inflate.compositionBreakdownPieChartContainer.compositionChart;
        pieChart.getDescription().setEnabled(false);
        pieChart.getLegend().setEnabled(false);
        pieChart.setRotationEnabled(false);
        pieChart.setHoleRadius(80.0f);
        pieChart.setHoleColor(0);
        PieDataSet pieDataSet = new PieDataSet(new ArrayList(), "Assets");
        pieDataSet.setDrawIcons(false);
        pieDataSet.setSliceSpace(0.0f);
        pieDataSet.setSelectionShift(5.0f);
        PieData pieData = new PieData(pieDataSet);
        pieData.setDrawValues(false);
        pieChart.setData(pieData);
    }

    public /* synthetic */ PortfolioAssetBreakdownView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static /* synthetic */ void setup$default(PortfolioAssetBreakdownView portfolioAssetBreakdownView, String str, List list, FragmentManager fragmentManager, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 8) != 0) {
            onClickListener = null;
        }
        portfolioAssetBreakdownView.setup(str, list, fragmentManager, onClickListener);
    }

    public final void setup(String header, List<ItemUI> assetClasses, FragmentManager fragmentManager, View.OnClickListener onCardClickListener) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        TextView title = this.binding.compositionBreakdownPieChartContainer.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextAndHideIfEmpty(title, header);
        AssetBreakdownCardBinding assetBreakdownCardBinding = this.binding.compositionBreakdownPieChartContainer;
        assetBreakdownCardBinding.compositionChart.setHoleRadius(60.0f);
        ImageView imageView = assetBreakdownCardBinding.imageViewChevron;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, R.color.InterfaceNeutralStrong);
        if (onCardClickListener != null) {
            setOnClickListener(onCardClickListener);
        }
        setupChart(assetClasses);
        setupChartSummaries(assetClasses, fragmentManager);
    }

    private final void setupChart(List<ItemUI> assets) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ItemUI itemUI : assets) {
            arrayList.add(new PieEntry(itemUI.getWeight(), itemUI));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            arrayList2.add(Integer.valueOf(DSExtensionsKt.tokenToColor(context, itemUI.getColorRes())));
        }
        PieChart pieChart = this.binding.compositionBreakdownPieChartContainer.compositionChart;
        pieChart.highlightValues(null);
        pieChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView$setupChart$2$1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                UiComponentPortfolioAssetBreakdownViewBinding uiComponentPortfolioAssetBreakdownViewBinding;
                uiComponentPortfolioAssetBreakdownViewBinding = PortfolioAssetBreakdownView.this.binding;
                uiComponentPortfolioAssetBreakdownViewBinding.compositionBreakdownPieChartContainer.compositionChart.highlightValues(null);
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                UiComponentPortfolioAssetBreakdownViewBinding uiComponentPortfolioAssetBreakdownViewBinding;
                uiComponentPortfolioAssetBreakdownViewBinding = PortfolioAssetBreakdownView.this.binding;
                uiComponentPortfolioAssetBreakdownViewBinding.compositionBreakdownPieChartContainer.compositionChart.highlightValues(null);
            }
        });
        this.dataSetAnimatorAssetBreakdownCard.animate(new ChartDataSetAnimator.PieBundle(arrayList, arrayList2));
    }

    private final void setupChartSummaries(List<ItemUI> assets, FragmentManager fragmentManager) {
        this.binding.compositionBreakdownPieChartContainer.assetsContainer.removeAllViews();
        LayoutInflater from = LayoutInflater.from(getContext());
        for (ItemUI itemUI : assets) {
            LinearLayout assetsContainer = this.binding.compositionBreakdownPieChartContainer.assetsContainer;
            Intrinsics.checkNotNullExpressionValue(assetsContainer, "assetsContainer");
            Intrinsics.checkNotNull(from);
            addSummaryDescription(from, assetsContainer, itemUI.getTitle(), itemUI.getDescription(), itemUI.getColorRes(), itemUI.getWeight(), fragmentManager);
        }
    }

    private final void addSummaryDescription(LayoutInflater inflater, ViewGroup container, final String title, final String description, int colorRes, float weight, final FragmentManager fragmentManager) {
        EntryPortfolioPreviewAssetCategoryNewBinding inflate = EntryPortfolioPreviewAssetCategoryNewBinding.inflate(inflater, container, false);
        inflate.getRoot().setCardBackgroundColor(0);
        inflate.assetCategoryColorBar.setBackgroundResource(colorRes);
        inflate.assetCategoryLabel.setText(title);
        if (description != null) {
            ImageView assetCategoryIcon = inflate.assetCategoryIcon;
            Intrinsics.checkNotNullExpressionValue(assetCategoryIcon, "assetCategoryIcon");
            DSExtensionsKt.setUniconsIconAndHideIfEmpty(assetCategoryIcon, HugeIcons.INSTANCE.getIcon("information-circle"), 16, 0, R.color.InterfaceNeutralRegular);
            final CardView root = inflate.getRoot();
            root.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioAssetBreakdownView.addSummaryDescription$lambda$14$lambda$13$lambda$12(CardView.this, title, description, fragmentManager, view);
                }
            });
            ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = (int) isNotAttached.dpToPx(24, context);
        }
        inflate.assetCategoryValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(weight));
        container.addView(inflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSummaryDescription$lambda$14$lambda$13$lambda$12(CardView cardView, String str, String str2, FragmentManager fragmentManager, View view) {
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(str).setText(CommonUtils.INSTANCE.fromHtmlCompat(str2));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* compiled from: PortfolioAssetBreakdownView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioAssetBreakdownView$ItemUI;", "", "id", "", "weight", "", "title", "description", "colorRes", "", "<init>", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getWeight", "()F", "getTitle", "getDescription", "getColorRes", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ItemUI {
        public static final int $stable = 0;
        private final int colorRes;
        private final String description;
        private final String id;
        private final String title;
        private final float weight;

        public static /* synthetic */ ItemUI copy$default(ItemUI itemUI, String str, float f, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = itemUI.id;
            }
            if ((i2 & 2) != 0) {
                f = itemUI.weight;
            }
            if ((i2 & 4) != 0) {
                str2 = itemUI.title;
            }
            if ((i2 & 8) != 0) {
                str3 = itemUI.description;
            }
            if ((i2 & 16) != 0) {
                i = itemUI.colorRes;
            }
            int i3 = i;
            String str4 = str2;
            return itemUI.copy(str, f, str4, str3, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component5, reason: from getter */
        public final int getColorRes() {
            return this.colorRes;
        }

        public final ItemUI copy(String id, float weight, String title, String description, int colorRes) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new ItemUI(id, weight, title, description, colorRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemUI)) {
                return false;
            }
            ItemUI itemUI = (ItemUI) other;
            return Intrinsics.areEqual(this.id, itemUI.id) && Float.compare(this.weight, itemUI.weight) == 0 && Intrinsics.areEqual(this.title, itemUI.title) && Intrinsics.areEqual(this.description, itemUI.description) && this.colorRes == itemUI.colorRes;
        }

        public int hashCode() {
            int hashCode = ((((this.id.hashCode() * 31) + Float.hashCode(this.weight)) * 31) + this.title.hashCode()) * 31;
            String str = this.description;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.colorRes);
        }

        public String toString() {
            return "ItemUI(id=" + this.id + ", weight=" + this.weight + ", title=" + this.title + ", description=" + this.description + ", colorRes=" + this.colorRes + ")";
        }

        public ItemUI(String id, float f, String title, String str, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.weight = f;
            this.title = title;
            this.description = str;
            this.colorRes = i;
        }

        public /* synthetic */ ItemUI(String str, float f, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, str2, (i2 & 8) != 0 ? null : str3, i);
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final float getWeight() {
            return this.weight;
        }
    }
}
