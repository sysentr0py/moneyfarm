package com.moneyfarm.sections.newproductintro.detail.data;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.adjust.sdk.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.fees.GiaAdviceAndExecutionFees;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroGiaAdviceAndExecution.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroGiaAdviceAndExecution;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "canBeCreated", "", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "", "primaryCtaCallback", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroGiaAdviceAndExecution {
    public static final int $stable = 0;
    public static final ProductIntroGiaAdviceAndExecution INSTANCE = new ProductIntroGiaAdviceAndExecution();
    private static final ProductIntroType productIntroType = ProductIntroType.GIA_ADVICE_AND_EXECUTION;

    private ProductIntroGiaAdviceAndExecution() {
    }

    public final ProductIntro get(final LifecycleOwner lifecycleOwner, final Observer<FeesUtils.FeesUI> feesObserver, final GetStaticFeesUseCase getStaticFeesUseCase, final Trackers trackers, PlatformEntity platform, boolean canBeCreated, final Function1<? super ProductIntroDetailViewModel.Action, Unit> onAction, final Function1<? super View, Unit> primaryCtaCallback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(primaryCtaCallback, "primaryCtaCallback");
        ProductIntro.InfoBarData infoBarAdviceAndExecution$default = ProductIntroUtils.getInfoBarAdviceAndExecution$default(ProductIntroUtils.INSTANCE, null, 1, null);
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16742getProductIntroTitleAdviceAndExecutionGiaJxLJQgU(), new MfSParam[0]), null, null, 0, R.drawable.product_illustration_gia_advice_and_execution_large, true, null, 78, null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16551getProductIntroGetOnBoardTitleAdviceAndExecutionGiaJxLJQgU(), new MfSParam[0]);
        FeatureList.Item[] itemArr = {new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16460getProductIntroGetOnBoardListAdviceAndExecutionGia1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16459x8d23a8d5(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("discover-circle"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16462getProductIntroGetOnBoardListAdviceAndExecutionGia2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16461x74c57f34(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("search-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16464getProductIntroGetOnBoardListAdviceAndExecutionGia3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16463x5c675593(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("champion"), null, 20, null)};
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        return new ProductIntro(infoBarAdviceAndExecution$default, model, CollectionsKt.listOfNotNull((Object[]) new ProductIntro.Section[]{new ProductIntro.MarkdownSection(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16655getProductIntroMarkdownAdviceAndExecutionGiaJxLJQgU(), new MfSParam[0]), null, null, 6, null), new ProductIntro.Features(m12700smithersCeaDx_A, CollectionsKt.listOf((Object[]) itemArr)), productIntroUtils.getInvestmentChoices(productIntroType2, platform), ProductIntroUtils.INSTANCE.getFeesSectionAdviceAndExecution(productIntroType2, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGiaAdviceAndExecution$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ProductIntroGiaAdviceAndExecution.get$lambda$0(Trackers.this, getStaticFeesUseCase, lifecycleOwner, feesObserver, (View) obj);
                return unit;
            }
        }), ProductIntroUtils.INSTANCE.getHighlightedSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16273getProductIntroConsultantHeaderAdviceExecutionJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGiaAdviceAndExecution$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroGiaAdviceAndExecution.get$lambda$1(Function1.this);
                return unit;
            }
        }))), ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers)}), (canBeCreated && FeatureProviders.INSTANCE.isEnabled(new Feature.XOProducts())) ? new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16289getProductIntroCtaCreateAdviceAndExecutionGiaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGiaAdviceAndExecution$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        }) : null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$0(Trackers trackers, GetStaticFeesUseCase getStaticFeesUseCase, LifecycleOwner lifecycleOwner, Observer observer, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(productIntroType));
        GiaAdviceAndExecutionFees.INSTANCE.getBottomSheetData(getStaticFeesUseCase).observe(lifecycleOwner, observer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$1(Function1 function1) {
        function1.invoke(ProductIntroDetailViewModel.Action.ShowPackages.INSTANCE);
        return Unit.INSTANCE;
    }
}
