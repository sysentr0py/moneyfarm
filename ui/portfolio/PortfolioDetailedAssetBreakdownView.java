package com.moneyfarm.ui.portfolio;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ChartDataSetAnimator;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategoryBinding;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategoryItemBinding;
import com.moneyfarm.databinding.UiComponentPortfolioDetailedAssetBreakdownViewBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioDetailedAssetBreakdownView.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002()B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u001e\u0010\u001b\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J0\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J0\u0010$\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u00122\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J\u0016\u0010'\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioDetailedAssetBreakdownViewBinding;", "assetsContainer", "Landroid/widget/LinearLayout;", "getAssetsContainer", "()Landroid/widget/LinearLayout;", "dataSetAnimatorAssetBreakdownCard", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "animator", "", "", "Landroid/animation/ValueAnimator;", "setup", "", "assetClasses", "", "Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$ItemUI;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "setupChart", "assets", "animateAsset", "view", "Landroid/view/View;", "item", "Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$ItemUI$SubItem;", "onDismiss", "Lkotlin/Function0;", "showDetail", "title", "description", "setupChartSummaries", "Companion", "ItemUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioDetailedAssetBreakdownView extends FrameLayout {
    private static final long PIE_CHART_ANIMATION_DURATION = 300;
    private final Map<String, ValueAnimator> animator;
    private final UiComponentPortfolioDetailedAssetBreakdownViewBinding binding;
    private final ChartDataSetAnimator dataSetAnimatorAssetBreakdownCard;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioDetailedAssetBreakdownView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailedAssetBreakdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioDetailedAssetBreakdownViewBinding inflate = UiComponentPortfolioDetailedAssetBreakdownViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        PieChart compositionChart = inflate.compositionBreakdownPieChartContainer.compositionChart;
        Intrinsics.checkNotNullExpressionValue(compositionChart, "compositionChart");
        this.dataSetAnimatorAssetBreakdownCard = new ChartDataSetAnimator(compositionChart, 750L, new BounceInterpolator());
        this.animator = new LinkedHashMap();
        PieChart pieChart = inflate.compositionBreakdownPieChartContainer.compositionChart;
        pieChart.getDescription().setEnabled(false);
        pieChart.getLegend().setEnabled(false);
        pieChart.setRotationEnabled(false);
        pieChart.setHoleRadius(65.0f);
        pieChart.setHoleColor(0);
        PieDataSet pieDataSet = new PieDataSet(new ArrayList(), "Assets");
        pieDataSet.setDrawIcons(false);
        pieDataSet.setSliceSpace(0.0f);
        pieDataSet.setSelectionShift(5.0f);
        PieData pieData = new PieData(pieDataSet);
        pieData.setDrawValues(false);
        pieChart.setData(pieData);
    }

    public /* synthetic */ PortfolioDetailedAssetBreakdownView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getAssetsContainer() {
        LinearLayout assetsContainer = this.binding.compositionBreakdownPieChartContainer.assetsContainer;
        Intrinsics.checkNotNullExpressionValue(assetsContainer, "assetsContainer");
        return assetsContainer;
    }

    public final void setup(List<ItemUI> assetClasses, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        TextView title = this.binding.compositionBreakdownPieChartContainer.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        DSExtensionsKt.setTextAndHideIfEmpty(title, (CharSequence) null);
        MarkdownView description = this.binding.compositionBreakdownPieChartContainer.description;
        Intrinsics.checkNotNullExpressionValue(description, "description");
        DSExtensionsKt.setTextAndHideIfEmpty(description, (CharSequence) null);
        setupChart(assetClasses, fragmentManager);
        setupChartSummaries(assetClasses);
    }

    private final void setupChart(List<ItemUI> assets, FragmentManager fragmentManager) {
        PieChart compositionChart = this.binding.compositionBreakdownPieChartContainer.compositionChart;
        Intrinsics.checkNotNullExpressionValue(compositionChart, "compositionChart");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<ItemUI> list = assets;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ItemUI) it.next()).getItems());
        }
        for (ItemUI.SubItem subItem : CollectionsKt.flatten(arrayList3)) {
            arrayList.add(new PieEntry(subItem.getWeight(), subItem));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            arrayList2.add(Integer.valueOf(DSExtensionsKt.tokenToColor(context, subItem.getColorRes())));
        }
        compositionChart.highlightValues(null);
        compositionChart.setOnChartValueSelectedListener(new PortfolioDetailedAssetBreakdownView$setupChart$2$1(this, fragmentManager, compositionChart, compositionChart));
        this.dataSetAnimatorAssetBreakdownCard.animate(new ChartDataSetAnimator.PieBundle(arrayList, arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void animateAsset(final FragmentManager fragmentManager, View view, final ItemUI.SubItem item, final Function0<Unit> onDismiss) {
        if (view != null) {
            if (!this.animator.containsKey(item.getId())) {
                final View findViewById = view.findViewById(R.id.animationBg);
                if (findViewById != null) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 0.25f, 0.0f);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$$ExternalSyntheticLambda0
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            PortfolioDetailedAssetBreakdownView.animateAsset$lambda$7$lambda$6$lambda$5(findViewById, valueAnimator);
                        }
                    });
                    ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$animateAsset$1$1$2
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            Map map;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            map = PortfolioDetailedAssetBreakdownView.this.animator;
                            map.remove(item.getId());
                            findViewById.setAlpha(0.0f);
                        }
                    });
                    ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                    ofFloat.setDuration(300L);
                    this.animator.put(item.getId(), ofFloat);
                    ofFloat.start();
                }
                view.postDelayed(new Runnable() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PortfolioDetailedAssetBreakdownView.animateAsset$lambda$8(PortfolioDetailedAssetBreakdownView.this, fragmentManager, item, onDismiss);
                    }
                }, 100L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateAsset$lambda$7$lambda$6$lambda$5(View view, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateAsset$lambda$8(PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView, FragmentManager fragmentManager, ItemUI.SubItem subItem, Function0 function0) {
        portfolioDetailedAssetBreakdownView.showDetail(fragmentManager, subItem.getTitle(), subItem.getDescription(), function0);
    }

    private final void showDetail(FragmentManager fragmentManager, String title, String description, final Function0<Unit> onDismiss) {
        String str = description;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(title).setText(CommonUtils.INSTANCE.fromHtmlCompat(description));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragmentManager), text, null, 2, null);
        customView$default.setOnDismissListener(new BottomSheetDialog.OnDismissListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$showDetail$1$1$1
            @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnDismissListener
            public void onDismiss(BottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                onDismiss.invoke();
            }
        });
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private static final CardView setupChartSummaries$addCategoryItem(final PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView, final List<ItemUI> list, LayoutInflater layoutInflater, final ItemUI.SubItem subItem, ViewGroup viewGroup) {
        EntryPortfolioPreviewAssetCategoryItemBinding inflate = EntryPortfolioPreviewAssetCategoryItemBinding.inflate(layoutInflater, viewGroup, false);
        inflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioDetailedAssetBreakdownView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioDetailedAssetBreakdownView.setupChartSummaries$addCategoryItem$lambda$15$lambda$13(PortfolioDetailedAssetBreakdownView.this, list, subItem, view);
            }
        });
        inflate.assetCategoryItemColorBar.setBackgroundResource(subItem.getColorRes());
        TextView textView = inflate.assetCategoryItemLabel;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setCompoundDrawablesRelative(null, null, icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryLight), null);
        textView.setText(subItem.getTitle());
        inflate.assetCategoryItemValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(subItem.getWeight()));
        inflate.getRoot().setTag(subItem.getId());
        CardView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "let(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChartSummaries$addCategoryItem$lambda$15$lambda$13(PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView, List list, ItemUI.SubItem subItem, View view) {
        PieChart pieChart = portfolioDetailedAssetBreakdownView.binding.compositionBreakdownPieChartContainer.compositionChart;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ItemUI) it.next()).getItems());
        }
        pieChart.highlightValue(CollectionsKt.flatten(arrayList).indexOf(subItem), 0, true);
    }

    private static final EntryPortfolioPreviewAssetCategoryBinding setupChartSummaries$addCategory(PortfolioDetailedAssetBreakdownView portfolioDetailedAssetBreakdownView, List<ItemUI> list, LayoutInflater layoutInflater, ItemUI itemUI, List<ItemUI.SubItem> list2) {
        EntryPortfolioPreviewAssetCategoryBinding inflate = EntryPortfolioPreviewAssetCategoryBinding.inflate(layoutInflater, portfolioDetailedAssetBreakdownView.getAssetsContainer(), false);
        inflate.assetCategoryColorBar.setBackgroundResource(itemUI.getCategoryColorRes());
        inflate.assetCategoryLabel.setText(itemUI.getCategoryTitle());
        List<ItemUI.SubItem> list3 = list2;
        List arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (ItemUI.SubItem subItem : list3) {
            LinearLayout linearLayout = inflate.assetCategoryAssets;
            LinearLayout assetCategoryAssets = inflate.assetCategoryAssets;
            Intrinsics.checkNotNullExpressionValue(assetCategoryAssets, "assetCategoryAssets");
            linearLayout.addView(setupChartSummaries$addCategoryItem(portfolioDetailedAssetBreakdownView, list, layoutInflater, subItem, assetCategoryAssets));
            arrayList.add(Float.valueOf(subItem.getWeight()));
        }
        List list4 = arrayList;
        if (list4.isEmpty()) {
            list4 = CollectionsKt.listOf(Float.valueOf(0.0f));
        }
        Iterator it = list4.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Float.valueOf(((Number) next).floatValue() + ((Number) it.next()).floatValue());
        }
        float floatValue = ((Number) next).floatValue();
        inflate.assetCategoryAssets.setVisibility(0);
        TextView assetCategoryDescription = inflate.assetCategoryDescription;
        Intrinsics.checkNotNullExpressionValue(assetCategoryDescription, "assetCategoryDescription");
        DSExtensionsKt.setTextAndHideIfEmpty(assetCategoryDescription, (CharSequence) null);
        inflate.assetCategoryValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(floatValue));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    private final void setupChartSummaries(List<ItemUI> assets) {
        getAssetsContainer().removeAllViews();
        LayoutInflater from = LayoutInflater.from(getAssetsContainer().getContext());
        isNotAttached.setupPadding$default(getAssetsContainer(), Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), 2, null);
        for (ItemUI itemUI : assets) {
            if (!itemUI.getItems().isEmpty()) {
                LinearLayout assetsContainer = getAssetsContainer();
                Intrinsics.checkNotNull(from);
                assetsContainer.addView(setupChartSummaries$addCategory(this, assets, from, itemUI, itemUI.getItems()).getRoot());
            }
        }
    }

    /* compiled from: PortfolioDetailedAssetBreakdownView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$ItemUI;", "", "categoryTitle", "", "categoryColorRes", "", "items", "", "Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$ItemUI$SubItem;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getCategoryTitle", "()Ljava/lang/String;", "getCategoryColorRes", "()I", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "SubItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ItemUI {
        public static final int $stable = 8;
        private final int categoryColorRes;
        private final String categoryTitle;
        private final List<SubItem> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItemUI copy$default(ItemUI itemUI, String str, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = itemUI.categoryTitle;
            }
            if ((i2 & 2) != 0) {
                i = itemUI.categoryColorRes;
            }
            if ((i2 & 4) != 0) {
                list = itemUI.items;
            }
            return itemUI.copy(str, i, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCategoryTitle() {
            return this.categoryTitle;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCategoryColorRes() {
            return this.categoryColorRes;
        }

        public final List<SubItem> component3() {
            return this.items;
        }

        public final ItemUI copy(String categoryTitle, int categoryColorRes, List<SubItem> items) {
            Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
            Intrinsics.checkNotNullParameter(items, "items");
            return new ItemUI(categoryTitle, categoryColorRes, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemUI)) {
                return false;
            }
            ItemUI itemUI = (ItemUI) other;
            return Intrinsics.areEqual(this.categoryTitle, itemUI.categoryTitle) && this.categoryColorRes == itemUI.categoryColorRes && Intrinsics.areEqual(this.items, itemUI.items);
        }

        public int hashCode() {
            return (((this.categoryTitle.hashCode() * 31) + Integer.hashCode(this.categoryColorRes)) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "ItemUI(categoryTitle=" + this.categoryTitle + ", categoryColorRes=" + this.categoryColorRes + ", items=" + this.items + ")";
        }

        /* compiled from: PortfolioDetailedAssetBreakdownView.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioDetailedAssetBreakdownView$ItemUI$SubItem;", "", "id", "", "weight", "", "title", "description", "colorRes", "", "<init>", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getWeight", "()F", "getTitle", "getDescription", "getColorRes", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class SubItem {
            public static final int $stable = 0;
            private final int colorRes;
            private final String description;
            private final String id;
            private final String title;
            private final float weight;

            public static /* synthetic */ SubItem copy$default(SubItem subItem, String str, float f, String str2, String str3, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = subItem.id;
                }
                if ((i2 & 2) != 0) {
                    f = subItem.weight;
                }
                if ((i2 & 4) != 0) {
                    str2 = subItem.title;
                }
                if ((i2 & 8) != 0) {
                    str3 = subItem.description;
                }
                if ((i2 & 16) != 0) {
                    i = subItem.colorRes;
                }
                int i3 = i;
                String str4 = str2;
                return subItem.copy(str, f, str4, str3, i3);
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

            public final SubItem copy(String id, float weight, String title, String description, int colorRes) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(title, "title");
                return new SubItem(id, weight, title, description, colorRes);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SubItem)) {
                    return false;
                }
                SubItem subItem = (SubItem) other;
                return Intrinsics.areEqual(this.id, subItem.id) && Float.compare(this.weight, subItem.weight) == 0 && Intrinsics.areEqual(this.title, subItem.title) && Intrinsics.areEqual(this.description, subItem.description) && this.colorRes == subItem.colorRes;
            }

            public int hashCode() {
                int hashCode = ((((this.id.hashCode() * 31) + Float.hashCode(this.weight)) * 31) + this.title.hashCode()) * 31;
                String str = this.description;
                return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.colorRes);
            }

            public String toString() {
                return "SubItem(id=" + this.id + ", weight=" + this.weight + ", title=" + this.title + ", description=" + this.description + ", colorRes=" + this.colorRes + ")";
            }

            public SubItem(String id, float f, String title, String str, int i) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(title, "title");
                this.id = id;
                this.weight = f;
                this.title = title;
                this.description = str;
                this.colorRes = i;
            }

            public /* synthetic */ SubItem(String str, float f, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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

        public ItemUI(String categoryTitle, int i, List<SubItem> items) {
            Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
            Intrinsics.checkNotNullParameter(items, "items");
            this.categoryTitle = categoryTitle;
            this.categoryColorRes = i;
            this.items = items;
        }

        public final int getCategoryColorRes() {
            return this.categoryColorRes;
        }

        public final String getCategoryTitle() {
            return this.categoryTitle;
        }

        public final List<SubItem> getItems() {
            return this.items;
        }
    }
}
