package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.data.legacy.IbbotsonInfo;
import com.moneyfarm.data.legacy.PerformanceHistory;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCollapsableHeaderBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewExpectedPerfContentBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewExpectedPerfDetailBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewExpectedPerfP0Binding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewPastPerfContentBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewPastPerfDetailBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewPerformanceBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewSippIllustrationContentBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.ExpectedPerformanceCard;
import com.moneyfarm.ui.PastPerformanceCard;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewPerformance.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J,\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J \u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J \u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\f\u0010$\u001a\u00020%*\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPerformance;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/AbsPortfolioPreviewCollapsableSection;", "<init>", "()V", "mPastPerf", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPastPerfContent;", "mExpectedPerf", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent;", "mSippIllustration", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewSippIllustrationContent;", "mExpectedPerfDetailBinding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewExpectedPerfDetailBinding;", "mPastPerfDetailBinding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewPastPerfDetailBinding;", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewPerformanceBinding;", "getPageFragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "setup", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "select", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "getValueMean", "", "year", "", "getValueInvested", "getValuePerc0025", "getValuePerc0275", "getValuePerc0725", "getValuePerc0975", "isNotCash", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewPerformance extends AbsPortfolioPreviewCollapsableSection {
    public static final int $stable = 8;
    private ScreenPortfolioPreviewExpectedPerfDetailBinding mExpectedPerfDetailBinding;
    private ScreenPortfolioPreviewPastPerfDetailBinding mPastPerfDetailBinding;
    private PortfolioPreviewPastPerfContent mPastPerf = new PortfolioPreviewPastPerfContent();
    private PortfolioPreviewExpectedPerfContent mExpectedPerf = new PortfolioPreviewExpectedPerfContent();
    private PortfolioPreviewSippIllustrationContent mSippIllustration = new PortfolioPreviewSippIllustrationContent();

    public final void init(ScreenPortfolioPreviewPerformanceBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.performanceHeader.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17890getWizardComponentPortfolioPreviewPerformanceTitleJxLJQgU(), new MfSParam[0]));
    }

    private final void init(ScreenPortfolioPreviewExpectedPerfDetailBinding binding, Function0<? extends Fragment> getPageFragment) {
        ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding = binding.expectedPerfDetailHeader;
        screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17913x6983009(), new MfSParam[0]));
        LinkSimple portfolioPreviewCollapsableHeaderCTA = screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
        portfolioPreviewCollapsableHeaderCTA.setVisibility(8);
        PortfolioPreviewExpectedPerfContent portfolioPreviewExpectedPerfContent = this.mExpectedPerf;
        ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContent = binding.screenPortfolioPreviewExpectedPerfContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewExpectedPerfContent, "screenPortfolioPreviewExpectedPerfContent");
        portfolioPreviewExpectedPerfContent.init(screenPortfolioPreviewExpectedPerfContent, getPageFragment);
        this.mExpectedPerfDetailBinding = binding;
    }

    private final void init(ScreenPortfolioPreviewPastPerfDetailBinding binding, Function0<? extends Fragment> getPageFragment) {
        ScreenPortfolioPreviewCollapsableHeaderBinding screenPortfolioPreviewCollapsableHeaderBinding = binding.pastPerfDetailHeader;
        screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeader.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17918x3ba4be6f(), new MfSParam[0]));
        LinkSimple portfolioPreviewCollapsableHeaderCTA = screenPortfolioPreviewCollapsableHeaderBinding.portfolioPreviewCollapsableHeaderCTA;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
        portfolioPreviewCollapsableHeaderCTA.setVisibility(8);
        binding.performanceDetailCardContentPastPerformanceNotAvailableText.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17868getWizardComponentPortfolioPreviewGraphNoDataJxLJQgU(), new MfSParam[0]));
        PortfolioPreviewPastPerfContent portfolioPreviewPastPerfContent = this.mPastPerf;
        ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContent = binding.screenPortfolioPreviewPastPerfContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewPastPerfContent, "screenPortfolioPreviewPastPerfContent");
        TextView screenPortfolioPreviewPastPerfDisclaimer = binding.screenPortfolioPreviewPastPerfDisclaimer;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewPastPerfDisclaimer, "screenPortfolioPreviewPastPerfDisclaimer");
        LinkSimple screenPortfolioPreviewPastPerfDisclaimerCTA = binding.screenPortfolioPreviewPastPerfDisclaimerCTA;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewPastPerfDisclaimerCTA, "screenPortfolioPreviewPastPerfDisclaimerCTA");
        portfolioPreviewPastPerfContent.init(screenPortfolioPreviewPastPerfContent, screenPortfolioPreviewPastPerfDisclaimer, screenPortfolioPreviewPastPerfDisclaimerCTA, getPageFragment);
        this.mPastPerfDetailBinding = binding;
    }

    public final void setup(ScreenPortfolioPreviewPerformanceBinding binding, VMPortfolioPreview component) {
        boolean z;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        CardView performancePastPerformanceCard = binding.performancePastPerformanceCard;
        Intrinsics.checkNotNullExpressionValue(performancePastPerformanceCard, "performancePastPerformanceCard");
        CardView cardView = performancePastPerformanceCard;
        boolean z2 = true;
        if (isNotCash(component)) {
            binding.performancePastPerformanceCardContent.setupPastPerformanceCard(component.getValidatedPerformanceHistory(PortfolioRisk.Low), component.getValidatedPerformanceHistory(PortfolioRisk.Medium), component.getValidatedPerformanceHistory(PortfolioRisk.High));
            z = true;
        } else {
            z = false;
        }
        cardView.setVisibility(z ? 0 : 8);
        ExpectedPerformanceCard performanceExpectedPerformanceCardContent = binding.performanceExpectedPerformanceCardContent;
        Intrinsics.checkNotNullExpressionValue(performanceExpectedPerformanceCardContent, "performanceExpectedPerformanceCardContent");
        ExpectedPerformanceCard expectedPerformanceCard = performanceExpectedPerformanceCardContent;
        if (isNotCash(component)) {
            ExpectedPerformanceCard expectedPerformanceCard2 = binding.performanceExpectedPerformanceCardContent;
            VMPortfolioPreview.PortfolioPreviewState portfolioPreviewStateRiskLow = component.getPortfolioPreviewStateRiskLow();
            IbbotsonInfo ibbotsonInfo = portfolioPreviewStateRiskLow != null ? portfolioPreviewStateRiskLow.getIbbotsonInfo() : null;
            VMPortfolioPreview.PortfolioPreviewState portfolioPreviewStateRiskMedium = component.getPortfolioPreviewStateRiskMedium();
            IbbotsonInfo ibbotsonInfo2 = portfolioPreviewStateRiskMedium != null ? portfolioPreviewStateRiskMedium.getIbbotsonInfo() : null;
            VMPortfolioPreview.PortfolioPreviewState portfolioPreviewStateRiskHigh = component.getPortfolioPreviewStateRiskHigh();
            expectedPerformanceCard2.setupExpectedPerformanceCard(ibbotsonInfo, ibbotsonInfo2, portfolioPreviewStateRiskHigh != null ? portfolioPreviewStateRiskHigh.getIbbotsonInfo() : null, component.getInitialAmount(), component.getMonthlyContribution(), component.getScaleIbbotsonEntries());
            FrameLayout root = binding.performanceExpectedPerformanceCardContentP0.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
        } else {
            ScreenPortfolioPreviewExpectedPerfP0Binding screenPortfolioPreviewExpectedPerfP0Binding = binding.performanceExpectedPerformanceCardContentP0;
            String expectedReturnsV0Title = component.getExpectedReturnsV0Title();
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentCollapsed.expectedPerformanceP0Title.setText(expectedReturnsV0Title);
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentExpanded.expectedPerformanceP0Title.setText(expectedReturnsV0Title);
            String expectedReturnsV0Subtitle = component.getExpectedReturnsV0Subtitle();
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentCollapsed.expectedPerformanceP0Subtitle.setText(expectedReturnsV0Subtitle);
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentExpanded.expectedPerformanceP0Subtitle.setText(expectedReturnsV0Subtitle);
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentCollapsed.expectedPerformanceP0Description.setText(component.getExpectedReturnsV0DescriptionCollapsed());
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentExpanded.expectedPerformanceP0Description.setText(component.getExpectedReturnsV0DescriptionExpanded());
            FrameLayout root2 = screenPortfolioPreviewExpectedPerfP0Binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(0);
            FrameLayout root3 = screenPortfolioPreviewExpectedPerfP0Binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            LinearLayout root4 = screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentCollapsed.getRoot();
            Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
            LinearLayout root5 = screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentExpanded.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            LinkSimple portfolioPreviewCollapsableHeaderCTA = binding.performanceHeader.portfolioPreviewCollapsableHeaderCTA;
            Intrinsics.checkNotNullExpressionValue(portfolioPreviewCollapsableHeaderCTA, "portfolioPreviewCollapsableHeaderCTA");
            showLess(root3, root4, root5, portfolioPreviewCollapsableHeaderCTA);
            z2 = false;
        }
        expectedPerformanceCard.setVisibility(z2 ? 0 : 8);
    }

    public final void select(ScreenPortfolioPreviewPerformanceBinding binding, final VMPortfolioPreview component, final VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, final Function0<? extends Fragment> getPageFragment) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        Intrinsics.checkNotNullParameter(getPageFragment, "getPageFragment");
        if (isNotCash(component)) {
            ExpectedPerformanceCard expectedPerformanceCard = binding.performanceExpectedPerformanceCardContent;
            expectedPerformanceCard.selectExpectedPerformance(portfolioPreviewState.getPortfolioRisk());
            expectedPerformanceCard.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPerformance$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioPreviewPerformance.select$lambda$8$lambda$7(PortfolioPreviewPerformance.this, getPageFragment, component, portfolioPreviewState, view);
                }
            });
            ScreenPortfolioPreviewExpectedPerfDetailBinding screenPortfolioPreviewExpectedPerfDetailBinding = this.mExpectedPerfDetailBinding;
            if (screenPortfolioPreviewExpectedPerfDetailBinding != null) {
                select(screenPortfolioPreviewExpectedPerfDetailBinding, component, portfolioPreviewState);
            }
        } else {
            ScreenPortfolioPreviewExpectedPerfP0Binding screenPortfolioPreviewExpectedPerfP0Binding = binding.performanceExpectedPerformanceCardContentP0;
            String expectedReturnsV0Performance = component.getExpectedReturnsV0Performance();
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentCollapsed.expectedPerformanceP0Performance.setText(expectedReturnsV0Performance);
            screenPortfolioPreviewExpectedPerfP0Binding.expectedPerformanceP0ContentExpanded.expectedPerformanceP0Performance.setText(expectedReturnsV0Performance);
        }
        if (isNotCash(component)) {
            PerformanceHistory[] performanceHistoryArr = (PerformanceHistory[]) component.getValidatedPerformanceHistory(portfolioPreviewState.getPortfolioRisk()).toArray(new PerformanceHistory[0]);
            PerformanceHistory performanceHistory = (PerformanceHistory) ArraysKt.lastOrNull(performanceHistoryArr);
            double annualisedPerformance = performanceHistory != null ? component.getAnnualisedPerformance(performanceHistoryArr, performanceHistory) : 0.0d;
            Pair<Integer, Double> performance = component.getPerformance(performanceHistoryArr, false);
            PastPerformanceCard pastPerformanceCard = binding.performancePastPerformanceCardContent;
            pastPerformanceCard.selectPerformance(portfolioPreviewState.getPortfolioRisk(), annualisedPerformance, performance);
            pastPerformanceCard.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPerformance$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioPreviewPerformance.select$lambda$16$lambda$15(PortfolioPreviewPerformance.this, getPageFragment, component, portfolioPreviewState, view);
                }
            });
            ScreenPortfolioPreviewPastPerfDetailBinding screenPortfolioPreviewPastPerfDetailBinding = this.mPastPerfDetailBinding;
            if (screenPortfolioPreviewPastPerfDetailBinding != null) {
                select(screenPortfolioPreviewPastPerfDetailBinding, component, portfolioPreviewState);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$8$lambda$7(PortfolioPreviewPerformance portfolioPreviewPerformance, Function0 function0, VMPortfolioPreview vMPortfolioPreview, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, View view) {
        Fragment fragment = (Fragment) function0.invoke();
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17890getWizardComponentPortfolioPreviewPerformanceTitleJxLJQgU(), new MfSParam[0]);
        ScreenPortfolioPreviewExpectedPerfDetailBinding screenPortfolioPreviewExpectedPerfDetailBinding = portfolioPreviewPerformance.mExpectedPerfDetailBinding;
        if (screenPortfolioPreviewExpectedPerfDetailBinding == null) {
            screenPortfolioPreviewExpectedPerfDetailBinding = ScreenPortfolioPreviewExpectedPerfDetailBinding.inflate(LayoutInflater.from(view.getContext()));
            Intrinsics.checkNotNull(screenPortfolioPreviewExpectedPerfDetailBinding);
            portfolioPreviewPerformance.init(screenPortfolioPreviewExpectedPerfDetailBinding, (Function0<? extends Fragment>) function0);
            portfolioPreviewPerformance.select(screenPortfolioPreviewExpectedPerfDetailBinding, vMPortfolioPreview, portfolioPreviewState);
            Unit unit = Unit.INSTANCE;
        }
        ScrollView root = screenPortfolioPreviewExpectedPerfDetailBinding.getRoot();
        root.scrollTo(0, 0);
        Unit unit2 = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        portfolioPreviewPerformance.showDetail(fragment, m12700smithersCeaDx_A, root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void select$lambda$16$lambda$15(PortfolioPreviewPerformance portfolioPreviewPerformance, Function0 function0, VMPortfolioPreview vMPortfolioPreview, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, View view) {
        Fragment fragment = (Fragment) function0.invoke();
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17890getWizardComponentPortfolioPreviewPerformanceTitleJxLJQgU(), new MfSParam[0]);
        ScreenPortfolioPreviewPastPerfDetailBinding screenPortfolioPreviewPastPerfDetailBinding = portfolioPreviewPerformance.mPastPerfDetailBinding;
        if (screenPortfolioPreviewPastPerfDetailBinding == null) {
            screenPortfolioPreviewPastPerfDetailBinding = ScreenPortfolioPreviewPastPerfDetailBinding.inflate(LayoutInflater.from(view.getContext()));
            Intrinsics.checkNotNull(screenPortfolioPreviewPastPerfDetailBinding);
            portfolioPreviewPerformance.init(screenPortfolioPreviewPastPerfDetailBinding, (Function0<? extends Fragment>) function0);
            portfolioPreviewPerformance.select(screenPortfolioPreviewPastPerfDetailBinding, vMPortfolioPreview, portfolioPreviewState);
            Unit unit = Unit.INSTANCE;
        }
        ScrollView root = screenPortfolioPreviewPastPerfDetailBinding.getRoot();
        root.scrollTo(0, 0);
        Unit unit2 = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        portfolioPreviewPerformance.showDetail(fragment, m12700smithersCeaDx_A, root);
    }

    private final void select(final ScreenPortfolioPreviewExpectedPerfDetailBinding binding, VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        PortfolioPreviewExpectedPerfContent portfolioPreviewExpectedPerfContent = this.mExpectedPerf;
        ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContent = binding.screenPortfolioPreviewExpectedPerfContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewExpectedPerfContent, "screenPortfolioPreviewExpectedPerfContent");
        portfolioPreviewExpectedPerfContent.setup(screenPortfolioPreviewExpectedPerfContent, component, portfolioPreviewState);
        PortfolioPreviewExpectedPerfContent portfolioPreviewExpectedPerfContent2 = this.mExpectedPerf;
        ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContent2 = binding.screenPortfolioPreviewExpectedPerfContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewExpectedPerfContent2, "screenPortfolioPreviewExpectedPerfContent");
        PortfolioPreviewExpectedPerfContent.select$default(portfolioPreviewExpectedPerfContent2, screenPortfolioPreviewExpectedPerfContent2, portfolioPreviewState, null, 4, null);
        PortfolioPreviewSippIllustrationContent portfolioPreviewSippIllustrationContent = this.mSippIllustration;
        ScreenPortfolioPreviewSippIllustrationContentBinding screenPortfolioPreviewSippIllustrationContent = binding.screenPortfolioPreviewSippIllustrationContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewSippIllustrationContent, "screenPortfolioPreviewSippIllustrationContent");
        portfolioPreviewSippIllustrationContent.select(screenPortfolioPreviewSippIllustrationContent, portfolioPreviewState, new Function1() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPerformance$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit select$lambda$19;
                select$lambda$19 = PortfolioPreviewPerformance.select$lambda$19(ScreenPortfolioPreviewExpectedPerfDetailBinding.this, (VMPortfolioPreview.PortfolioPreviewState.SippIllustration) obj);
                return select$lambda$19;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit select$lambda$19(ScreenPortfolioPreviewExpectedPerfDetailBinding screenPortfolioPreviewExpectedPerfDetailBinding, VMPortfolioPreview.PortfolioPreviewState.SippIllustration sippIllustration) {
        ScreenPortfolioPreviewSippIllustrationContentBinding screenPortfolioPreviewSippIllustrationContentBinding = screenPortfolioPreviewExpectedPerfDetailBinding.screenPortfolioPreviewSippIllustrationContent;
        if (sippIllustration == null) {
            TextView performanceDetailCardContentSippIllustrationTitle = screenPortfolioPreviewSippIllustrationContentBinding.performanceDetailCardContentSippIllustrationTitle;
            Intrinsics.checkNotNullExpressionValue(performanceDetailCardContentSippIllustrationTitle, "performanceDetailCardContentSippIllustrationTitle");
            performanceDetailCardContentSippIllustrationTitle.setVisibility(8);
            TextView textView = screenPortfolioPreviewSippIllustrationContentBinding.performanceDetailCardContentSippIllustrationSubtitle;
            Intrinsics.checkNotNullExpressionValue(textView, "performanceDetailCardCon…tSippIllustrationSubtitle");
            textView.setVisibility(8);
        } else {
            screenPortfolioPreviewSippIllustrationContentBinding.performanceDetailCardContentSippIllustrationTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17925x69a6e8b1(), new MfSParam(MfSParam.Key.Year.INSTANCE, String.valueOf(sippIllustration.getRetirementYear()))));
            screenPortfolioPreviewSippIllustrationContentBinding.performanceDetailCardContentSippIllustrationSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17922xe5907415(), new MfSParam[0]));
            TextView performanceDetailCardContentSippIllustrationTitle2 = screenPortfolioPreviewSippIllustrationContentBinding.performanceDetailCardContentSippIllustrationTitle;
            Intrinsics.checkNotNullExpressionValue(performanceDetailCardContentSippIllustrationTitle2, "performanceDetailCardContentSippIllustrationTitle");
            performanceDetailCardContentSippIllustrationTitle2.setVisibility(0);
            TextView textView2 = screenPortfolioPreviewSippIllustrationContentBinding.performanceDetailCardContentSippIllustrationSubtitle;
            Intrinsics.checkNotNullExpressionValue(textView2, "performanceDetailCardCon…tSippIllustrationSubtitle");
            textView2.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    private final void select(final ScreenPortfolioPreviewPastPerfDetailBinding binding, VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        PortfolioPreviewPastPerfContent portfolioPreviewPastPerfContent = this.mPastPerf;
        ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContent = binding.screenPortfolioPreviewPastPerfContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewPastPerfContent, "screenPortfolioPreviewPastPerfContent");
        portfolioPreviewPastPerfContent.setup(screenPortfolioPreviewPastPerfContent, component, portfolioPreviewState);
        PortfolioPreviewPastPerfContent portfolioPreviewPastPerfContent2 = this.mPastPerf;
        ScreenPortfolioPreviewPastPerfContentBinding screenPortfolioPreviewPastPerfContent2 = binding.screenPortfolioPreviewPastPerfContent;
        Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewPastPerfContent2, "screenPortfolioPreviewPastPerfContent");
        portfolioPreviewPastPerfContent2.select(screenPortfolioPreviewPastPerfContent2, component, portfolioPreviewState, new Function3() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPerformance$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit select$lambda$20;
                select$lambda$20 = PortfolioPreviewPerformance.select$lambda$20(ScreenPortfolioPreviewPastPerfDetailBinding.this, ((Boolean) obj).booleanValue(), ((Double) obj2).doubleValue(), (Pair) obj3);
                return select$lambda$20;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit select$lambda$20(ScreenPortfolioPreviewPastPerfDetailBinding screenPortfolioPreviewPastPerfDetailBinding, boolean z, double d, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<unused var>");
        TextView textView = screenPortfolioPreviewPastPerfDetailBinding.performanceDetailCardContentPastPerformanceNotAvailableText;
        Intrinsics.checkNotNullExpressionValue(textView, "performanceDetailCardCon…rformanceNotAvailableText");
        textView.setVisibility(!z ? 0 : 8);
        return Unit.INSTANCE;
    }

    public final double getValueMean(long year) {
        return this.mExpectedPerf.getValueMean(year);
    }

    public final double getValueInvested(long year) {
        return this.mExpectedPerf.getValueInvested(year);
    }

    public final double getValuePerc0025(long year) {
        return this.mExpectedPerf.getValuePerc0025(year);
    }

    public final double getValuePerc0275(long year) {
        return this.mExpectedPerf.getValuePerc0275(year);
    }

    public final double getValuePerc0725(long year) {
        return this.mExpectedPerf.getValuePerc0725(year);
    }

    public final double getValuePerc0975(long year) {
        return this.mExpectedPerf.getValuePerc0975(year);
    }

    private final boolean isNotCash(VMPortfolioPreview vMPortfolioPreview) {
        return vMPortfolioPreview.getInvestmentStyle() != InvestmentStyle.Cash;
    }
}
