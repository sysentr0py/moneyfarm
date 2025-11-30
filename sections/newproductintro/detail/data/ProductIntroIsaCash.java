package com.moneyfarm.sections.newproductintro.detail.data;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.ds.HugeIcons;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroIsaCash.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroIsaCash;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "onShowInfo", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "text", "", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "primaryCtaModel", "Lcom/moneyfarm/ui/StickyCTAs$StickyCtaModel;", "secondaryCtaModel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroIsaCash {
    public static final int $stable = 0;
    public static final ProductIntroIsaCash INSTANCE = new ProductIntroIsaCash();
    private static final ProductIntroType productIntroType = ProductIntroType.ISA_CASH;

    private ProductIntroIsaCash() {
    }

    public final ProductIntro get(final Function2<? super String, ? super String, Unit> onShowInfo, Trackers trackers, StickyCTAs.StickyCtaModel primaryCtaModel, StickyCTAs.StickyCtaModel secondaryCtaModel) {
        Intrinsics.checkNotNullParameter(onShowInfo, "onShowInfo");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16743getProductIntroTitleIsaCashJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16731getProductIntroSubtitleIsaCashJxLJQgU(), new MfSParam[0]), R.drawable.ic_fscs_logo, R.drawable.product_illustration_isa_cash_large, true, null, 66, null);
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16560getProductIntroGetOnBoardTitleIsaCashJxLJQgU(), new MfSParam[0]);
        FeatureList.Item[] itemArr = {new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16540getProductIntroGetOnBoardListIsaCash1TitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16539getProductIntroGetOnBoardListIsaCash1DescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("chart-evaluation"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16544getProductIntroGetOnBoardListIsaCash2TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16541getProductIntroGetOnBoardListIsaCash2DescriptionJxLJQgU(), new MfSParam[0]), new FeatureList.Item.LinkModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16542getProductIntroGetOnBoardListIsaCash2LearnMoreLinkJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroIsaCash$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroIsaCash.get$lambda$0(Function2.this, view);
            }
        }), HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01"), null, 16, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16548getProductIntroGetOnBoardListIsaCash3TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16545getProductIntroGetOnBoardListIsaCash3DescriptionJxLJQgU(), new MfSParam[0]), new FeatureList.Item.LinkModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16546getProductIntroGetOnBoardListIsaCash3LearnMoreLinkJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroIsaCash$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroIsaCash.get$lambda$1(Function2.this, view);
            }
        }), HugeIcons.INSTANCE.getIcon("shield-01"), null, 16, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16550getProductIntroGetOnBoardListIsaCash4TitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16549getProductIntroGetOnBoardListIsaCash4DescriptionJxLJQgU(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("telegram"), null, 20, null)};
        ProductIntroUtils productIntroUtils = ProductIntroUtils.INSTANCE;
        ProductIntroType productIntroType2 = productIntroType;
        return new ProductIntro(null, model, CollectionsKt.listOfNotNull((Object[]) new ProductIntro.Section[]{new ProductIntro.MarkdownSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16656getProductIntroMarkdownIsaCashJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16340getProductIntroDisclaimerIsaCashJxLJQgU(), new MfSParam[0]), null, 4, null), new ProductIntro.Features(m12700smithersCeaDx_A, CollectionsKt.listOf((Object[]) itemArr)), productIntroUtils.getFeesSectionIsaCash(productIntroType2), ProductIntroUtils.INSTANCE.getFAQs(productIntroType2, trackers)}), primaryCtaModel, secondaryCtaModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$0(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16542getProductIntroGetOnBoardListIsaCash2LearnMoreLinkJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16543getProductIntroGetOnBoardListIsaCash2LearnMoreTextJxLJQgU(), new MfSParam[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$1(Function2 function2, View view) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16546getProductIntroGetOnBoardListIsaCash3LearnMoreLinkJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16547getProductIntroGetOnBoardListIsaCash3LearnMoreTextJxLJQgU(), new MfSParam[0]));
    }
}
