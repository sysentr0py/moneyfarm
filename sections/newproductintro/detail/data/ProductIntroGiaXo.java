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
import com.moneyfarm.domain.fees.GiaXoFees;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.InfoMediumCard;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroGiaXo.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroGiaXo;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "primaryCtaModel", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCtaModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroGiaXo {
    public static final int $stable = 0;
    public static final ProductIntroGiaXo INSTANCE = new ProductIntroGiaXo();
    private static final ProductIntroType productIntroType = ProductIntroType.GIA_XO;

    /* compiled from: ProductIntroGiaXo.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProductIntroGiaXo() {
    }

    public final ProductIntro get(final LifecycleOwner lifecycleOwner, final Observer<FeesUtils.FeesUI> feesObserver, AppRouter appRouter, final Trackers trackers, final PlatformEntity platform, StickyCTAs.StickyCtaModel primaryCtaModel, StickyCTAs.StickyCtaModel secondaryCtaModel) {
        int i;
        HugeIcons icon;
        HugeIcons icon2;
        HugeIcons icon3;
        ProductIntro.MediumCards mediumCards;
        ProductIntro.InstrumentsCollection instrumentsCollection;
        ProductIntro.MediumCards mediumCards2;
        ProductIntro.InfoBarData infoBarData;
        List<? extends Object> emptyList;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(platform, "platform");
        ProductIntro.InfoBarData infoBarXo$default = ProductIntroUtils.getInfoBarXo$default(ProductIntroUtils.INSTANCE, null, 1, null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16750getProductIntroTitleShareInvestingGiaJxLJQgU(), new MfSParam[0]);
        if (WhenMappings.$EnumSwitchMapping$0[platform.ordinal()] == 1) {
            i = R.drawable.product_illustration_gia_xo_it_large;
        } else {
            i = R.drawable.product_illustration_gia_large;
        }
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(m12700smithersCeaDx_A, null, null, 0, i, true, null, 78, null);
        ProductIntro.Section[] sectionArr = new ProductIntro.Section[8];
        sectionArr[0] = new ProductIntro.MarkdownSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16663getProductIntroMarkdownShareInvestingGiaJxLJQgU(), new MfSParam[0]), null, null, 6, null);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16558getProductIntroGetOnBoardTitleExecutionOnlyGiaJxLJQgU(), new MfSParam[0]);
        FeatureList.Item[] itemArr = new FeatureList.Item[3];
        String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16524getProductIntroGetOnBoardListExecutionOnlyGia1TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16523xb4288f6e(), new MfSParam[0]);
        int i2 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i2 == 1) {
            icon = HugeIcons.INSTANCE.getIcon("discover-circle");
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("infinity-square");
        }
        itemArr[0] = new FeatureList.Item(m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, null, icon, null, 20, null);
        String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16526getProductIntroGetOnBoardListExecutionOnlyGia2TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16525x9bca65cd(), new MfSParam[0]);
        int i3 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i3 == 1) {
            icon2 = HugeIcons.INSTANCE.getIcon("file-02");
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon2 = HugeIcons.INSTANCE.getIcon("layers-01");
        }
        itemArr[1] = new FeatureList.Item(m12700smithersCeaDx_A5, m12700smithersCeaDx_A6, null, icon2, null, 20, null);
        String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16528getProductIntroGetOnBoardListExecutionOnlyGia3TitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A8 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16527x836c3c2c(), new MfSParam[0]);
        int i4 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i4 == 1) {
            icon3 = HugeIcons.INSTANCE.getIcon("pie-chart");
        } else {
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            icon3 = HugeIcons.INSTANCE.getIcon("target-02");
        }
        itemArr[2] = new FeatureList.Item(m12700smithersCeaDx_A7, m12700smithersCeaDx_A8, null, icon3, null, 20, null);
        sectionArr[1] = new ProductIntro.Features(m12700smithersCeaDx_A2, CollectionsKt.listOf((Object[]) itemArr));
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.CollectionProduct())) {
            mediumCards = null;
            instrumentsCollection = new ProductIntro.InstrumentsCollection(XOProductEntity.Gia, null);
        } else {
            mediumCards = null;
            instrumentsCollection = null;
        }
        sectionArr[2] = instrumentsCollection;
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        sectionArr[3] = productIntroUtils.getInvestmentChoices(productIntroType2, platform);
        int i5 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i5 == 1) {
            infoBarData = infoBarXo$default;
            mediumCards2 = new ProductIntro.MediumCards(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16676getProductIntroSecuritiesHeaderShareInvestingJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(new ProductIntro.MediumCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16679xb0294142(), new MfSParam[0]), null, Integer.valueOf(R.drawable.ic_product_intro_securities_not_advised), null, CollectionsKt.listOf(new InfoMediumCard.Item(null, 0, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16678xd4854156(), new MfSParam[0]), null, 22, null)), new ProductIntro.MediumCardItem.FooterItem.PlainText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16677x259c2119(), new MfSParam[0])), 10, null)));
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            infoBarData = infoBarXo$default;
            mediumCards2 = mediumCards;
        }
        sectionArr[4] = mediumCards2;
        sectionArr[5] = ProductIntroUtils.INSTANCE.getFeesSectionXo(productIntroType2, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGiaXo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ProductIntroGiaXo.get$lambda$0(Trackers.this, platform, lifecycleOwner, feesObserver, (View) obj);
                return unit;
            }
        });
        ProductIntroUtils productIntroUtils2 = ProductIntroUtils.INSTANCE;
        String m12700smithersCeaDx_A9 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16275getProductIntroConsultantHeaderShareInvestingJxLJQgU(), new MfSParam[0]);
        int i6 = WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
        if (i6 == 1) {
            emptyList = CollectionsKt.emptyList();
        } else {
            if (i6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            emptyList = CollectionsKt.listOf(ProductIntroUtils.INSTANCE.getConsultantCardXoGB(productIntroType2, appRouter, trackers));
        }
        sectionArr[6] = productIntroUtils2.getHighlightedSection(m12700smithersCeaDx_A9, emptyList);
        sectionArr[7] = ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers);
        return new ProductIntro(infoBarData, model, CollectionsKt.listOfNotNull((Object[]) sectionArr), primaryCtaModel, secondaryCtaModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$0(Trackers trackers, PlatformEntity platformEntity, LifecycleOwner lifecycleOwner, Observer observer, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(productIntroType));
        GiaXoFees.INSTANCE.getBottomSheetData(platformEntity).observe(lifecycleOwner, observer);
        return Unit.INSTANCE;
    }
}
