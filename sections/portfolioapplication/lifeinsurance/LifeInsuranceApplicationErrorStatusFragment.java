package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002!\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceApplicationErrorStatusFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "<init>", "()V", "viewModel", "", "getViewModel", "()Ljava/lang/Void;", "reason", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "getReason", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "reason$delegate", "Lkotlin/Lazy;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "Action", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceApplicationErrorStatusFragment extends AbsLifeInsuranceStepFragment<AbsLifeInsuranceStepViewModel> {

    /* renamed from: reason$delegate, reason: from kotlin metadata */
    private final Lazy reason = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason_delegate$lambda$1;
            reason_delegate$lambda$1 = LifeInsuranceApplicationErrorStatusFragment.reason_delegate$lambda$1(LifeInsuranceApplicationErrorStatusFragment.this);
            return reason_delegate$lambda$1;
        }
    });
    private final Void viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.values().length];
            try {
                iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.IdDocumentExpired.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.AmlRequired.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.ApplicationExpired.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.NotEligible.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.Generic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Action.values().length];
            try {
                iArr2[Action.ContactUs.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Action.GoToDashboard.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Action.PersonalDetailsUpdate.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Action.UpdateIdDocument.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public /* bridge */ /* synthetic */ AbsLifeInsuranceStepViewModel getViewModel() {
        return (AbsLifeInsuranceStepViewModel) getViewModel();
    }

    protected Void getViewModel() {
        return this.viewModel;
    }

    private final LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason getReason() {
        return (LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason) this.reason.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason_delegate$lambda$1(LifeInsuranceApplicationErrorStatusFragment lifeInsuranceApplicationErrorStatusFragment) {
        Object obj;
        Object serializable;
        Bundle arguments = lifeInsuranceApplicationErrorStatusFragment.getArguments();
        LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = arguments.getSerializable(LifeInsurancePortfolioApplicationRoute.ERROR_REASON, LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.class);
                obj = serializable;
            } else {
                Object serializable2 = arguments.getSerializable(LifeInsurancePortfolioApplicationRoute.ERROR_REASON);
                obj = (Serializable) ((LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason) (serializable2 instanceof LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason ? serializable2 : null));
            }
            reason = (LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason) obj;
        }
        if (reason != null) {
            return reason;
        }
        throw new IllegalArgumentException("LifeInsurancePortfolioApplicationRoute.ERROR_REASON argument cannot be null".toString());
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        String m14216getLifeInsuranceOnboardingPageErrorStatusIdExpiredTitleJxLJQgU;
        int i = WhenMappings.$EnumSwitchMapping$0[getReason().ordinal()];
        if (i == 1) {
            m14216getLifeInsuranceOnboardingPageErrorStatusIdExpiredTitleJxLJQgU = MfSSmithersKey.INSTANCE.m14216getLifeInsuranceOnboardingPageErrorStatusIdExpiredTitleJxLJQgU();
        } else if (i == 2) {
            m14216getLifeInsuranceOnboardingPageErrorStatusIdExpiredTitleJxLJQgU = MfSSmithersKey.INSTANCE.m14224getLifeInsuranceOnboardingPageErrorStatusInvalidAmlTitleJxLJQgU();
        } else {
            if (i != 3 && i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            m14216getLifeInsuranceOnboardingPageErrorStatusIdExpiredTitleJxLJQgU = MfSSmithersKey.INSTANCE.m14153getLifeInsuranceBreadcrumbsProposalTitleJxLJQgU();
        }
        return isNotAttached.m4toTextrcJrKQc(m14216getLifeInsuranceOnboardingPageErrorStatusIdExpiredTitleJxLJQgU, new MfSParam[0]);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1136103094, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$7;
                onViewCreated$lambda$7 = LifeInsuranceApplicationErrorStatusFragment.onViewCreated$lambda$7(LifeInsuranceApplicationErrorStatusFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$7;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(final LifeInsuranceApplicationErrorStatusFragment lifeInsuranceApplicationErrorStatusFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3547L1490,75@3532L1505:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1136103094, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment.onViewCreated.<anonymous> (LifeInsuranceApplicationErrorStatusFragment.kt:75)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-663087162, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$7$lambda$6;
                    onViewCreated$lambda$7$lambda$6 = LifeInsuranceApplicationErrorStatusFragment.onViewCreated$lambda$7$lambda$6(LifeInsuranceApplicationErrorStatusFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6(final LifeInsuranceApplicationErrorStatusFragment lifeInsuranceApplicationErrorStatusFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@3581L1442,76@3565L1458:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-663087162, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment.onViewCreated.<anonymous>.<anonymous> (LifeInsuranceApplicationErrorStatusFragment.kt:76)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-262390106, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$7$lambda$6$lambda$5;
                    onViewCreated$lambda$7$lambda$6$lambda$5 = LifeInsuranceApplicationErrorStatusFragment.onViewCreated$lambda$7$lambda$6$lambda$5(LifeInsuranceApplicationErrorStatusFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5(final LifeInsuranceApplicationErrorStatusFragment lifeInsuranceApplicationErrorStatusFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3678L1327,77@3603L1402:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262390106, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceApplicationErrorStatusFragment.kt:77)");
            }
            Companion companion = INSTANCE;
            LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason = lifeInsuranceApplicationErrorStatusFragment.getReason();
            ComposerKt.sourceInformationMarkerStart(composer, 1246183029, "CC(remember):LifeInsuranceApplicationErrorStatusFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(lifeInsuranceApplicationErrorStatusFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = LifeInsuranceApplicationErrorStatusFragment.onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(LifeInsuranceApplicationErrorStatusFragment.this, view, (LifeInsuranceApplicationErrorStatusFragment.Action) obj);
                        return onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.PageContent(reason, (Function1) rememberedValue, composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(LifeInsuranceApplicationErrorStatusFragment lifeInsuranceApplicationErrorStatusFragment, View view, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int i = WhenMappings.$EnumSwitchMapping$1[action.ordinal()];
        if (i == 1) {
            AppRouter.navigateTo$default(lifeInsuranceApplicationErrorStatusFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
        } else if (i == 2) {
            AppRouter.navigateTo$default(lifeInsuranceApplicationErrorStatusFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
        } else if (i == 3) {
            AppRouter.navigateTo$default(lifeInsuranceApplicationErrorStatusFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToPersonalDetailsUpdate("portfolio-application/life-insurance/" + lifeInsuranceApplicationErrorStatusFragment.getParentViewModel().getApplicationId()), false, 4, null);
            FragmentActivity activity = lifeInsuranceApplicationErrorStatusFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            AppRouter.navigateTo$default(lifeInsuranceApplicationErrorStatusFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToIdentificationDocumentUpdate(), false, 4, null);
            FragmentActivity activity2 = lifeInsuranceApplicationErrorStatusFragment.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceApplicationErrorStatusFragment$Action;", "", "ctaLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "style", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;)V", "getCtaLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "ContactUs", "GoToDashboard", "PersonalDetailsUpdate", "UpdateIdDocument", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Action {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Action[] $VALUES;
        public static final Action ContactUs = new Action("ContactUs", 0, MfSSmithersKey.INSTANCE.m14212getLifeInsuranceOnboardingPageErrorStatusCtaContactUsJxLJQgU(), ButtonSimpleStyle.Secondary.INSTANCE);
        public static final Action GoToDashboard = new Action("GoToDashboard", 1, MfSSmithersKey.INSTANCE.m13905getGenericCtaGoToDashboardJxLJQgU(), null, 2, null);
        public static final Action PersonalDetailsUpdate = new Action("PersonalDetailsUpdate", 2, MfSSmithersKey.INSTANCE.m14221getLifeInsuranceOnboardingPageErrorStatusInvalidAmlCtaJxLJQgU(), null, 2, null);
        public static final Action UpdateIdDocument = new Action("UpdateIdDocument", 3, MfSSmithersKey.INSTANCE.m14213getLifeInsuranceOnboardingPageErrorStatusIdExpiredCtaJxLJQgU(), null, 2, null);
        private final String ctaLabel;
        private final ButtonSimpleStyle style;

        private static final /* synthetic */ Action[] $values() {
            return new Action[]{ContactUs, GoToDashboard, PersonalDetailsUpdate, UpdateIdDocument};
        }

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        private Action(String str, int i, String str2, ButtonSimpleStyle buttonSimpleStyle) {
            this.ctaLabel = str2;
            this.style = buttonSimpleStyle;
        }

        /* synthetic */ Action(String str, int i, String str2, ButtonSimpleStyle.Primary primary, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, str2, (i2 & 2) != 0 ? ButtonSimpleStyle.Primary.INSTANCE : primary);
        }

        /* renamed from: getCtaLabel-JxLJQgU, reason: not valid java name and from getter */
        public final String getCtaLabel() {
            return this.ctaLabel;
        }

        public final ButtonSimpleStyle getStyle() {
            return this.style;
        }

        static {
            Action[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\tH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceApplicationErrorStatusFragment$Companion;", "", "<init>", "()V", "PageContent", "", "reason", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "onActionClicked", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceApplicationErrorStatusFragment$Action;", "(Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: LifeInsuranceApplicationErrorStatusFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.values().length];
                try {
                    iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.AmlRequired.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.ApplicationExpired.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.NotEligible.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.IdDocumentExpired.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.Generic.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$5(Companion companion, LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, Function1 function1, int i, Composer composer, int i2) {
            companion.PageContent(reason, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final void PageContent(final LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, final Function1<? super Action, Unit> onActionClicked, Composer composer, final int i) {
            int i2;
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(onActionClicked, "onActionClicked");
            Composer startRestartGroup = composer.startRestartGroup(694637040);
            ComposerKt.sourceInformation(startRestartGroup, "C(PageContent)N(reason,onActionClicked)123@5803L3790,121@5738L3855:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
            if ((i & 6) == 0) {
                i2 = (startRestartGroup.changed(reason.ordinal()) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= startRestartGroup.changedInstance(onActionClicked) ? 32 : 16;
            }
            if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(694637040, i2, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment.Companion.PageContent (LifeInsuranceApplicationErrorStatusFragment.kt:121)");
                }
                SurfaceKt.m2553SurfaceFjzlyU(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-958930388, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$4;
                        PageContent$lambda$4 = LifeInsuranceApplicationErrorStatusFragment.Companion.PageContent$lambda$4(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.this, onActionClicked, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$4;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572870, 62);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$5;
                        PageContent$lambda$5 = LifeInsuranceApplicationErrorStatusFragment.Companion.PageContent$lambda$5(LifeInsuranceApplicationErrorStatusFragment.Companion.this, reason, onActionClicked, i, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$5;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$4(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason reason, final Function1 function1, Composer composer, int i) {
            String m14222xe307b44;
            String m14223xef9b3366;
            List<Action> listOf;
            ComposerKt.sourceInformation(composer, "C126@5897L21,124@5817L3766:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-958930388, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment.Companion.PageContent.<anonymous> (LifeInsuranceApplicationErrorStatusFragment.kt:124)");
                }
                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1222paddingVpY3zN4);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1321527477, "C164@8424L46,163@8387L148,172@8770L7,173@8841L10,174@8899L6,167@8552L390,178@9019L7,177@8960L169,181@9146L38:LifeInsuranceApplicationErrorStatusFragment.kt#v51kwj");
                int i2 = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
                if (i2 == 1) {
                    m14222xe307b44 = MfSSmithersKey.INSTANCE.m14222xe307b44();
                    m14223xef9b3366 = MfSSmithersKey.INSTANCE.m14223xef9b3366();
                    listOf = CollectionsKt.listOf(Action.PersonalDetailsUpdate);
                } else if (i2 == 2) {
                    m14222xe307b44 = MfSSmithersKey.INSTANCE.m14211x2f8c40e1();
                    m14223xef9b3366 = MfSSmithersKey.INSTANCE.m14210xb4a45ad2();
                    listOf = CollectionsKt.listOf((Object[]) new Action[]{Action.GoToDashboard, Action.ContactUs});
                } else if (i2 == 3) {
                    m14222xe307b44 = MfSSmithersKey.INSTANCE.m14226x6a3182ce();
                    m14223xef9b3366 = MfSSmithersKey.INSTANCE.m14225x59d735c5();
                    listOf = CollectionsKt.listOf((Object[]) new Action[]{Action.GoToDashboard, Action.ContactUs});
                } else if (i2 == 4) {
                    m14222xe307b44 = MfSSmithersKey.INSTANCE.m14214getLifeInsuranceOnboardingPageErrorStatusIdExpiredHeaderJxLJQgU();
                    m14223xef9b3366 = MfSSmithersKey.INSTANCE.m14215x82c585d7();
                    listOf = CollectionsKt.listOf(Action.UpdateIdDocument);
                } else {
                    if (i2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m14222xe307b44 = MfSSmithersKey.INSTANCE.m14228x6310e6();
                    m14223xef9b3366 = MfSSmithersKey.INSTANCE.m14227x8a9dd0ad();
                    listOf = CollectionsKt.listOf((Object[]) new Action[]{Action.GoToDashboard, Action.ContactUs});
                }
                String str = m14222xe307b44;
                String str2 = m14223xef9b3366;
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_alert_icon, composer, 0), (String) null, (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 48, 124);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(str, new MfSParam[0]), m1225paddingqDBjuR0$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH3(), composer, 0, 0, 65528);
                ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = composer.consume(localSmithers2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(((SmithersContext) consume2).mo10998smithersCeaDx_A(str2, new MfSParam[0]), null, null, 0, com.moneyfarm.designSystem.R.color.TextParagraphRegular, 0, 0, composer, 0, b.n);
                Composer composer2 = composer;
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                composer2.startReplaceGroup(-1428007171);
                ComposerKt.sourceInformation(composer2, "*186@9393L7,188@9506L23,184@9240L311");
                for (final Action action : listOf) {
                    Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                    ProvidableCompositionLocal<SmithersContext> localSmithers3 = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume3 = composer2.consume(localSmithers3);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String mo10998smithersCeaDx_A = ((SmithersContext) consume3).mo10998smithersCeaDx_A(action.getCtaLabel(), new MfSParam[0]);
                    ButtonSimpleStyle style = action.getStyle();
                    ComposerKt.sourceInformationMarkerStart(composer2, 552206904, "CC(remember):LifeInsuranceApplicationErrorStatusFragment.kt#9igjgp");
                    boolean changed = composer2.changed(function1) | composer2.changed(action.ordinal());
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceApplicationErrorStatusFragment$Companion$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PageContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                                PageContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = LifeInsuranceApplicationErrorStatusFragment.Companion.PageContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Function1.this, action);
                                return PageContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default2, style, null, null, null, false, false, (Function0) rememberedValue, composer2, 0, 248);
                    composer2 = composer;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Function1 function1, Action action) {
            function1.invoke(action);
            return Unit.INSTANCE;
        }
    }
}
