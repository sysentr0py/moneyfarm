package com.moneyfarm.ui.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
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
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.FloatExtensions;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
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
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderAssetBreakdown.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u001e\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderAssetBreakdown;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "v", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "assetBreakdownCardBinding", "Lcom/moneyfarm/databinding/AssetBreakdownCardBinding;", "dataSetAnimatorAssetBreakdownCard", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "setItem", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "titleLabel", "", "assets", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "mode", "Lcom/moneyfarm/ui/common/ViewHolderAssetBreakdown$Mode;", "setupChartCategories", "setupAssetsNew", "getRoundedAssets", "", "Mode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderAssetBreakdown extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final AssetBreakdownCardBinding assetBreakdownCardBinding;
    private final ChartDataSetAnimator dataSetAnimatorAssetBreakdownCard;

    /* compiled from: ViewHolderAssetBreakdown.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.NewAssetBreakdownCard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderAssetBreakdown(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        AssetBreakdownCardBinding bind = AssetBreakdownCardBinding.bind(this.itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.assetBreakdownCardBinding = bind;
        PieChart compositionChart = bind.compositionChart;
        Intrinsics.checkNotNullExpressionValue(compositionChart, "compositionChart");
        this.dataSetAnimatorAssetBreakdownCard = new ChartDataSetAnimator(compositionChart, 750L, new BounceInterpolator());
        PieChart pieChart = bind.compositionChart;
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ViewHolderAssetBreakdown.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderAssetBreakdown$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "NewAssetBreakdownCard", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode NewAssetBreakdownCard = new Mode("NewAssetBreakdownCard", 0);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{NewAssetBreakdownCard};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Mode(String str, int i) {
        }
    }

    public static /* synthetic */ void setItem$default(ViewHolderAssetBreakdown viewHolderAssetBreakdown, Fragment fragment, String str, List list, Mode mode, int i, Object obj) {
        if ((i & 8) != 0) {
            mode = Mode.NewAssetBreakdownCard;
        }
        viewHolderAssetBreakdown.setItem(fragment, str, list, mode);
    }

    public final void setItem(Fragment fragment, String titleLabel, List<PortfolioCompositionEntity.Asset> assets, Mode mode) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(titleLabel, "titleLabel");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        setupChartCategories(assets);
        setupAssetsNew(assets, fragment);
        AssetBreakdownCardBinding assetBreakdownCardBinding = this.assetBreakdownCardBinding;
        assetBreakdownCardBinding.compositionChart.setHoleRadius(60.0f);
        assetBreakdownCardBinding.title.setText(titleLabel);
        ImageView imageView = assetBreakdownCardBinding.imageViewChevron;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(imageView, HugeIcons.INSTANCE.getIcon("arrow-right-01"), Unicons.Common.AngleRight.getSize(), 0, R.color.InterfaceNeutralStrong);
    }

    private final void setupChartCategories(List<PortfolioCompositionEntity.Asset> assets) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<PortfolioCompositionEntity.Asset> roundedAssets = getRoundedAssets(assets);
        for (PortfolioCommons.Category category : PortfolioCommons.Category.values()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : roundedAssets) {
                if (Intrinsics.areEqual(((PortfolioCompositionEntity.Asset) obj).getCategory(), category.getId())) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = arrayList4;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    arrayList6.add(Float.valueOf(((PortfolioCompositionEntity.Asset) it.next()).getWeight()));
                }
                float sumOfFloat = CollectionsKt.sumOfFloat(arrayList6);
                String id = category.getId();
                String id2 = category.getId();
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                arrayList.add(new PieEntry(sumOfFloat, new PortfolioCompositionEntity.Asset(id, id2, sumOfFloat, ZERO, CollectionsKt.emptyList())));
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                arrayList2.add(Integer.valueOf(DSExtensionsKt.tokenToColor(context, DomainmodelExtensionsKt.getColorRes(category))));
            }
        }
        PieChart pieChart = this.assetBreakdownCardBinding.compositionChart;
        pieChart.highlightValues(null);
        pieChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetBreakdown$setupChartCategories$2$1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                AssetBreakdownCardBinding assetBreakdownCardBinding;
                assetBreakdownCardBinding = ViewHolderAssetBreakdown.this.assetBreakdownCardBinding;
                assetBreakdownCardBinding.compositionChart.highlightValues(null);
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                AssetBreakdownCardBinding assetBreakdownCardBinding;
                assetBreakdownCardBinding = ViewHolderAssetBreakdown.this.assetBreakdownCardBinding;
                assetBreakdownCardBinding.compositionChart.highlightValues(null);
            }
        });
        this.dataSetAnimatorAssetBreakdownCard.animate(new ChartDataSetAnimator.PieBundle(arrayList, arrayList2));
    }

    private static final EntryPortfolioPreviewAssetCategoryNewBinding setupAssetsNew$addCategory(final ViewHolderAssetBreakdown viewHolderAssetBreakdown, final Fragment fragment, LayoutInflater layoutInflater, final PortfolioCommons.Category category, List<PortfolioCompositionEntity.Asset> list, int i) {
        EntryPortfolioPreviewAssetCategoryNewBinding inflate = EntryPortfolioPreviewAssetCategoryNewBinding.inflate(layoutInflater, viewHolderAssetBreakdown.assetBreakdownCardBinding.assetsContainer, false);
        inflate.getRoot().setCardBackgroundColor(0);
        inflate.assetCategoryColorBar.setBackgroundResource(DomainmodelExtensionsKt.getColorRes(category));
        inflate.assetCategoryLabel.setText(MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".title", new MfSParam[0]));
        ImageView assetCategoryIcon = inflate.assetCategoryIcon;
        Intrinsics.checkNotNullExpressionValue(assetCategoryIcon, "assetCategoryIcon");
        DSExtensionsKt.setUniconsIconAndHideIfEmpty(assetCategoryIcon, HugeIcons.INSTANCE.getIcon("information-circle"), 16, 0, R.color.InterfaceNeutralRegular);
        CardView root = inflate.getRoot();
        root.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetBreakdown$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderAssetBreakdown.setupAssetsNew$addCategory$lambda$16$lambda$14$lambda$13(ViewHolderAssetBreakdown.this, category, fragment, view);
            }
        });
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        int i2 = i == 3 ? 24 : 40;
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = (int) isNotAttached.dpToPx(i2, context);
        List<PortfolioCompositionEntity.Asset> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((PortfolioCompositionEntity.Asset) it.next()).getWeight()));
        }
        inflate.assetCategoryValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(CollectionsKt.sumOfFloat(arrayList)));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAssetsNew$addCategory$lambda$16$lambda$14$lambda$13(ViewHolderAssetBreakdown viewHolderAssetBreakdown, PortfolioCommons.Category category, Fragment fragment, View view) {
        Context context = viewHolderAssetBreakdown.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".title", new MfSParam[0])).setText(CommonUtils.INSTANCE.fromHtmlCompat(MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".body", new MfSParam[0])));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(fragment), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetBreakdown$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private final void setupAssetsNew(List<PortfolioCompositionEntity.Asset> assets, Fragment fragment) {
        Fragment fragment2;
        this.assetBreakdownCardBinding.assetsContainer.removeAllViews();
        List<PortfolioCompositionEntity.Asset> list = assets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PortfolioCompositionEntity.Asset) it.next()).getCategory());
        }
        int size = CollectionsKt.toSet(arrayList).size();
        List<PortfolioCompositionEntity.Asset> roundedAssets = getRoundedAssets(assets);
        LayoutInflater from = LayoutInflater.from(this.assetBreakdownCardBinding.assetsContainer.getContext());
        PortfolioCommons.Category[] values = PortfolioCommons.Category.values();
        int length = values.length;
        int i = 0;
        while (i < length) {
            PortfolioCommons.Category category = values[i];
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : roundedAssets) {
                if (Intrinsics.areEqual(((PortfolioCompositionEntity.Asset) obj).getCategory(), category.getId())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (arrayList3.isEmpty()) {
                fragment2 = fragment;
            } else {
                LinearLayout linearLayout = this.assetBreakdownCardBinding.assetsContainer;
                Intrinsics.checkNotNull(from);
                fragment2 = fragment;
                linearLayout.addView(setupAssetsNew$addCategory(this, fragment2, from, category, arrayList3, size).getRoot());
            }
            i++;
            fragment = fragment2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<PortfolioCompositionEntity.Asset> getRoundedAssets(List<PortfolioCompositionEntity.Asset> assets) {
        PortfolioCompositionEntity.Asset asset;
        List<PortfolioCompositionEntity.Asset> list = assets;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PortfolioCompositionEntity.Asset asset2 = (PortfolioCompositionEntity.Asset) it.next();
            asset = Intrinsics.areEqual(asset2.getId(), PortfolioCommons.Asset.Cash.getId()) ? null : PortfolioCompositionEntity.Asset.copy$default(asset2, null, null, FloatExtensions.INSTANCE.round(asset2.getWeight(), 2), null, null, 27, null);
            if (asset != null) {
                arrayList.add(asset);
            }
        }
        List<PortfolioCompositionEntity.Asset> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (Intrinsics.areEqual(((PortfolioCompositionEntity.Asset) next).getId(), PortfolioCommons.Asset.Cash.getId())) {
                asset = next;
                break;
            }
        }
        PortfolioCompositionEntity.Asset asset3 = asset;
        if (asset3 != null) {
            FloatExtensions floatExtensions = FloatExtensions.INSTANCE;
            List<PortfolioCompositionEntity.Asset> list2 = mutableList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Float.valueOf(((PortfolioCompositionEntity.Asset) it3.next()).getWeight()));
            }
            PortfolioCompositionEntity.Asset copy$default = PortfolioCompositionEntity.Asset.copy$default(asset3, null, null, floatExtensions.round(1.0f - CollectionsKt.sumOfFloat(arrayList2), 2), null, null, 27, null);
            if (copy$default != null) {
                mutableList.add(copy$default);
            }
        }
        return mutableList;
    }
}
