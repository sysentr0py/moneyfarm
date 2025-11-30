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
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.fees.IsaXoFees;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroIsaXo.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroIsaXo;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "primaryCtaModel", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCtaModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroIsaXo {
    public static final int $stable = 0;
    public static final ProductIntroIsaXo INSTANCE = new ProductIntroIsaXo();
    private static final ProductIntroType productIntroType = ProductIntroType.ISA_XO;

    private ProductIntroIsaXo() {
    }

    public final ProductIntro get(final LifecycleOwner lifecycleOwner, final Observer<FeesUtils.FeesUI> feesObserver, AppRouter appRouter, final Trackers trackers, StickyCTAs.StickyCtaModel primaryCtaModel, StickyCTAs.StickyCtaModel secondaryCtaModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        ProductIntro.InfoBarData infoBarXo$default = ProductIntroUtils.getInfoBarXo$default(ProductIntroUtils.INSTANCE, null, 1, null);
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16751getProductIntroTitleShareInvestingIsaJxLJQgU(), new MfSParam[0]), null, null, 0, R.drawable.product_illustration_isa_large, true, null, 78, null);
        ProductIntro.Section[] sectionArr = new ProductIntro.Section[7];
        sectionArr[0] = new ProductIntro.MarkdownSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16664getProductIntroMarkdownShareInvestingIsaJxLJQgU(), new MfSParam[0]), null, null, 6, null);
        sectionArr[1] = new ProductIntro.Features(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16559getProductIntroGetOnBoardTitleExecutionOnlyIsaJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16532getProductIntroGetOnBoardListExecutionOnlyIsa1TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16531x89c50c26(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("coins-01"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16534getProductIntroGetOnBoardListExecutionOnlyIsa2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16533x7166e285(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("telegram"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16536getProductIntroGetOnBoardListExecutionOnlyIsa3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16535x5908b8e4(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("layers-01"), null, 20, null)}));
        sectionArr[2] = FeatureProviders.INSTANCE.isEnabled(new Feature.CollectionProduct()) ? new ProductIntro.InstrumentsCollection(XOProductEntity.Isa, null) : null;
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        sectionArr[3] = productIntroUtils.getInvestmentChoices(productIntroType2, PlatformEntity.GB);
        sectionArr[4] = ProductIntroUtils.INSTANCE.getFeesSectionXo(productIntroType2, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroIsaXo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ProductIntroIsaXo.get$lambda$0(Trackers.this, lifecycleOwner, feesObserver, (View) obj);
                return unit;
            }
        });
        sectionArr[5] = ProductIntroUtils.INSTANCE.getHighlightedSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16275getProductIntroConsultantHeaderShareInvestingJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(ProductIntroUtils.INSTANCE.getConsultantCardXoGB(productIntroType2, appRouter, trackers)));
        sectionArr[6] = ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers);
        return new ProductIntro(infoBarXo$default, model, CollectionsKt.listOfNotNull((Object[]) sectionArr), primaryCtaModel, secondaryCtaModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$0(Trackers trackers, LifecycleOwner lifecycleOwner, Observer observer, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(productIntroType));
        IsaXoFees.INSTANCE.getBottomSheetData().observe(lifecycleOwner, observer);
        return Unit.INSTANCE;
    }
}
