package com.moneyfarm.sections.newproductintro.detail.data;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.adjust.sdk.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ProductIntroSipp.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroSipp;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "", "primaryCtaModel", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCtaModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroSipp {
    public static final int $stable = 0;
    public static final ProductIntroSipp INSTANCE = new ProductIntroSipp();
    private static final ProductIntroType productIntroType = ProductIntroType.SIPP;

    private ProductIntroSipp() {
    }

    public final ProductIntro get(final LifecycleOwner lifecycleOwner, final Observer<FeesUtils.FeesUI> feesObserver, final GetStaticFeesUseCase getStaticFeesUseCase, final Trackers trackers, final Function1<? super ProductIntroDetailViewModel.Action, Unit> onAction, StickyCTAs.StickyCtaModel primaryCtaModel, StickyCTAs.StickyCtaModel secondaryCtaModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        ProductIntro.InfoBarData infoBarDiscretionary$default = ProductIntroUtils.getInfoBarDiscretionary$default(ProductIntroUtils.INSTANCE, null, 1, null);
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16749getProductIntroTitleManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, null, 0, R.drawable.product_illustration_pension_large, true, null, 78, null);
        ProductIntro.Section[] sectionArr = new ProductIntro.Section[7];
        sectionArr[0] = new ProductIntro.MarkdownSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16662getProductIntroMarkdownManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, null, 6, null);
        sectionArr[1] = new ProductIntro.Features(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16557getProductIntroGetOnBoardTitleDiscretionarySippJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16506getProductIntroGetOnBoardListDiscretionarySipp1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16505x521d2531(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("coins-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16509getProductIntroGetOnBoardListDiscretionarySipp2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16507x39befb90(), new MfSParam[0]), new FeatureList.Item.LinkModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13908getGenericCtaLearnMoreJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroSipp$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroSipp.get$lambda$0(view);
            }
        }), HugeIcons.INSTANCE.getIcon("telegram"), null, 16, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16511getProductIntroGetOnBoardListDiscretionarySipp3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16510x2160d1ef(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("analytics-up"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16513getProductIntroGetOnBoardListDiscretionarySipp4TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16512x902a84e(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("target-02"), null, 20, null)}));
        sectionArr[2] = FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2MigrationMessage()) ? new ProductIntro.Notifications(CollectionsKt.listOf(new AlertRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17055getSippMigrationNotificationTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17054getSippMigrationNotificationMessageJxLJQgU(), new MfSParam[0]), AlertStyle.Info.INSTANCE, new AlertCta.LinkBottom(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17052getSippMigrationNotificationLinkCtaJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroSipp$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroSipp.get$lambda$1(Function1.this);
                return unit;
            }
        }, 2, null), false))) : null;
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        sectionArr[3] = productIntroUtils.getInvestmentChoices(productIntroType2, PlatformEntity.GB);
        sectionArr[4] = ProductIntroUtils.INSTANCE.getRepricingFeesSectionDiscretionary(productIntroType2, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroSipp$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ProductIntroSipp.get$lambda$2(Trackers.this, lifecycleOwner, getStaticFeesUseCase, feesObserver, (View) obj);
                return unit;
            }
        });
        sectionArr[5] = ProductIntroUtils.INSTANCE.getHighlightedSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16274getProductIntroConsultantHeaderManagedPortfoliosJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ActionCardRow[]{ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroSipp$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroSipp.get$lambda$3(Function1.this);
                return unit;
            }
        }), ProductUtils.INSTANCE.getPerformanceCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroSipp$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroSipp.get$lambda$4(Function1.this);
                return unit;
            }
        })}));
        sectionArr[6] = ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers);
        return new ProductIntro(infoBarDiscretionary$default, model, CollectionsKt.listOfNotNull((Object[]) sectionArr), primaryCtaModel, secondaryCtaModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$0(View view) {
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonUtils.Companion.startUrlCustomTab$default(companion, context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16508x16262867(), new MfSParam[0]), false, false, false, 0L, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$1(Function1 function1) {
        function1.invoke(new ProductIntroDetailViewModel.Action.NavigateToUrl(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17053getSippMigrationNotificationLinkUrlJxLJQgU(), new MfSParam[0])));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$2(Trackers trackers, LifecycleOwner lifecycleOwner, GetStaticFeesUseCase getStaticFeesUseCase, Observer observer, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(productIntroType));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ProductIntroSipp$get$3$1(getStaticFeesUseCase, lifecycleOwner, observer, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$3(Function1 function1) {
        function1.invoke(ProductIntroDetailViewModel.Action.ShowPackages.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$4(Function1 function1) {
        function1.invoke(new ProductIntroDetailViewModel.Action.ShowPerformance(PlatformEntity.GB, productIntroType));
        return Unit.INSTANCE;
    }
}
