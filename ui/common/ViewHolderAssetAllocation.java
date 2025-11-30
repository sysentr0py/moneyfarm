package com.moneyfarm.ui.common;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ChartDataSetAnimator;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.EntryPortfolioAssetAllocationBinding;
import com.moneyfarm.databinding.EntryPortfolioCompositionChartAssetBinding;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategoryBinding;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategoryItemBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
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
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ViewHolderAssetAllocation.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002?@B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Je\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0002\u00100J\u001e\u00101\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J\u0016\u00102\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002J\u001e\u00103\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\"\u001a\u00020#H\u0002J*\u00104\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\b\u0010-\u001a\u0004\u0018\u00010\u001a2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J \u00105\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(2\u0006\u0010+\u001a\u00020,2\u0006\u0010)\u001a\u00020*H\u0002J<\u00106\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u00107\u001a\u0004\u0018\u00010\u00032\b\u00108\u001a\u0004\u0018\u00010\u001a2\b\u00109\u001a\u0004\u0018\u00010\u001a2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001f0;H\u0002J:\u0010<\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020>2\u0006\u0010 \u001a\u00020!2\b\u00108\u001a\u0004\u0018\u00010\u001a2\b\u00109\u001a\u0004\u0018\u00010\u001a2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001f0;H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderAssetAllocation;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "v", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioAssetAllocationBinding;", "chartView", "Lcom/github/mikephil/charting/charts/PieChart;", "getChartView", "()Lcom/github/mikephil/charting/charts/PieChart;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "description", "Lcom/moneyfarm/ds/components/MarkdownView;", "getDescription", "()Lcom/moneyfarm/ds/components/MarkdownView;", "assetsContainer", "Landroid/widget/LinearLayout;", "getAssetsContainer", "()Landroid/widget/LinearLayout;", "animator", "", "", "Landroid/animation/ValueAnimator;", "dataSetAnimator", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "setItem", "", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "mode", "Lcom/moneyfarm/ui/common/ViewHolderAssetAllocation$Mode;", "assets", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCompositionEntity$Asset;", "portfolioLevel", "", "investmentAllocationEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "investmentStyleEntity", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "ctaLabel", "ctaCallback", "Landroid/view/View$OnClickListener;", "(Landroidx/fragment/app/Fragment;Lcom/moneyfarm/ui/common/ViewHolderAssetAllocation$Mode;Ljava/util/List;Ljava/lang/Integer;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "setupChart", "setupChartCategories", "setupAssetsNew", "setupAssets", "setupCopies", "animateAsset", "view", "assetId", "assetName", "onDismiss", "Lkotlin/Function0;", "showDetail", "context", "Landroid/content/Context;", "Mode", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderAssetAllocation extends RecyclerView.ViewHolder {
    private static final long ANIM_DURATION = 300;
    private static final long DETAIL_DELAY = 100;
    private final Map<String, ValueAnimator> animator;
    private final EntryPortfolioAssetAllocationBinding binding;
    private final ChartDataSetAnimator dataSetAnimator;
    public static final int $stable = 8;

    /* compiled from: ViewHolderAssetAllocation.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.NewCollapsed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.NewExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.PortfolioDetails.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr2[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentStyleEntity.values().length];
            try {
                iArr3[InvestmentStyleEntity.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[InvestmentStyleEntity.Classic.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[InvestmentStyleEntity.ESG.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[InvestmentStyleEntity.CustomBlend.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[InvestmentStyleEntity.Thematic.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[InvestmentStyleEntity.Undefined.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderAssetAllocation(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        EntryPortfolioAssetAllocationBinding bind = EntryPortfolioAssetAllocationBinding.bind(this.itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.animator = new LinkedHashMap();
        this.dataSetAnimator = new ChartDataSetAnimator(getChartView(), 750L, new BounceInterpolator());
        PieChart chartView = getChartView();
        chartView.getDescription().setEnabled(false);
        chartView.getLegend().setEnabled(false);
        chartView.setRotationEnabled(false);
        chartView.setHoleRadius(65.0f);
        chartView.setHoleColor(0);
        PieDataSet pieDataSet = new PieDataSet(new ArrayList(), "Assets");
        pieDataSet.setDrawIcons(false);
        pieDataSet.setSliceSpace(0.0f);
        pieDataSet.setSelectionShift(3.0f);
        PieData pieData = new PieData(pieDataSet);
        pieData.setDrawValues(false);
        chartView.setData(pieData);
    }

    /* compiled from: ViewHolderAssetAllocation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderAssetAllocation$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "NewCollapsed", "NewExpanded", "PortfolioDetails", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Mode extends Enum<Mode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode NewCollapsed = new Mode("NewCollapsed", 0);
        public static final Mode NewExpanded = new Mode("NewExpanded", 1);
        public static final Mode PortfolioDetails = new Mode("PortfolioDetails", 2);

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{NewCollapsed, NewExpanded, PortfolioDetails};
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
            super(str, i);
        }
    }

    public final PieChart getChartView() {
        PieChart compositionChart = this.binding.compositionChart;
        Intrinsics.checkNotNullExpressionValue(compositionChart, "compositionChart");
        return compositionChart;
    }

    private final TextView getTitle() {
        TextView title = this.binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        return title;
    }

    private final MarkdownView getDescription() {
        MarkdownView description = this.binding.description;
        Intrinsics.checkNotNullExpressionValue(description, "description");
        return description;
    }

    public final LinearLayout getAssetsContainer() {
        LinearLayout assetsContainer = this.binding.assetsContainer;
        Intrinsics.checkNotNullExpressionValue(assetsContainer, "assetsContainer");
        return assetsContainer;
    }

    public static /* synthetic */ void setItem$default(ViewHolderAssetAllocation viewHolderAssetAllocation, Fragment fragment, Mode mode, List list, Integer num, InvestmentAllocationEntity investmentAllocationEntity, InvestmentStyleEntity investmentStyleEntity, String str, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            investmentAllocationEntity = null;
        }
        if ((i & 32) != 0) {
            investmentStyleEntity = null;
        }
        if ((i & 64) != 0) {
            str = null;
        }
        if ((i & 128) != 0) {
            onClickListener = null;
        }
        viewHolderAssetAllocation.setItem(fragment, mode, list, num, investmentAllocationEntity, investmentStyleEntity, str, onClickListener);
    }

    public final void setItem(Fragment r2, Mode mode, List<PortfolioCompositionEntity.Asset> assets, Integer portfolioLevel, InvestmentAllocationEntity investmentAllocationEntity, InvestmentStyleEntity investmentStyleEntity, String ctaLabel, View.OnClickListener ctaCallback) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(assets, "assets");
        if (portfolioLevel != null && investmentStyleEntity != null && investmentAllocationEntity != null) {
            setupCopies(portfolioLevel.intValue(), investmentStyleEntity, investmentAllocationEntity);
        } else {
            getTitle().setVisibility(8);
            getDescription().setVisibility(8);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            if (ctaLabel != null || ctaCallback != null) {
                throw new IllegalArgumentException("NewCollapsed mode does not support CTA");
            }
            setupChartCategories(assets);
            setupAssetsNew(assets, mode);
            return;
        }
        if (i == 2) {
            if (ctaLabel != null || ctaCallback != null) {
                throw new IllegalArgumentException("NewExpanded mode does not support CTA");
            }
            setupChart(r2, assets);
            setupAssetsNew(assets, mode);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        PieChart chartView = getChartView();
        ViewGroup.LayoutParams layoutParams = chartView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
        int dimensionPixelSize = getChartView().getResources().getDimensionPixelSize(R.dimen.AssetAllocationPieChartSize);
        marginLayoutParams2.width = dimensionPixelSize;
        marginLayoutParams2.height = dimensionPixelSize;
        marginLayoutParams2.topMargin = getChartView().getResources().getDimensionPixelSize(R.dimen.CommonMargin8);
        chartView.setLayoutParams(marginLayoutParams);
        setupChart(r2, assets);
        setupAssets(assets, ctaLabel, ctaCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupChart(Fragment r6, List<PortfolioCompositionEntity.Asset> assets) {
        if (!assets.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (PortfolioCompositionEntity.Asset asset : assets) {
                arrayList.add(new PieEntry(asset.getWeight(), asset));
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                arrayList2.add(Integer.valueOf(DSExtensionsKt.tokenToColor(context, DomainmodelExtensionsKt.getAssetColorRes(asset))));
            }
            PieChart chartView = getChartView();
            chartView.highlightValues(null);
            chartView.setOnChartValueSelectedListener(new ViewHolderAssetAllocation$setupChart$1$1(this, r6, chartView));
            chartView.setVisibility(0);
            this.dataSetAnimator.animate(new ChartDataSetAnimator.PieBundle(arrayList, arrayList2));
            return;
        }
        getChartView().setVisibility(8);
        ((PieData) getChartView().getData()).getDataSet().clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupChartCategories(List<PortfolioCompositionEntity.Asset> assets) {
        if (!assets.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (PortfolioCommons.Category category : PortfolioCommons.Category.getEntries()) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : assets) {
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
            PieChart chartView = getChartView();
            chartView.highlightValues(null);
            chartView.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$setupChartCategories$2$1
                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onValueSelected(Entry e, Highlight h) {
                    PieChart chartView2;
                    chartView2 = ViewHolderAssetAllocation.this.getChartView();
                    chartView2.highlightValues(null);
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onNothingSelected() {
                    PieChart chartView2;
                    chartView2 = ViewHolderAssetAllocation.this.getChartView();
                    chartView2.highlightValues(null);
                }
            });
            chartView.setVisibility(0);
            this.dataSetAnimator.animate(new ChartDataSetAnimator.PieBundle(arrayList, arrayList2));
            return;
        }
        getChartView().setVisibility(8);
        ((PieData) getChartView().getData()).getDataSet().clear();
    }

    private static final CardView setupAssetsNew$addCategoryItem(ViewHolderAssetAllocation viewHolderAssetAllocation, final List<PortfolioCompositionEntity.Asset> list, LayoutInflater layoutInflater, final PortfolioCompositionEntity.Asset asset, ViewGroup viewGroup) {
        EntryPortfolioPreviewAssetCategoryItemBinding inflate = EntryPortfolioPreviewAssetCategoryItemBinding.inflate(layoutInflater, viewGroup, false);
        inflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderAssetAllocation.setupAssetsNew$addCategoryItem$lambda$13$lambda$11(ViewHolderAssetAllocation.this, list, asset, view);
            }
        });
        inflate.assetCategoryItemColorBar.setBackgroundResource(DomainmodelExtensionsKt.getAssetColorRes(asset));
        TextView textView = inflate.assetCategoryItemLabel;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("information-circle");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setCompoundDrawablesRelative(null, null, icon.drawable(context, Unicons.Common.InfoCircleSmall.getSize(), 0, com.moneyfarm.designSystem.R.color.AccentBasePrimaryLight), null);
        textView.setText(MfS.INSTANCE.smithers(asset.getNameKey(), new MfSParam[0]));
        inflate.assetCategoryItemValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(asset.getWeight()));
        inflate.getRoot().setTag(asset.getId());
        CardView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "let(...)");
        return root;
    }

    public static final void setupAssetsNew$addCategoryItem$lambda$13$lambda$11(ViewHolderAssetAllocation viewHolderAssetAllocation, List list, PortfolioCompositionEntity.Asset asset, View view) {
        viewHolderAssetAllocation.getChartView().highlightValue(list.indexOf(asset), 0, true);
    }

    private static final EntryPortfolioPreviewAssetCategoryBinding setupAssetsNew$addCategory(ViewHolderAssetAllocation viewHolderAssetAllocation, List<PortfolioCompositionEntity.Asset> list, LayoutInflater layoutInflater, PortfolioCommons.Category category, List<PortfolioCompositionEntity.Asset> list2, Mode mode) {
        String smithers;
        EntryPortfolioPreviewAssetCategoryBinding inflate = EntryPortfolioPreviewAssetCategoryBinding.inflate(layoutInflater, viewHolderAssetAllocation.getAssetsContainer(), false);
        inflate.assetCategoryColorBar.setBackgroundResource(DomainmodelExtensionsKt.getColorRes(category));
        inflate.assetCategoryLabel.setText(MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".title", new MfSParam[0]));
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        float f = 0.0f;
        if (i != 1) {
            smithers = null;
            if (i == 2) {
                for (PortfolioCompositionEntity.Asset asset : list2) {
                    f += asset.getWeight();
                    LinearLayout linearLayout = inflate.assetCategoryAssets;
                    LinearLayout assetCategoryAssets = inflate.assetCategoryAssets;
                    Intrinsics.checkNotNullExpressionValue(assetCategoryAssets, "assetCategoryAssets");
                    linearLayout.addView(setupAssetsNew$addCategoryItem(viewHolderAssetAllocation, list, layoutInflater, asset, assetCategoryAssets));
                }
                LinearLayout assetCategoryAssets2 = inflate.assetCategoryAssets;
                Intrinsics.checkNotNullExpressionValue(assetCategoryAssets2, "assetCategoryAssets");
                assetCategoryAssets2.setVisibility(0);
            }
        } else {
            smithers = MfS.INSTANCE.smithers("assetclass.category." + category.getId() + ".body", new MfSParam[0]);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                f += ((PortfolioCompositionEntity.Asset) it.next()).getWeight();
            }
            LinearLayout assetCategoryAssets3 = inflate.assetCategoryAssets;
            Intrinsics.checkNotNullExpressionValue(assetCategoryAssets3, "assetCategoryAssets");
            assetCategoryAssets3.setVisibility(8);
        }
        TextView assetCategoryDescription = inflate.assetCategoryDescription;
        Intrinsics.checkNotNullExpressionValue(assetCategoryDescription, "assetCategoryDescription");
        DSExtensionsKt.setTextAndHideIfEmpty(assetCategoryDescription, smithers);
        inflate.assetCategoryValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(f));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    private final void setupAssetsNew(List<PortfolioCompositionEntity.Asset> assets, Mode mode) {
        boolean z;
        List<PortfolioCompositionEntity.Asset> list;
        Mode mode2;
        getAssetsContainer().removeAllViews();
        LinearLayout assetsContainer = getAssetsContainer();
        if (assets.isEmpty()) {
            z = false;
        } else {
            LayoutInflater from = LayoutInflater.from(getAssetsContainer().getContext());
            isNotAttached.setupPadding$default(getAssetsContainer(), Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), 2, null);
            for (PortfolioCommons.Category category : PortfolioCommons.Category.getEntries()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : assets) {
                    if (Intrinsics.areEqual(((PortfolioCompositionEntity.Asset) obj).getCategory(), category.getId())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    list = assets;
                    mode2 = mode;
                } else {
                    LinearLayout assetsContainer2 = getAssetsContainer();
                    Intrinsics.checkNotNull(from);
                    list = assets;
                    mode2 = mode;
                    assetsContainer2.addView(setupAssetsNew$addCategory(this, list, from, category, arrayList2, mode2).getRoot());
                }
                assets = list;
                mode = mode2;
            }
            z = true;
        }
        assetsContainer.setVisibility(z ? 0 : 8);
    }

    private final void setupAssets(List<PortfolioCompositionEntity.Asset> assets, String ctaLabel, View.OnClickListener ctaCallback) {
        boolean z;
        getAssetsContainer().removeAllViews();
        LinearLayout assetsContainer = getAssetsContainer();
        if (assets.isEmpty()) {
            z = false;
        } else {
            LayoutInflater from = LayoutInflater.from(getAssetsContainer().getContext());
            LinearLayout assetsContainer2 = getAssetsContainer();
            isNotAttached.setupPadding$default(assetsContainer2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8), 2, null);
            assetsContainer2.setDividerDrawable(ContextCompat.getDrawable(assetsContainer2.getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_12dp));
            assetsContainer2.setShowDividers(2);
            final int i = 0;
            for (Object obj : assets) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PortfolioCompositionEntity.Asset asset = (PortfolioCompositionEntity.Asset) obj;
                LinearLayout assetsContainer3 = getAssetsContainer();
                EntryPortfolioCompositionChartAssetBinding inflate = EntryPortfolioCompositionChartAssetBinding.inflate(from, getAssetsContainer(), false);
                inflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewHolderAssetAllocation.setupAssets$lambda$27$lambda$24$lambda$23$lambda$22(ViewHolderAssetAllocation.this, i, view);
                    }
                });
                ImageView imageView = inflate.icon;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, DomainmodelExtensionsKt.getAssetColorRes(asset)));
                inflate.label.setText(MfS.INSTANCE.smithers(asset.getNameKey(), new MfSParam[0]));
                inflate.value.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(asset.getWeight()));
                ImageView chevron = inflate.chevron;
                Intrinsics.checkNotNullExpressionValue(chevron, "chevron");
                DSExtensionsKt.setUniconsIconAndHideIfEmpty(chevron, HugeIcons.INSTANCE.getIcon("arrow-down-01"), 16, 3, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong);
                inflate.getRoot().setTag(asset.getId());
                assetsContainer3.addView(inflate.getRoot());
                i = i2;
            }
            if (ctaLabel != null && ctaCallback != null) {
                LinearLayout assetsContainer4 = getAssetsContainer();
                Context context2 = getAssetsContainer().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ButtonSimple buttonSimple = new ButtonSimple(context2, null, 0, 6, null);
                buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
                ButtonSimple.setText$default(buttonSimple, ctaLabel, false, 2, null);
                buttonSimple.setOnClickListener(ctaCallback);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams.topMargin = buttonSimple.getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
                buttonSimple.setLayoutParams(marginLayoutParams);
                assetsContainer4.addView(buttonSimple);
            }
            z = true;
        }
        assetsContainer.setVisibility(z ? 0 : 8);
    }

    public static final void setupAssets$lambda$27$lambda$24$lambda$23$lambda$22(ViewHolderAssetAllocation viewHolderAssetAllocation, int i, View view) {
        viewHolderAssetAllocation.getChartView().highlightValue(i, 0, true);
    }

    private final void setupCopies(int portfolioLevel, InvestmentStyleEntity investmentStyleEntity, InvestmentAllocationEntity investmentAllocationEntity) {
        String str;
        DSExtensionsKt.setTextAndHideIfEmpty(getTitle(), MfS.INSTANCE.smithers("portfolio.assetAllocation.p" + portfolioLevel + ".title", new MfSParam[0]));
        int i = WhenMappings.$EnumSwitchMapping$1[investmentAllocationEntity.ordinal()];
        if (i != 1) {
            str = ".managed";
            if (i != 2 && i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = ".fixed";
        }
        String str2 = ".classic";
        switch (WhenMappings.$EnumSwitchMapping$2[investmentStyleEntity.ordinal()]) {
            case 1:
                str2 = ".cash";
                break;
            case 2:
            case 4:
            case 5:
            case 6:
                break;
            case 3:
                str2 = ".esg";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        DSExtensionsKt.setTextAndHideIfEmpty(getDescription(), MfS.INSTANCE.smithers("portfolio.assetAllocation.p" + portfolioLevel + str2 + str + ".markdown", new MfSParam[0]));
    }

    public final synchronized void animateAsset(final Fragment r8, final View view, final String assetId, final String assetName, final Function0<Unit> onDismiss) {
        Throwable th;
        if (view != null) {
            try {
                if (assetId != null) {
                    try {
                        if (!this.animator.containsKey(assetId)) {
                            final View findViewById = view.findViewById(R.id.animationBg);
                            if (findViewById != null) {
                                try {
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 0.25f, 0.0f);
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$$ExternalSyntheticLambda2
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                            ViewHolderAssetAllocation.animateAsset$lambda$30$lambda$29$lambda$28(findViewById, valueAnimator);
                                        }
                                    });
                                    ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$animateAsset$1$1$2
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
                                            map = ViewHolderAssetAllocation.this.animator;
                                            map.remove(assetId);
                                            findViewById.setAlpha(0.0f);
                                        }
                                    });
                                    ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                                    ofFloat.setDuration(300L);
                                    this.animator.put(assetId, ofFloat);
                                    ofFloat.start();
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            view.postDelayed(new Runnable() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$$ExternalSyntheticLambda3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ViewHolderAssetAllocation.animateAsset$lambda$31(ViewHolderAssetAllocation.this, view, r8, assetId, assetName, onDismiss);
                                }
                            }, 100L);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static final void animateAsset$lambda$30$lambda$29$lambda$28(View view, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void animateAsset$lambda$31(ViewHolderAssetAllocation viewHolderAssetAllocation, View view, Fragment fragment, String str, String str2, Function0 function0) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        viewHolderAssetAllocation.showDetail(context, fragment, str, str2, function0);
    }

    private final void showDetail(Context context, Fragment r14, String assetId, String assetName, final Function0<Unit> onDismiss) {
        String smithers = MfS.INSTANCE.smithers("assetclass." + assetId + ".body", new MfSParam[0]);
        if (StringsKt.isBlank(smithers)) {
            return;
        }
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(assetName).setText(CommonUtils.INSTANCE.fromHtmlCompat(smithers));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(r14), text, null, 2, null);
        customView$default.setOnDismissListener(new BottomSheetDialog.OnDismissListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$showDetail$1$1$1
            @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnDismissListener
            public void onDismiss(BottomSheetDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                onDismiss.invoke();
            }
        });
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.common.ViewHolderAssetAllocation$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }
}
