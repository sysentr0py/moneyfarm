package com.moneyfarm.sections.instrument.trading.recurring;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.StatusIcon;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.TradingRouting;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleScreenState;
import com.moneyfarm.utils.InstantExtKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebVideoEvent;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentTradingRecurringScheduleFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "args", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "Companion", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingRecurringScheduleFragment extends TradingAbsNavigationFlowFragment {

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public InstrumentTradingRecurringScheduleFragment() {
        final InstrumentTradingRecurringScheduleFragment instrumentTradingRecurringScheduleFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentTradingRecurringScheduleViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentTradingRecurringScheduleViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentTradingRecurringScheduleViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentTradingRecurringScheduleFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
    }

    private final InstrumentTradingRecurringScheduleViewModel getViewModel() {
        return (InstrumentTradingRecurringScheduleViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final InstrumentTradingRecurringScheduleFragmentArgs getArgs() {
        return (InstrumentTradingRecurringScheduleFragmentArgs) this.args.getValue();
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-2063312805, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$7;
                onViewCreated$lambda$7 = InstrumentTradingRecurringScheduleFragment.onViewCreated$lambda$7(InstrumentTradingRecurringScheduleFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$7;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(final InstrumentTradingRecurringScheduleFragment instrumentTradingRecurringScheduleFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2889L778,61@2874L793:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2063312805, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.onViewCreated.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:61)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1022215465, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$7$lambda$6;
                    onViewCreated$lambda$7$lambda$6 = InstrumentTradingRecurringScheduleFragment.onViewCreated$lambda$7$lambda$6(InstrumentTradingRecurringScheduleFragment.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$7$lambda$6(final InstrumentTradingRecurringScheduleFragment instrumentTradingRecurringScheduleFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2923L730,62@2907L746:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1022215465, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:62)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-612810313, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$7$lambda$6$lambda$5;
                    onViewCreated$lambda$7$lambda$6$lambda$5 = InstrumentTradingRecurringScheduleFragment.onViewCreated$lambda$7$lambda$6$lambda$5(InstrumentTradingRecurringScheduleFragment.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5(final InstrumentTradingRecurringScheduleFragment instrumentTradingRecurringScheduleFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2982L29,66@3083L26,67@3153L326,74@3601L11,65@3033L602:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-612810313, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:63)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentTradingRecurringScheduleFragment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            Companion companion = INSTANCE;
            InstrumentTradingRecurringScheduleViewModel viewModel = instrumentTradingRecurringScheduleFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -500186095, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(viewModel);
            InstrumentTradingRecurringScheduleFragment$onViewCreated$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentTradingRecurringScheduleFragment$onViewCreated$1$1$1$1$1(viewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function1<? super Instant, Unit> function1 = (Function1) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -500183555, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentTradingRecurringScheduleFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = InstrumentTradingRecurringScheduleFragment.onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(InstrumentTradingRecurringScheduleFragment.this);
                        return onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.Content(function1, (Function0) rememberedValue2, onViewCreated$lambda$7$lambda$6$lambda$5$lambda$1(collectAsStateWithLifecycle), WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6)), composer, 24576, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(InstrumentTradingRecurringScheduleFragment instrumentTradingRecurringScheduleFragment) {
        instrumentTradingRecurringScheduleFragment.getParentViewModel().setRecurringOrderDayOfMonth(instrumentTradingRecurringScheduleFragment.getViewModel().getUiStateFlow().getValue().getSelectedDate().atOffset(ZoneOffset.UTC).getDayOfMonth());
        InstrumentTradingRecurringScheduleFragment instrumentTradingRecurringScheduleFragment2 = instrumentTradingRecurringScheduleFragment;
        PortfolioTypeEntity portfolioType = instrumentTradingRecurringScheduleFragment.getArgs().getPortfolioType();
        Intrinsics.checkNotNullExpressionValue(portfolioType, "getPortfolioType(...)");
        NavigationFlow.goToRoute$default(instrumentTradingRecurringScheduleFragment2, new TradingRouting.Review(portfolioType, true), null, 2, null);
        return Unit.INSTANCE;
    }

    /* compiled from: InstrumentTradingRecurringScheduleFragment.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010JA\u0010\u0011\u001a\u00020\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleFragment$Companion;", "", "<init>", "()V", "DateOption", "", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "option", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState$DateOption;", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/core/strings/SmithersContext;Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState$DateOption;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Content", "onDateSelected", "Lkotlin/Function1;", "Ljava/time/Instant;", "onConfirmOption", "uiState", "Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/instrument/trading/recurring/InstrumentTradingRecurringScheduleScreenState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$9(Companion companion, Function1 function1, Function0 function0, InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState, Modifier modifier, int i, int i2, Composer composer, int i3) {
            companion.Content(function1, function0, instrumentTradingRecurringScheduleScreenState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit DateOption$lambda$0(Companion companion, SmithersContext smithersContext, InstrumentTradingRecurringScheduleScreenState.DateOption dateOption, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
            companion.DateOption(smithersContext, dateOption, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void DateOption(final SmithersContext smithersContext, InstrumentTradingRecurringScheduleScreenState.DateOption dateOption, final boolean z, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
            int i3;
            InstrumentTradingRecurringScheduleScreenState.DateOption dateOption2;
            Modifier modifier2;
            Composer composer2;
            ScopeUpdateScope endRestartGroup;
            Composer startRestartGroup = composer.startRestartGroup(661212221);
            ComposerKt.sourceInformation(startRestartGroup, "C(DateOption)N(sm,option,selected,onClick,modifier)85@3932L509:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
            if ((i & 6) == 0) {
                i3 = ((i & 8) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 48) == 0) {
                dateOption2 = dateOption;
                i3 |= startRestartGroup.changedInstance(dateOption2) ? 32 : 16;
            } else {
                dateOption2 = dateOption;
            }
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(z) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
            }
            int i4 = i2 & 16;
            if (i4 != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
                if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                } else {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(661212221, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.Companion.DateOption (InstrumentTradingRecurringScheduleFragment.kt:85)");
                    }
                    composer2 = startRestartGroup;
                    StepChoiceKt.StepChoice(modifier2, null, smithersContext.mo10998smithersCeaDx_A(dateOption2.m19792getTitleKeyJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(dateOption2.m19791getDescriptionKeyJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, MfStringUtils.INSTANCE.formatDateMedium(InstantExtKt.toDateWithDefaultTimeZone(dateOption2.getNextOrderDate())))), null, new StatusIcon.Radio(z), null, function0, composer2, ((i3 >> 12) & 14) | (StatusIcon.Radio.$stable << 15) | ((i3 << 12) & 29360128), 82);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                final Modifier modifier3 = modifier2;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    final InstrumentTradingRecurringScheduleScreenState.DateOption dateOption3 = dateOption2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DateOption$lambda$0;
                            DateOption$lambda$0 = InstrumentTradingRecurringScheduleFragment.Companion.DateOption$lambda$0(InstrumentTradingRecurringScheduleFragment.Companion.this, smithersContext, dateOption3, z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return DateOption$lambda$0;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
            }
            final Modifier modifier32 = modifier2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void Content(final Function1<? super Instant, Unit> onDateSelected, final Function0<Unit> onConfirmOption, final InstrumentTradingRecurringScheduleScreenState uiState, Modifier modifier, Composer composer, final int i, final int i2) {
            int i3;
            Modifier modifier2;
            Composer composer2;
            ScopeUpdateScope endRestartGroup;
            Intrinsics.checkNotNullParameter(onDateSelected, "onDateSelected");
            Intrinsics.checkNotNullParameter(onConfirmOption, "onConfirmOption");
            Intrinsics.checkNotNullParameter(uiState, "uiState");
            Composer startRestartGroup = composer.startRestartGroup(-35393086);
            ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(onDateSelected,onConfirmOption,uiState,modifier)102@4698L7,106@4793L302,114@5110L2505,104@4719L2896:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
            if ((i & 6) == 0) {
                i3 = (startRestartGroup.changedInstance(onDateSelected) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 48) == 0) {
                i3 |= startRestartGroup.changedInstance(onConfirmOption) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(uiState) ? 256 : 128;
            }
            int i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
                if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                } else {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-35393086, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.Companion.Content (InstrumentTradingRecurringScheduleFragment.kt:101)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final SmithersContext smithersContext = (SmithersContext) consume;
                    composer2 = startRestartGroup;
                    MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, modifier2, null, ComposableLambdaKt.rememberComposableLambda(-1906550271, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content$lambda$2;
                            Content$lambda$2 = InstrumentTradingRecurringScheduleFragment.Companion.Content$lambda$2(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                            return Content$lambda$2;
                        }
                    }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1782631686, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Content$lambda$8;
                            Content$lambda$8 = InstrumentTradingRecurringScheduleFragment.Companion.Content$lambda$8(SmithersContext.this, uiState, onDateSelected, onConfirmOption, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Content$lambda$8;
                        }
                    }, startRestartGroup, 54), composer2, ((i3 >> 6) & b.p) | 3072, 100663296, 262133);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                final Modifier modifier3 = modifier2;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content$lambda$9;
                            Content$lambda$9 = InstrumentTradingRecurringScheduleFragment.Companion.Content$lambda$9(InstrumentTradingRecurringScheduleFragment.Companion.this, onDateSelected, onConfirmOption, uiState, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Content$lambda$9;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
            }
            final Modifier modifier32 = modifier2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$2(final SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C108@4858L83,107@4815L262:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1906550271, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.Companion.Content.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:107)");
                }
                MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1523906552, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$2$lambda$1;
                        Content$lambda$2$lambda$1 = InstrumentTradingRecurringScheduleFragment.Companion.Content$lambda$2$lambda$1(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$2$lambda$1;
                    }
                }, composer, 54), null, null, false, ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.INSTANCE.getLambda$157641076$app_playStoreRelease(), null, null, composer, 24582, b.n);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$2$lambda$1(SmithersContext smithersContext, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C108@4860L79:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1523906552, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.Companion.Content.<anonymous>.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:108)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15507getPortfolioAssetsInstrumentTradingScheduleTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$8(final SmithersContext smithersContext, final InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState, final Function1 function1, Function0 function0, PaddingValues padding, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "CN(padding)115@5139L2462:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(padding) ? 4 : 2);
            } else {
                i2 = i;
            }
            if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1782631686, i2, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment.Companion.Content.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:115)");
                }
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(PaddingKt.padding(Modifier.INSTANCE, padding), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
                ComposerKt.sourceInformationMarkerStart(composer, -1638133028, "C125@5613L6,126@5687L10,120@5320L402,133@6038L6,134@6116L10,128@5743L411,138@6295L392,136@6175L512,148@6708L27,156@7139L6,157@7215L10,149@6756L499,159@7276L307:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15502getPortfolioAssetsInstrumentTradingScheduleHeaderTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15501xd9fd79c7(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, -52813672, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(instrumentTradingRecurringScheduleScreenState) | composer.changedInstance(smithersContext) | composer.changed(function1);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Content$lambda$8$lambda$7$lambda$6$lambda$5;
                            Content$lambda$8$lambda$7$lambda$6$lambda$5 = InstrumentTradingRecurringScheduleFragment.Companion.Content$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentTradingRecurringScheduleScreenState.this, smithersContext, function1, (LazyListScope) obj);
                            return Content$lambda$8$lambda$7$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 0, 495);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15500getPortfolioAssetsInstrumentTradingScheduleFooterJxLJQgU(), new MfSParam[0]), columnScopeInstance.align(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), Alignment.INSTANCE.getCenterHorizontally()), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65528);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15499getPortfolioAssetsInstrumentTradingScheduleCtaTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, function0, composer, 48, 252);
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
        public static final Unit Content$lambda$8$lambda$7$lambda$6$lambda$5(final InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState, final SmithersContext smithersContext, final Function1 function1, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final List<InstrumentTradingRecurringScheduleScreenState.DateOption> dateOptions = instrumentTradingRecurringScheduleScreenState.getDateOptions();
            final InstrumentTradingRecurringScheduleFragment$Companion$Content$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$1 instrumentTradingRecurringScheduleFragment$Companion$Content$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$Content$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(InstrumentTradingRecurringScheduleScreenState.DateOption dateOption) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((InstrumentTradingRecurringScheduleScreenState.DateOption) obj);
                }
            };
            LazyColumn.items(dateOptions.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$Content$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return Function1.this.invoke(dateOptions.get(i));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$Content$lambda$8$lambda$7$lambda$6$lambda$5$$inlined$items$default$4
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    final InstrumentTradingRecurringScheduleScreenState.DateOption dateOption = (InstrumentTradingRecurringScheduleScreenState.DateOption) dateOptions.get(i);
                    composer.startReplaceGroup(-1363345852);
                    ComposerKt.sourceInformation(composer, "CN(it)*144@6573L36,140@6378L261:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
                    InstrumentTradingRecurringScheduleFragment.Companion companion = InstrumentTradingRecurringScheduleFragment.INSTANCE;
                    SmithersContext smithersContext2 = smithersContext;
                    boolean areEqual = Intrinsics.areEqual(dateOption.getNextOrderDate(), instrumentTradingRecurringScheduleScreenState.getSelectedDate());
                    ComposerKt.sourceInformationMarkerStart(composer, 1618595102, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
                    boolean changed = composer.changed(function1) | composer.changedInstance(dateOption);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        final Function1 function12 = function1;
                        rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment$Companion$Content$2$1$1$1$1$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function12.invoke(dateOption.getNextOrderDate());
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    companion.DateOption(smithersContext2, dateOption, areEqual, (Function0) rememberedValue, null, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }
    }

    private static final InstrumentTradingRecurringScheduleScreenState onViewCreated$lambda$7$lambda$6$lambda$5$lambda$1(State<InstrumentTradingRecurringScheduleScreenState> state) {
        return state.getValue();
    }
}
