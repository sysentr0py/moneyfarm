package com.moneyfarm.sections.newproductintro.detail.data;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.databinding.EntryProductIntroDetailCnpSheetBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.InfoMediumCard;
import com.moneyfarm.ui.PerformanceTable;
import com.moneyfarm.ui.StickyCTAs;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroLifeInsurance.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002J\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0002JJ\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\f0\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntroLifeInsurance;", "", "<init>", "()V", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "STORY_ID", "", "buildCnpSheetContent", "Lcom/moneyfarm/databinding/EntryProductIntroDetailCnpSheetBinding;", "Landroid/content/Context;", "showCnpSheet", "", "Landroidx/fragment/app/FragmentActivity;", "get", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "routeChangeCallback", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "onAction", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "primaryCtaCallback", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroLifeInsurance {
    public static final int $stable = 0;
    public static final String STORY_ID = "insurance";
    public static final ProductIntroLifeInsurance INSTANCE = new ProductIntroLifeInsurance();
    private static final ProductIntroType productIntroType = ProductIntroType.LIFE_INSURANCE;

    private ProductIntroLifeInsurance() {
    }

    private final EntryProductIntroDetailCnpSheetBinding buildCnpSheetContent(Context context) {
        EntryProductIntroDetailCnpSheetBinding inflate = EntryProductIntroDetailCnpSheetBinding.inflate(LayoutInflater.from(context));
        MarkdownView markdownView = inflate.header;
        MarkdownView.setTextColorRes$default(markdownView, Integer.valueOf(R.color.TextLabelRegular), null, 2, null);
        MarkdownView.setText$default(markdownView, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16331xb0eb6e35(), new MfSParam[0]), null, null, 6, null);
        inflate.performanceTable.setItems(CollectionsKt.listOf((Object[]) new PerformanceTable.Entry[]{new PerformanceTable.Entry("2022", 0.0098d, 0.0328d), new PerformanceTable.Entry("2021", 0.0114d, 0.0351d), new PerformanceTable.Entry("2020", 0.0112d, 0.0357d), new PerformanceTable.Entry("2019", 0.0092d, 0.0359d), new PerformanceTable.Entry("2018", 0.0084d, 0.0358d)}));
        inflate.tableFooter.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16330x288a18c3(), new MfSParam[0]));
        MarkdownView markdownView2 = inflate.markdown;
        MarkdownView.setTextColorRes$default(markdownView2, Integer.valueOf(R.color.TextLabelRegular), null, 2, null);
        MarkdownView.setText$default(markdownView2, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16332x7a29b188(), new MfSParam[0]), null, null, 6, null);
        ButtonSimple buttonSimple = inflate.button;
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16338xb2be5a54(), new MfSParam[0]), false, 2, null);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    private final void showCnpSheet(FragmentActivity fragmentActivity) {
        EntryProductIntroDetailCnpSheetBinding buildCnpSheetContent = buildCnpSheetContent(fragmentActivity);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        BottomSheetDialog showEmpty = bottomSheetDialog.showEmpty(supportFragmentManager);
        LinearLayout root = buildCnpSheetContent.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(showEmpty, root, null, 2, null);
        buildCnpSheetContent.button.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        });
    }

    public final ProductIntro get(Trackers trackers, final Function1<? super ProductIntroRoute, Unit> routeChangeCallback, final Function1<? super ProductIntroDetailViewModel.Action, Unit> onAction, final Function1<? super View, Unit> primaryCtaCallback) {
        String m13294getContactUsTitleJxLJQgU;
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(routeChangeCallback, "routeChangeCallback");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(primaryCtaCallback, "primaryCtaCallback");
        ProductIntro.InfoBarData infoBarDiscretionary$default = ProductIntroUtils.getInfoBarDiscretionary$default(ProductIntroUtils.INSTANCE, null, 1, null);
        PageHeaderAdapter.Model model = new PageHeaderAdapter.Model(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16747getProductIntroTitleManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16732getProductIntroSubtitleManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_cnp_logo, com.moneyfarm.R.drawable.product_illustration_insurance_large, true, null, 66, null);
        List listOfNotNull = CollectionsKt.listOfNotNull((Object[]) new ProductIntro.Section[]{new ProductIntro.MarkdownSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16660getProductIntroMarkdownManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14441getMfmFutureDistributorDisclaimerLabelLongJxLJQgU(), new MfSParam(MfSParam.Key.DistributorName.INSTANCE, "[" + MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14437getMfmFutureDistributorDisclaimerDistributorNameJxLJQgU(), new MfSParam[0]) + "]()")), new Function2() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                boolean z;
                z = ProductIntroLifeInsurance.get$lambda$8((Context) obj, (String) obj2);
                return Boolean.valueOf(z);
            }
        }), new ProductIntro.Features(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16555getProductIntroGetOnBoardTitleDiscretionaryLifeInsuranceJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16490x3125b521(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16489x32802c85(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("umbrella"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16492x13037ec0(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16491x1a2202e4(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("file-02"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16494xf4e1485f(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16493x1c3d943(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("analytics-up"), null, 20, null), new FeatureList.Item(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16496xd6bf11fe(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16495xe965afa2(), new MfSParam[0]), null, HugeIcons.INSTANCE.getIcon("square-lock-02"), null, 20, null)})), new ProductIntro.MediumCards(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16320x85844ff6(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ProductIntro.MediumCardItem[]{new ProductIntro.MediumCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16318x865d5899(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16319x1cf08a6(), new MfSParam[0]), Integer.valueOf(com.moneyfarm.R.drawable.product_illustration_insurance_sicura_dinamica_small), new InfoMediumCard.CallToAction.Primary(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16309xa57837e(), new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroLifeInsurance.get$lambda$9(Function1.this, view);
            }
        }), CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("shield-01"))), R.color.AccentTokenSecondaryRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16315x18acb3da(), new MfSParam[0]), null, 20, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("checkmark-circle-02"))), R.color.AccentTokenSecondaryRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16316xe1adab1b(), new MfSParam[0]), null, 20, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("coins-01"))), R.color.AccentTokenSecondaryRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16317xaaaea25c(), new MfSParam[0]), null, 20, null)}), null, 32, null), new ProductIntro.MediumCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16313x80683f90(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16314x9d8f9c1d(), new MfSParam[0]), Integer.valueOf(com.moneyfarm.R.drawable.product_illustration_insurance_sicura_100_small), new InfoMediumCard.CallToAction.Primary(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16309xa57837e(), new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroLifeInsurance.get$lambda$10(Function1.this, view);
            }
        }), CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("shield-01"))), R.color.AccentTokenSecondaryRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16310x5b5c9c83(), new MfSParam[0]), null, 20, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("checkmark-circle-02"))), R.color.AccentTokenSecondaryRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16311x245d93c4(), new MfSParam[0]), null, 20, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("coins-01"))), R.color.AccentTokenSecondaryRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16312xed5e8b05(), new MfSParam[0]), null, 20, null)}), null, 32, null)})), new ProductIntro.MediumCards(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16452getProductIntroFeesTitleManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(new ProductIntro.MediumCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16442x7e3fad02(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16436xf6164fb7(), new MfSParam[0]), null, new InfoMediumCard.CallToAction.Link(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16432getProductIntroFeesCardCtaManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]), false, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroLifeInsurance.get$lambda$11(Function1.this, view);
            }
        }, 2, null), CollectionsKt.listOf((Object[]) new InfoMediumCard.Item[]{new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"))), R.color.InterfaceFeedbackPositiveRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16415x3a3fb0d9(), new MfSParam[0]), null, 20, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"))), R.color.InterfaceFeedbackPositiveRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16421x340a81a(), new MfSParam[0]), null, 20, null), new InfoMediumCard.Item(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"))), R.color.InterfaceFeedbackPositiveRegular, 0, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16427xcc419f5b(), new MfSParam[0]), null, 20, null)}), null, 36, null))), new ProductIntro.SmallCards(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16339x37c1ca3b(), new MfSParam[0]), CollectionsKt.listOf(new ProductIntro.SmallCardItem(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16337x97c15224(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16336xbd1a7e55(), new MfSParam[0]), com.moneyfarm.R.drawable.ic_cnp_logo, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16329x1bf4945c(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroLifeInsurance.get$lambda$12(view);
            }
        }))), ProductIntroUtils.INSTANCE.getHighlightedSection(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16274getProductIntroConsultantHeaderManagedPortfoliosJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ActionCardRow[]{ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroLifeInsurance.get$lambda$13(Function1.this);
                return unit;
            }
        }), ProductUtils.INSTANCE.getPerformanceCard(new Function0() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = ProductIntroLifeInsurance.get$lambda$14(Function1.this);
                return unit;
            }
        })})), ProductIntroUtils.INSTANCE.getFAQs(productIntroType, trackers)});
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceEnabled())) {
            m13294getContactUsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m16294getProductIntroCtaCreateManagedPortfoliosLifeInsuranceJxLJQgU();
        } else {
            m13294getContactUsTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU();
        }
        return new ProductIntro(infoBarDiscretionary$default, model, listOfNotNull, new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(m13294getContactUsTitleJxLJQgU, new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        }), null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean get$lambda$8(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null) {
            return true;
        }
        ProductIntroUtils.INSTANCE.showDistributionInfoSheet(parentFragmentActivity, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14438xf64399c9(), new MfSParam[0]));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$9(Function1 function1, View view) {
        function1.invoke(new ProductIntroRoute.LifeInsuranceBranchDetail(LifeInsuranceBranch.MULTI_BRANCH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$10(Function1 function1, View view) {
        function1.invoke(new ProductIntroRoute.LifeInsuranceBranchDetail(LifeInsuranceBranch.FIRST_BRANCH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$11(Function1 function1, View view) {
        function1.invoke(new ProductIntroRoute.LifeInsuranceCostsSheet(LifeInsuranceBranch.MULTI_BRANCH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$12(View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            INSTANCE.showCnpSheet(parentFragmentActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$13(Function1 function1) {
        function1.invoke(ProductIntroDetailViewModel.Action.ShowPackages.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$14(Function1 function1) {
        function1.invoke(new ProductIntroDetailViewModel.Action.ShowPerformance(PlatformEntity.IT, productIntroType));
        return Unit.INSTANCE;
    }
}
