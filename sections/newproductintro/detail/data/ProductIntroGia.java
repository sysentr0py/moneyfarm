package com.moneyfarm.sections.newproductintro.detail.data;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.adjust.sdk.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ProductIntroGia.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroGia;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "canBeCreated", "", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "", "primaryCtaCallback", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroGia {
    public static final int $stable = 0;
    public static final ProductIntroGia INSTANCE = new ProductIntroGia();
    private static final ProductIntroType productIntroType = ProductIntroType.GIA;

    /* compiled from: ProductIntroGia.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProductIntroGia() {
    }

    public final ProductIntro get(final LifecycleOwner lifecycleOwner, final Observer<FeesUtils.FeesUI> feesObserver, final GetStaticFeesUseCase getStaticFeesUseCase, final Trackers trackers, final PlatformEntity platform, boolean canBeCreated, final Function1<? super ProductIntroDetailViewModel.Action, Unit> onAction, final Function1<? super View, Unit> primaryCtaCallback) {
        HugeIcons icon;
        HugeIcons icon2;
        HugeIcons icon3;
        HugeIcons icon4;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(primaryCtaCallback, "primaryCtaCallback");
        ProductIntro.InfoBarData infoBarDiscretionary$default = ProductIntroUtils.getInfoBarDiscretionary$default(ProductIntroUtils.INSTANCE, null, 1, null);
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16744getProductIntroTitleManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, null, 0, R.drawable.product_illustration_gia_large, true, null, 78, null);
        ProductIntro.Section[] sectionArr = new ProductIntro.Section[6];
        sectionArr[0] = new ProductIntro.MarkdownSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16657getProductIntroMarkdownManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), null, null, 6, null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16552getProductIntroGetOnBoardTitleDiscretionaryGiaJxLJQgU(), new MfSParam[0]);
        FeatureList.Item[] itemArr = new FeatureList.Item[4];
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16466getProductIntroGetOnBoardListDiscretionaryGia1TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16465xb1050206(), new MfSParam[0]);
        int i = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i == 1) {
            icon = HugeIcons.INSTANCE.getIcon("infinity-square");
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("pie-chart");
        }
        itemArr[0] = new FeatureList.Item(m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, null, icon, null, 20, null);
        String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16468getProductIntroGetOnBoardListDiscretionaryGia2TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16467x98a6d865(), new MfSParam[0]);
        int i2 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i2 == 1) {
            icon2 = HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01");
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon2 = HugeIcons.INSTANCE.getIcon("discover-circle");
        }
        itemArr[1] = new FeatureList.Item(m12700smithersCeaDx_A4, m12700smithersCeaDx_A5, null, icon2, null, 20, null);
        String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16470getProductIntroGetOnBoardListDiscretionaryGia3TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16469x8048aec4(), new MfSParam[0]);
        int i3 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i3 == 1) {
            icon3 = HugeIcons.INSTANCE.getIcon("discover-circle");
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon3 = HugeIcons.INSTANCE.getIcon("target-02");
        }
        itemArr[2] = new FeatureList.Item(m12700smithersCeaDx_A6, m12700smithersCeaDx_A7, null, icon3, null, 20, null);
        String m12700smithersCeaDx_A8 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16472getProductIntroGetOnBoardListDiscretionaryGia4TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A9 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16471x67ea8523(), new MfSParam[0]);
        int i4 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i4 == 1) {
            icon4 = HugeIcons.INSTANCE.getIcon("target-02");
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon4 = HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01");
        }
        itemArr[3] = new FeatureList.Item(m12700smithersCeaDx_A8, m12700smithersCeaDx_A9, null, icon4, null, 20, null);
        sectionArr[1] = new ProductIntro.Features(m12700smithersCeaDx_A, CollectionsKt.listOf((Object[]) itemArr));
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        sectionArr[2] = productIntroUtils.getInvestmentChoices(productIntroType2, platform);
        sectionArr[3] = ProductIntroUtils.INSTANCE.getRepricingFeesSectionDiscretionary(productIntroType2, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ProductIntroGia.get$lambda$0(Trackers.this, lifecycleOwner, platform, getStaticFeesUseCase, feesObserver, (View) obj);
                return unit;
            }
        });
        sectionArr[4] = ProductIntroUtils.INSTANCE.getHighlightedSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16274getProductIntroConsultantHeaderManagedPortfoliosJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ActionCardRow[]{ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroGia.get$lambda$1(Function1.this);
                return unit;
            }
        }), ProductUtils.INSTANCE.getPerformanceCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroGia.get$lambda$2(Function1.this, platform);
                return unit;
            }
        })}));
        sectionArr[5] = ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers);
        return new ProductIntro(infoBarDiscretionary$default, model, CollectionsKt.listOfNotNull((Object[]) sectionArr), canBeCreated ? new StickyCTAs.StickyCtaModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16291getProductIntroCtaCreateManagedPortfoliosGiaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        }) : null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$0(Trackers trackers, LifecycleOwner lifecycleOwner, PlatformEntity platformEntity, GetStaticFeesUseCase getStaticFeesUseCase, Observer observer, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(productIntroType));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ProductIntroGia$get$1$1(platformEntity, getStaticFeesUseCase, lifecycleOwner, observer, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$1(Function1 function1) {
        function1.invoke(ProductIntroDetailViewModel.Action.ShowPackages.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$2(Function1 function1, PlatformEntity platformEntity) {
        function1.invoke(new ProductIntroDetailViewModel.Action.ShowPerformance(platformEntity, productIntroType));
        return Unit.INSTANCE;
    }
}
