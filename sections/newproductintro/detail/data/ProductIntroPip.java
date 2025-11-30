package com.moneyfarm.sections.newproductintro.detail.data;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.adjust.sdk.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ProductIntroPip.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroPip;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getManagementFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "canBeCreated", "", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "", "primaryCtaCallback", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroPip {
    public static final int $stable = 0;
    public static final ProductIntroPip INSTANCE = new ProductIntroPip();
    private static final ProductIntroType productIntroType = ProductIntroType.PIP;

    private ProductIntroPip() {
    }

    public final ProductIntro get(final LifecycleOwner lifecycleOwner, final Observer<FeesUtils.FeesUI> feesObserver, final Datamanager datamanager, final GetCustomManagementFeesUseCase getManagementFeesUseCase, final Trackers trackers, boolean canBeCreated, final Function1<? super ProductIntroDetailViewModel.Action, Unit> onAction, final Function1<? super View, Unit> primaryCtaCallback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(getManagementFeesUseCase, "getManagementFeesUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(primaryCtaCallback, "primaryCtaCallback");
        ProductIntro.InfoBarData infoBarDiscretionary$default = ProductIntroUtils.getInfoBarDiscretionary$default(ProductIntroUtils.INSTANCE, null, 1, null);
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16748getProductIntroTitleManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), null, null, 0, R.drawable.product_illustration_pension_large, true, null, 78, null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16661getProductIntroMarkdownManagedPortfoliosPipJxLJQgU(), new MfSParam[0]);
        MfS.Companion companion = MfS.INSTANCE;
        String m14441getMfmFutureDistributorDisclaimerLabelLongJxLJQgU = MfSSmithersKey.INSTANCE.m14441getMfmFutureDistributorDisclaimerLabelLongJxLJQgU();
        MfSParam[] mfSParamArr = {new MfSParam(MfSParam.Key.DistributorName.INSTANCE, "[" + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14437getMfmFutureDistributorDisclaimerDistributorNameJxLJQgU(), new MfSParam[0]) + "]()")};
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16556getProductIntroGetOnBoardTitleDiscretionaryPipJxLJQgU(), new MfSParam[0]);
        FeatureList.Item[] itemArr = {new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16498getProductIntroGetOnBoardListDiscretionaryPip1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16497x9b9c7de(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("file-02"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16500getProductIntroGetOnBoardListDiscretionaryPip2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16499xf15b9e3d(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("target-02"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16502getProductIntroGetOnBoardListDiscretionaryPip3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16501xd8fd749c(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16504getProductIntroGetOnBoardListDiscretionaryPip4TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16503xc09f4afb(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("analytics-up"), null, 20, null)};
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        return new ProductIntro(infoBarDiscretionary$default, model, CollectionsKt.listOfNotNull((Object[]) new ProductIntro.Section[]{new ProductIntro.MarkdownSection(m12700smithersCeaDx_A, companion.m12700smithersCeaDx_A(m14441getMfmFutureDistributorDisclaimerLabelLongJxLJQgU, mfSParamArr), new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroPip$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                boolean z;
                z = ProductIntroPip.get$lambda$0((Context) obj, (String) obj2);
                return Boolean.valueOf(z);
            }
        }), new ProductIntro.Features(m12700smithersCeaDx_A2, CollectionsKt.listOf((Object[]) itemArr)), productIntroUtils.getInvestmentChoices(productIntroType2, PlatformEntity.IT), ProductIntroUtils.INSTANCE.getRepricingFeesSectionDiscretionary(productIntroType2, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroPip$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ProductIntroPip.get$lambda$1(Trackers.this, lifecycleOwner, datamanager, getManagementFeesUseCase, feesObserver, (View) obj);
                return unit;
            }
        }), ProductIntroUtils.INSTANCE.getHighlightedSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16274getProductIntroConsultantHeaderManagedPortfoliosJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ActionCardRow[]{ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroPip$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroPip.get$lambda$2(Function1.this);
                return unit;
            }
        }), ProductUtils.INSTANCE.getPerformanceCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroPip$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroPip.get$lambda$3(Function1.this);
                return unit;
            }
        })})), ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers)}), canBeCreated ? new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16295getProductIntroCtaCreateManagedPortfoliosPipJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroPip$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        }) : null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean get$lambda$0(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null) {
            return true;
        }
        ProductIntroUtils.INSTANCE.showDistributionInfoSheet(parentFragmentActivity, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14439x856bb962(), new MfSParam[0]));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$1(Trackers trackers, LifecycleOwner lifecycleOwner, Datamanager datamanager, GetCustomManagementFeesUseCase getCustomManagementFeesUseCase, Observer observer, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(productIntroType));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ProductIntroPip$get$2$1(datamanager, getCustomManagementFeesUseCase, lifecycleOwner, observer, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$2(Function1 function1) {
        function1.invoke(ProductIntroDetailViewModel.Action.ShowPackages.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$3(Function1 function1) {
        function1.invoke(new ProductIntroDetailViewModel.Action.ShowPerformance(PlatformEntity.IT, productIntroType));
        return Unit.INSTANCE;
    }
}
