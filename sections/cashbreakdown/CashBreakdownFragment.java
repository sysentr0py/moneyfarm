package com.moneyfarm.sections.cashbreakdown;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.PrivateModeKt;
import com.moneyfarm.ds.composables.TradingBreakdownSheetKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: CashBreakdownFragment.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "onCreateDialog", "Landroid/app/Dialog;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CashBreakdownFragment extends MfBottomSheetFragment {
    private static final String UI_MODEL_KEY = "ui_model";

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public CashBreakdownFragment() {
        final CashBreakdownFragment cashBreakdownFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = cashBreakdownFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        final CashBreakdownUIModel cashBreakdownUIModel = arguments != null ? (CashBreakdownUIModel) ((Parcelable) BundleCompat.getParcelable(arguments, UI_MODEL_KEY, CashBreakdownUIModel.class)) : null;
        if (cashBreakdownUIModel == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(560826770, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$8;
                onViewCreated$lambda$8 = CashBreakdownFragment.onViewCreated$lambda$8(CashBreakdownUIModel.this, this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$8;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8(final CashBreakdownUIModel cashBreakdownUIModel, final CashBreakdownFragment cashBreakdownFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C52@2271L564,52@2256L579:CashBreakdownFragment.kt#bue53n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(560826770, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.onViewCreated.<anonymous> (CashBreakdownFragment.kt:52)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1229013910, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$8$lambda$7;
                    onViewCreated$lambda$8$lambda$7 = CashBreakdownFragment.onViewCreated$lambda$8$lambda$7(CashBreakdownUIModel.this, cashBreakdownFragment, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7(final CashBreakdownUIModel cashBreakdownUIModel, final CashBreakdownFragment cashBreakdownFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2305L516,53@2289L532:CashBreakdownFragment.kt#bue53n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1229013910, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.onViewCreated.<anonymous>.<anonymous> (CashBreakdownFragment.kt:53)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1703395510, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$8$lambda$7$lambda$6;
                    onViewCreated$lambda$8$lambda$7$lambda$6 = CashBreakdownFragment.onViewCreated$lambda$8$lambda$7$lambda$6(CashBreakdownUIModel.this, cashBreakdownFragment, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7$lambda$6(final CashBreakdownUIModel cashBreakdownUIModel, final CashBreakdownFragment cashBreakdownFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2415L9,57@2468L140,60@2644L137,54@2327L476:CashBreakdownFragment.kt#bue53n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1703395510, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:54)");
            }
            Companion companion = INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 580548863, "CC(remember):CashBreakdownFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(cashBreakdownFragment);
            CashBreakdownFragment$onViewCreated$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new CashBreakdownFragment$onViewCreated$1$1$1$1$1(cashBreakdownFragment);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0<Unit> function0 = (Function0) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 580550690, "CC(remember):CashBreakdownFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(cashBreakdownFragment) | composer.changedInstance(cashBreakdownUIModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2;
                        onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2 = CashBreakdownFragment.onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(CashBreakdownFragment.this, cashBreakdownUIModel);
                        return onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0<Unit> function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 580556319, "CC(remember):CashBreakdownFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(cashBreakdownFragment) | composer.changedInstance(cashBreakdownUIModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                        onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4 = CashBreakdownFragment.onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(CashBreakdownFragment.this, cashBreakdownUIModel);
                        return onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.Content(cashBreakdownUIModel, function0, function02, (Function0) rememberedValue3, composer, 24576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(CashBreakdownFragment cashBreakdownFragment, CashBreakdownUIModel cashBreakdownUIModel) {
        AppRouter.navigateTo$default(cashBreakdownFragment.getAppRouter(), cashBreakdownFragment.getContext(), new AppRoute.RouteToTransferOutMoney(cashBreakdownUIModel.getPortfolioId()), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(CashBreakdownFragment cashBreakdownFragment, CashBreakdownUIModel cashBreakdownUIModel) {
        AppRouter.navigateTo$default(cashBreakdownFragment.getAppRouter(), cashBreakdownFragment.getContext(), new AppRoute.RouteToAddMoneyTopUp(cashBreakdownUIModel.getPortfolioId(), null, null, null, null, null, 62, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            isNotAttached.disableCollapsedState(bottomSheetDialog);
        }
        return onCreateDialog;
    }

    /* compiled from: CashBreakdownFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ?\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownFragment$Companion;", "", "<init>", "()V", "UI_MODEL_KEY", "", "newInstance", "Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownFragment;", "uiModel", "Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownUIModel;", "Content", "", "onDismiss", "Lkotlin/Function0;", "onDisinvestCash", "onTopUp", "(Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownUIModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: CashBreakdownFragment.kt */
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

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$21(Companion companion, CashBreakdownUIModel cashBreakdownUIModel, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
            companion.Content(cashBreakdownUIModel, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final CashBreakdownFragment newInstance(CashBreakdownUIModel uiModel) {
            Intrinsics.checkNotNullParameter(uiModel, "uiModel");
            CashBreakdownFragment cashBreakdownFragment = new CashBreakdownFragment();
            cashBreakdownFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(CashBreakdownFragment.UI_MODEL_KEY, uiModel)));
            return cashBreakdownFragment;
        }

        public final void Content(final CashBreakdownUIModel uiModel, final Function0<Unit> onDismiss, final Function0<Unit> onDisinvestCash, final Function0<Unit> onTopUp, Composer composer, final int i) {
            int i2;
            Intrinsics.checkNotNullParameter(uiModel, "uiModel");
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            Intrinsics.checkNotNullParameter(onDisinvestCash, "onDisinvestCash");
            Intrinsics.checkNotNullParameter(onTopUp, "onTopUp");
            Composer startRestartGroup = composer.startRestartGroup(1594083031);
            ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(uiModel,onDismiss,onDisinvestCash,onTopUp)84@3477L7,85@3524L7,86@3579L13,89@3659L208,95@3905L140,114@4776L2699,173@7503L604,88@3606L4515:CashBreakdownFragment.kt#bue53n");
            if ((i & 6) == 0) {
                i2 = (startRestartGroup.changedInstance(uiModel) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= startRestartGroup.changedInstance(onDismiss) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= startRestartGroup.changedInstance(onDisinvestCash) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= startRestartGroup.changedInstance(onTopUp) ? 2048 : 1024;
            }
            if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1594083031, i2, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content (CashBreakdownFragment.kt:83)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume2;
                ComposableLambda composableLambda = null;
                final Modifier m12114privateModehXAe_Q4 = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, null, startRestartGroup, 6, 1);
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1947653309, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$1;
                        Content$lambda$1 = CashBreakdownFragment.Companion.Content$lambda$1(CashBreakdownUIModel.this, m12114privateModehXAe_Q4, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$1;
                    }
                }, startRestartGroup, 54);
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(264762628, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$2;
                        Content$lambda$2 = CashBreakdownFragment.Companion.Content$lambda$2(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$2;
                    }
                }, startRestartGroup, 54);
                final PlatformEntity platform = uiModel.getPlatform();
                if (platform == null) {
                    startRestartGroup.startReplaceGroup(-124947133);
                } else {
                    startRestartGroup.startReplaceGroup(-124947132);
                    ComposerKt.sourceInformation(startRestartGroup, "*102@4159L571");
                    composableLambda = ComposableLambdaKt.rememberComposableLambda(-106366793, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content$lambda$4$lambda$3;
                            Content$lambda$4$lambda$3 = CashBreakdownFragment.Companion.Content$lambda$4$lambda$3(PlatformEntity.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Content$lambda$4$lambda$3;
                        }
                    }, startRestartGroup, 54);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1389481214, "CC(remember):CashBreakdownFragment.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changedInstance(uiModel) | startRestartGroup.changed(m12114privateModehXAe_Q4) | startRestartGroup.changedInstance(context);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Content$lambda$19$lambda$18;
                            Content$lambda$19$lambda$18 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18(context, smithersContext, uiModel, m12114privateModehXAe_Q4, (LazyListScope) obj);
                            return Content$lambda$19$lambda$18;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TradingBreakdownSheetKt.TradingBreakdownSheet(rememberComposableLambda, rememberComposableLambda2, onDismiss, null, composableLambda, (Function1) rememberedValue, ComposableLambdaKt.rememberComposableLambda(1240844145, true, new Function3() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit Content$lambda$20;
                        Content$lambda$20 = CashBreakdownFragment.Companion.Content$lambda$20(SmithersContext.this, onDisinvestCash, onTopUp, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return Content$lambda$20;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i2 << 3) & 896) | 1572918, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$21;
                        Content$lambda$21 = CashBreakdownFragment.Companion.Content$lambda$21(CashBreakdownFragment.Companion.this, uiModel, onDismiss, onDisinvestCash, onTopUp, i, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$21;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$1(CashBreakdownUIModel cashBreakdownUIModel, Modifier modifier, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C90@3681L168:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1947653309, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous> (CashBreakdownFragment.kt:90)");
                }
                TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, cashBreakdownUIModel.getAvailableToInvest(), false, null, 6, null), modifier, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$2(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C96@3927L100:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(264762628, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous> (CashBreakdownFragment.kt:96)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13110getCashAvailableJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$4$lambda$3(PlatformEntity platformEntity, Composer composer, int i) {
            HugeIcons icon;
            ComposerKt.sourceInformation(composer, "C109@4547L6,110@4644L6,103@4185L523:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-106366793, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous> (CashBreakdownFragment.kt:103)");
                }
                int i2 = WhenMappings.$EnumSwitchMapping$0[platformEntity.ordinal()];
                if (i2 == 1) {
                    icon = HugeIcons.INSTANCE.getIcon("euro-square");
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    icon = HugeIcons.INSTANCE.getIcon("pound-square");
                }
                UniconKt.m12228UniconWithRoundBGlqbfp2Q(icon, null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 212);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18(final Context context, final SmithersContext smithersContext, final CashBreakdownUIModel cashBreakdownUIModel, final Modifier modifier, LazyListScope TradingBreakdownSheet) {
            Intrinsics.checkNotNullParameter(TradingBreakdownSheet, "$this$TradingBreakdownSheet");
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(1552321501, true, new Function3() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$19$lambda$18$lambda$9;
                    Content$lambda$19$lambda$18$lambda$9 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$9(context, smithersContext, cashBreakdownUIModel, modifier, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$19$lambda$18$lambda$9;
                }
            }), 3, null);
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(-1503233388, true, new Function3() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$19$lambda$18$lambda$14;
                    Content$lambda$19$lambda$18$lambda$14 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$14(context, smithersContext, cashBreakdownUIModel, modifier, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$19$lambda$18$lambda$14;
                }
            }), 3, null);
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(-1425112299, true, new Function3() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$19$lambda$18$lambda$17;
                    Content$lambda$19$lambda$18$lambda$17 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$17(SmithersContext.this, cashBreakdownUIModel, modifier, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$19$lambda$18$lambda$17;
                }
            }), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$9(final Context context, final SmithersContext smithersContext, final CashBreakdownUIModel cashBreakdownUIModel, final Modifier modifier, LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation(composer, "C117@4888L110,120@5036L259,126@5335L405,116@4829L979:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1552321501, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:116)");
                }
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(979105572, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$19$lambda$18$lambda$9$lambda$5;
                        Content$lambda$19$lambda$18$lambda$9$lambda$5 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$9$lambda$5(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$19$lambda$18$lambda$9$lambda$5;
                    }
                }, composer, 54);
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(59327619, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$19$lambda$18$lambda$9$lambda$6;
                        Content$lambda$19$lambda$18$lambda$9$lambda$6 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$9$lambda$6(CashBreakdownUIModel.this, modifier, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$19$lambda$18$lambda$9$lambda$6;
                    }
                }, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, 1427328178, "CC(remember):CashBreakdownFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Content$lambda$19$lambda$18$lambda$9$lambda$8$lambda$7;
                            Content$lambda$19$lambda$18$lambda$9$lambda$8$lambda$7 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$9$lambda$8$lambda$7(context, smithersContext);
                            return Content$lambda$19$lambda$18$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, (Function0) rememberedValue, true, false, null, null, composer, 24630, 228);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$9$lambda$5(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C118@4922L46:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(979105572, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:118)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13114getCashReservedJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$9$lambda$6(CashBreakdownUIModel cashBreakdownUIModel, Modifier modifier, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C121@5070L195:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(59327619, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:121)");
                }
                TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, cashBreakdownUIModel.getReserved(), false, null, 6, null), modifier, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$9$lambda$8$lambda$7(Context context, SmithersContext smithersContext) {
            TradingPageCommonUI.showListEntryInfoSheet$default(TradingPageCommonUI.INSTANCE, context, smithersContext, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13116getCashReservedInfoTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13115getCashReservedInfoDescriptionJxLJQgU(), new MfSParam[0]), null, 16, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$14(final Context context, final SmithersContext smithersContext, final CashBreakdownUIModel cashBreakdownUIModel, final Modifier modifier, LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation(composer, "C139@5941L111,142@6090L260,148@6390L407,138@5882L941:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1503233388, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:138)");
                }
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1687040027, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$19$lambda$18$lambda$14$lambda$10;
                        Content$lambda$19$lambda$18$lambda$14$lambda$10 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$14$lambda$10(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$19$lambda$18$lambda$14$lambda$10;
                    }
                }, composer, 54);
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1751277126, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$19$lambda$18$lambda$14$lambda$11;
                        Content$lambda$19$lambda$18$lambda$14$lambda$11 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$14$lambda$11(CashBreakdownUIModel.this, modifier, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$19$lambda$18$lambda$14$lambda$11;
                    }
                }, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1498256917, "CC(remember):CashBreakdownFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Content$lambda$19$lambda$18$lambda$14$lambda$13$lambda$12;
                            Content$lambda$19$lambda$18$lambda$14$lambda$13$lambda$12 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$14$lambda$13$lambda$12(context, smithersContext);
                            return Content$lambda$19$lambda$18$lambda$14$lambda$13$lambda$12;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, (Function0) rememberedValue, false, false, null, null, composer, 54, 244);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$14$lambda$10(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C140@5975L47:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1687040027, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:140)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13119getCashUnsettledJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$14$lambda$11(CashBreakdownUIModel cashBreakdownUIModel, Modifier modifier, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C143@6124L196:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1751277126, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:143)");
                }
                TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, cashBreakdownUIModel.getUnsettled(), false, null, 6, null), modifier, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$14$lambda$13$lambda$12(Context context, SmithersContext smithersContext) {
            TradingPageCommonUI.showListEntryInfoSheet$default(TradingPageCommonUI.INSTANCE, context, smithersContext, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13121getCashUnsettledInfoTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13120getCashUnsettledInfoDescriptionJxLJQgU(), new MfSParam[0]), null, 16, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$17(final SmithersContext smithersContext, final CashBreakdownUIModel cashBreakdownUIModel, final Modifier modifier, LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation(composer, "C160@6956L107,163@7101L263,159@6897L538:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1425112299, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:159)");
                }
                TradingBreakdownSliceKt.TradingBreakdownSlice(ComposableLambdaKt.rememberComposableLambda(1765161116, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$19$lambda$18$lambda$17$lambda$15;
                        Content$lambda$19$lambda$18$lambda$17$lambda$15 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$17$lambda$15(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$19$lambda$18$lambda$17$lambda$15;
                    }
                }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-1673156037, true, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment$Companion$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$19$lambda$18$lambda$17$lambda$16;
                        Content$lambda$19$lambda$18$lambda$17$lambda$16 = CashBreakdownFragment.Companion.Content$lambda$19$lambda$18$lambda$17$lambda$16(CashBreakdownUIModel.this, modifier, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$19$lambda$18$lambda$17$lambda$16;
                    }
                }, composer, 54), null, null, false, true, null, null, composer, 196662, 220);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$17$lambda$15(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C161@6990L43:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1765161116, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:161)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13118getCashTotalJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$19$lambda$18$lambda$17$lambda$16(CashBreakdownUIModel cashBreakdownUIModel, Modifier modifier, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C164@7135L199:CashBreakdownFragment.kt#bue53n");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1673156037, i, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CashBreakdownFragment.kt:164)");
                }
                TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, cashBreakdownUIModel.getWithdrawable(), false, null, 6, null), modifier, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$20(SmithersContext smithersContext, Function0 function0, Function0 function02, RowScope TradingBreakdownSheet, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(TradingBreakdownSheet, "$this$TradingBreakdownSheet");
            ComposerKt.sourceInformation(composer, "C174@7525L324,180@7870L219:CashBreakdownFragment.kt#bue53n");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(TradingBreakdownSheet) ? 4 : 2);
            } else {
                i2 = i;
            }
            if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1240844145, i2, -1, "com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment.Companion.Content.<anonymous> (CashBreakdownFragment.kt:174)");
                }
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15485x51525799(), new MfSParam[0]), RowScope.weight$default(TradingBreakdownSheet, Modifier.INSTANCE, 1.0f, false, 2, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13109getCashAddfundsButtonJxLJQgU(), new MfSParam[0]), RowScope.weight$default(TradingBreakdownSheet, Modifier.INSTANCE, 1.0f, false, 2, null), null, null, null, null, false, false, function02, composer, 0, 252);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }
    }
}
