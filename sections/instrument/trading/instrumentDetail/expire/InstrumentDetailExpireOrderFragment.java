package com.moneyfarm.sections.instrument.trading.instrumentDetail.expire;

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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormRadioItemSelectionDetailed;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Date;
import java.util.UUID;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentDetailExpireOrderFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016JN\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00130\u001dH\u0003¢\u0006\u0002\u0010\"JA\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00130\u001d2\b\b\u0002\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*H\u0003¢\u0006\u0002\u0010+J=\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\b\b\u0002\u0010'\u001a\u00020(H\u0003¢\u0006\u0002\u00102R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u00063²\u0006\n\u00104\u001a\u000205X\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u0084\u0002²\u0006\f\u00106\u001a\u0004\u0018\u00010\u001eX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Content", "pageTitle", "", "onDismiss", "Lkotlin/Function0;", "orderExpire", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/trading/model/OrderExpiryConfigModel;", "Lkotlin/ParameterName;", "name", "order", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DatePicker", "selectedDate", "Ljava/util/Date;", "onDateSelected", "modifier", "Landroidx/compose/ui/Modifier;", "constraints", "Lcom/google/android/material/datepicker/CalendarConstraints;", "(Ljava/util/Date;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lcom/google/android/material/datepicker/CalendarConstraints;Landroidx/compose/runtime/Composer;II)V", "Option", "label", "description", "selected", "", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "selectedExpiryType", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/expire/InstrumentDetailExpireOrderViewModel$ExpiryType;", "expiryConfig"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailExpireOrderFragment extends TradingAbsNavigationFlowFragment {
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$27(InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, String str, InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        instrumentDetailExpireOrderFragment.Content(str, instrumentDetailExpireOrderViewModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DatePicker$lambda$40(InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, Date date, Function1 function1, Modifier modifier, CalendarConstraints calendarConstraints, int i, int i2, Composer composer, int i3) {
        instrumentDetailExpireOrderFragment.DatePicker(date, function1, modifier, calendarConstraints, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Option$lambda$48(InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, String str, String str2, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        instrumentDetailExpireOrderFragment.Option(str, str2, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public InstrumentDetailExpireOrderFragment() {
        final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = InstrumentDetailExpireOrderFragment.viewModel_delegate$lambda$0(InstrumentDetailExpireOrderFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentDetailExpireOrderViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentDetailExpireOrderViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentDetailExpireOrderViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    private final InstrumentDetailExpireOrderViewModel getViewModel() {
        return (InstrumentDetailExpireOrderViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment) {
        final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment2 = instrumentDetailExpireOrderFragment;
        return ParametersHolderKt.parametersOf(new NavArgsLazy(Reflection.getOrCreateKotlinClass(InstrumentDetailExpireOrderFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$viewModel_delegate$lambda$0$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        }).getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-539704941, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$7;
                onViewCreated$lambda$7 = InstrumentDetailExpireOrderFragment.onViewCreated$lambda$7(InstrumentDetailExpireOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$7;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7(final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2860L410,63@2845L425:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-539704941, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.onViewCreated.<anonymous> (InstrumentDetailExpireOrderFragment.kt:63)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(501392399, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$7$lambda$6;
                    onViewCreated$lambda$7$lambda$6 = InstrumentDetailExpireOrderFragment.onViewCreated$lambda$7$lambda$6(InstrumentDetailExpireOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$7$lambda$6(final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2894L362,64@2878L378:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(501392399, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentDetailExpireOrderFragment.kt:64)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(910797551, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$7$lambda$6$lambda$5;
                    onViewCreated$lambda$7$lambda$6$lambda$5 = InstrumentDetailExpireOrderFragment.onViewCreated$lambda$7$lambda$6$lambda$5(InstrumentDetailExpireOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5(final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@3076L8,69@3124L92,65@2916L322:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(910797551, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailExpireOrderFragment.kt:65)");
            }
            String pageTitle = instrumentDetailExpireOrderFragment.getParentViewModel().getPageTitle();
            InstrumentDetailExpireOrderViewModel viewModel = instrumentDetailExpireOrderFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -896876041, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailExpireOrderFragment);
            InstrumentDetailExpireOrderFragment$onViewCreated$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentDetailExpireOrderFragment$onViewCreated$1$1$1$1$1(instrumentDetailExpireOrderFragment);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0<Unit> function0 = (Function0) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -896874421, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentDetailExpireOrderFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = InstrumentDetailExpireOrderFragment.onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(InstrumentDetailExpireOrderFragment.this, (OrderExpiryConfigModel) obj);
                        return onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            instrumentDetailExpireOrderFragment.Content(pageTitle, viewModel, function0, (Function1) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, OrderExpiryConfigModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentDetailExpireOrderFragment.getParentViewModel().saveExpiryConfig(it);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment, com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioInstrument;
    }

    private final void Content(final String str, final InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, final Function0<Unit> function0, final Function1<? super OrderExpiryConfigModel, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-2069967702);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(pageTitle,viewModel,onDismiss,orderExpire)82@3596L182,90@3785L3429,81@3569L3645:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(instrumentDetailExpireOrderViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(this) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2069967702, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content (InstrumentDetailExpireOrderFragment.kt:81)");
            }
            composer2 = startRestartGroup;
            ScaffoldKt.m2509Scaffold27mzLpw(null, null, ComposableLambdaKt.rememberComposableLambda(344533189, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$9;
                    Content$lambda$9 = InstrumentDetailExpireOrderFragment.Content$lambda$9(str, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$9;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-762585812, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$26;
                    Content$lambda$26 = InstrumentDetailExpireOrderFragment.Content$lambda$26(InstrumentDetailExpireOrderViewModel.this, this, function1, function0, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$26;
                }
            }, startRestartGroup, 54), composer2, 384, 12582912, 131067);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$27;
                    Content$lambda$27 = InstrumentDetailExpireOrderFragment.Content$lambda$27(InstrumentDetailExpireOrderFragment.this, str, instrumentDetailExpireOrderViewModel, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$9(final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3645L19,83@3610L158:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(344533189, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content.<anonymous> (InstrumentDetailExpireOrderFragment.kt:83)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(581736302, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$9$lambda$8;
                    Content$lambda$9$lambda$8 = InstrumentDetailExpireOrderFragment.Content$lambda$9$lambda$8(str, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$9$lambda$8;
                }
            }, composer, 54), null, null, false, ComposableSingletons$InstrumentDetailExpireOrderFragmentKt.INSTANCE.getLambda$856159346$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$9$lambda$8(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3647L15:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(581736302, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content.<anonymous>.<anonymous> (InstrumentDetailExpireOrderFragment.kt:84)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$26(final InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, final Function1 function1, final Function0 function0, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)91@3829L7,92@3904L29,94@3943L3265:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-762585812, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content.<anonymous> (InstrumentDetailExpireOrderFragment.kt:91)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailExpireOrderViewModel.getSelectedExpiryTypeFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.padding(Modifier.INSTANCE, padding), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1835703218, "C102@4312L6,103@4378L10,99@4095L310,109@4566L2073,105@4418L2221,150@6710L29,157@7058L140,151@6752L446:InstrumentDetailExpireOrderFragment.kt#llbfgc");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15308getPortfolioAssetsInstrumentTradingExpiryTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2019007791, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailExpireOrderViewModel) | composer.changedInstance(instrumentDetailExpireOrderFragment) | composer.changedInstance(smithersContext) | composer.changed(collectAsStateWithLifecycle);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Content$lambda$26$lambda$25$lambda$20$lambda$19;
                        Content$lambda$26$lambda$25$lambda$20$lambda$19 = InstrumentDetailExpireOrderFragment.Content$lambda$26$lambda$25$lambda$20$lambda$19(InstrumentDetailExpireOrderViewModel.this, instrumentDetailExpireOrderFragment, smithersContext, collectAsStateWithLifecycle, (LazyListScope) obj);
                        return Content$lambda$26$lambda$25$lambda$20$lambda$19;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(m1225paddingqDBjuR0$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            final State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailExpireOrderViewModel.getOrderExpiryConfigModelFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15304getPortfolioAssetsInstrumentTradingExpiryButtonJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 1, null);
            boolean z = Content$lambda$26$lambda$25$lambda$21(collectAsStateWithLifecycle2) != null;
            ComposerKt.sourceInformationMarkerStart(composer, 2019085602, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
            boolean changed = composer.changed(collectAsStateWithLifecycle2) | composer.changed(function1) | composer.changed(function0);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Content$lambda$26$lambda$25$lambda$24$lambda$23;
                        Content$lambda$26$lambda$25$lambda$24$lambda$23 = InstrumentDetailExpireOrderFragment.Content$lambda$26$lambda$25$lambda$24$lambda$23(Function0.this, collectAsStateWithLifecycle2, function1);
                        return Content$lambda$26$lambda$25$lambda$24$lambda$23;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, z, false, (Function0) rememberedValue2, composer, 0, 188);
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
    public static final Unit Content$lambda$26$lambda$25$lambda$20$lambda$19(final InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, final InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, final SmithersContext smithersContext, final State state, LazyListScope lazyListScope) {
        LazyListScope LazyColumn = lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        for (final InstrumentDetailExpireOrderViewModel.ExpiryType expiryType : instrumentDetailExpireOrderViewModel.getSupportedExpiryTypes()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1348103977, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13;
                    Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13 = InstrumentDetailExpireOrderFragment.Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13(InstrumentDetailExpireOrderFragment.this, smithersContext, expiryType, instrumentDetailExpireOrderViewModel, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13;
                }
            }), 3, null);
            LazyColumn = lazyListScope;
        }
        if (Content$lambda$26$lambda$10(state) == InstrumentDetailExpireOrderViewModel.ExpiryType.GoodTillDate) {
            LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(1797705414, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$15;
                    Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$15 = InstrumentDetailExpireOrderFragment.Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$15(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$15;
                }
            }), 3, null);
            LazyListScope.item$default(lazyListScope, null, null, ComposableLambdaKt.composableLambdaInstance(411452143, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18;
                    Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18 = InstrumentDetailExpireOrderFragment.Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18(InstrumentDetailExpireOrderViewModel.this, instrumentDetailExpireOrderFragment, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13(InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, SmithersContext smithersContext, final InstrumentDetailExpireOrderViewModel.ExpiryType expiryType, final InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C116@4923L31,112@4676L304:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1348103977, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailExpireOrderFragment.kt:112)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(expiryType.getLabelKey(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(expiryType.getDescriptionKey(), new MfSParam[0]);
            boolean z = Content$lambda$26$lambda$10(state) == expiryType;
            ComposerKt.sourceInformationMarkerStart(composer, 1552210262, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailExpireOrderViewModel) | composer.changed(expiryType.ordinal());
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13$lambda$12$lambda$11;
                        Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13$lambda$12$lambda$11 = InstrumentDetailExpireOrderFragment.Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13$lambda$12$lambda$11(InstrumentDetailExpireOrderViewModel.this, expiryType);
                        return Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            instrumentDetailExpireOrderFragment.Option(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, z, (Function0) rememberedValue, null, composer, 0, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$14$lambda$13$lambda$12$lambda$11(InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, InstrumentDetailExpireOrderViewModel.ExpiryType expiryType) {
        instrumentDetailExpireOrderViewModel.setExpireType(expiryType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$15(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C129@5616L6,130@5694L10,122@5178L558:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1797705414, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailExpireOrderFragment.kt:122)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15305x6c16802f(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18(InstrumentDetailExpireOrderViewModel instrumentDetailExpireOrderViewModel, InstrumentDetailExpireOrderFragment instrumentDetailExpireOrderFragment, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C134@5870L29,137@6038L39,135@5924L661:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(411452143, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailExpireOrderFragment.kt:134)");
            }
            Date Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18$lambda$16 = Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18$lambda$16(FlowExtKt.collectAsStateWithLifecycle(instrumentDetailExpireOrderViewModel.getExpirationForGoodTillDateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7));
            ComposerKt.sourceInformationMarkerStart(composer, 268526358, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentDetailExpireOrderViewModel);
            InstrumentDetailExpireOrderFragment$Content$2$1$1$1$3$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentDetailExpireOrderFragment$Content$2$1$1$1$3$1$1(instrumentDetailExpireOrderViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            instrumentDetailExpireOrderFragment.DatePicker(Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18$lambda$16, (Function1) ((KFunction) rememberedValue), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), new CalendarConstraints.Builder().setStart(instrumentDetailExpireOrderViewModel.getMinExpirationForGoodTillDate().getTime()).setValidator(DateValidatorPointForward.from(instrumentDetailExpireOrderViewModel.getMinExpirationForGoodTillDate().getTime())).build(), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$26$lambda$25$lambda$24$lambda$23(Function0 function0, State state, Function1 function1) {
        OrderExpiryConfigModel Content$lambda$26$lambda$25$lambda$21 = Content$lambda$26$lambda$25$lambda$21(state);
        if (Content$lambda$26$lambda$25$lambda$21 != null) {
            function1.invoke(Content$lambda$26$lambda$25$lambda$21);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void DatePicker(final Date date, final Function1<? super Date, Unit> function1, Modifier modifier, CalendarConstraints calendarConstraints, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super Date, Unit> function12;
        Modifier modifier2;
        int i4;
        CalendarConstraints calendarConstraints2;
        int i5;
        final Date date2;
        ScopeUpdateScope endRestartGroup;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1281234648);
        ComposerKt.sourceInformation(startRestartGroup, "C(DatePicker)N(selectedDate,onDateSelected,modifier,constraints)168@7418L7,169@7458L61,172@7563L7,188@8221L223,188@8157L287,197@8489L582,213@9127L93,196@8454L776:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(date) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function12 = function1;
            i3 |= startRestartGroup.changedInstance(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                calendarConstraints2 = calendarConstraints;
                i3 |= startRestartGroup.changedInstance(calendarConstraints2) ? 2048 : 1024;
                i5 = i3;
                if (!startRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
                    date2 = date;
                    startRestartGroup.skipToGroupEnd();
                } else {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        calendarConstraints2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1281234648, i5, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.DatePicker (InstrumentDetailExpireOrderFragment.kt:167)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final SmithersContext smithersContext = (SmithersContext) consume;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1389109547, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = UUID.randomUUID().toString();
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final String str = (String) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Intrinsics.checkNotNull(str);
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity((Context) consume2);
                    final FragmentManager supportFragmentManager = parentFragmentActivity != null ? parentFragmentActivity.getSupportFragmentManager() : null;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1389084969, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(supportFragmentManager) | startRestartGroup.changed(str);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                DisposableEffectResult DatePicker$lambda$35$lambda$34;
                                DatePicker$lambda$35$lambda$34 = InstrumentDetailExpireOrderFragment.DatePicker$lambda$35$lambda$34(FragmentManager.this, str, (DisposableEffectScope) obj);
                                return DatePicker$lambda$35$lambda$34;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    int i7 = i5 & b.p;
                    final FragmentManager fragmentManager = supportFragmentManager;
                    EffectsKt.DisposableEffect(fragmentManager, function12, date, (Function1) rememberedValue2, startRestartGroup, ((i5 << 6) & 896) | i7);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1389076034, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
                    boolean changedInstance2 = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changedInstance(fragmentManager) | startRestartGroup.changedInstance(date) | startRestartGroup.changedInstance(calendarConstraints2) | (i7 == 32) | startRestartGroup.changed(str);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        composer2 = startRestartGroup;
                        final CalendarConstraints calendarConstraints3 = calendarConstraints2;
                        Function1 function13 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                InstrumentDetailExpireOrderFragment$DatePicker$2$1$1 DatePicker$lambda$37$lambda$36;
                                DatePicker$lambda$37$lambda$36 = InstrumentDetailExpireOrderFragment.DatePicker$lambda$37$lambda$36(SmithersContext.this, fragmentManager, date, calendarConstraints3, str, function1, (Context) obj);
                                return DatePicker$lambda$37$lambda$36;
                            }
                        };
                        date2 = date;
                        composer2.updateRememberedValue(function13);
                        rememberedValue3 = function13;
                    } else {
                        composer2 = startRestartGroup;
                        date2 = date;
                    }
                    Function1 function14 = (Function1) rememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1389056107, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
                    boolean changedInstance3 = composer2.changedInstance(date2);
                    Object rememberedValue4 = composer2.rememberedValue();
                    if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit DatePicker$lambda$39$lambda$38;
                                DatePicker$lambda$39$lambda$38 = InstrumentDetailExpireOrderFragment.DatePicker$lambda$39$lambda$38(date2, (InstrumentDetailExpireOrderFragment$DatePicker$2$1$1) obj);
                                return DatePicker$lambda$39$lambda$38;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifier3 = modifier2;
                    startRestartGroup = composer2;
                    AndroidView_androidKt.AndroidView(function14, modifier3, (Function1) rememberedValue4, startRestartGroup, (i5 >> 3) & b.p, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                }
                final CalendarConstraints calendarConstraints4 = calendarConstraints2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final Modifier modifier4 = modifier2;
                    final Date date3 = date2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DatePicker$lambda$40;
                            DatePicker$lambda$40 = InstrumentDetailExpireOrderFragment.DatePicker$lambda$40(InstrumentDetailExpireOrderFragment.this, date3, function1, modifier4, calendarConstraints4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return DatePicker$lambda$40;
                        }
                    });
                    return;
                }
                return;
            }
            calendarConstraints2 = calendarConstraints;
            i5 = i3;
            if (!startRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            }
            final CalendarConstraints calendarConstraints42 = calendarConstraints2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        calendarConstraints2 = calendarConstraints;
        i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
        }
        final CalendarConstraints calendarConstraints422 = calendarConstraints2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DatePicker$showPicker(FragmentManager fragmentManager, Date date, CalendarConstraints calendarConstraints, String str, final Function1<? super Date, Unit> function1) {
        if (fragmentManager == null) {
            return null;
        }
        MaterialDatePicker<Long> build = MaterialDatePicker.Builder.datePicker().setTheme(R.style.MaterialDatePicker).setSelection(date != null ? Long.valueOf(date.getTime()) : null).setCalendarConstraints(calendarConstraints).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        final Function1 function12 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit DatePicker$showPicker$lambda$31$lambda$29;
                DatePicker$showPicker$lambda$31$lambda$29 = InstrumentDetailExpireOrderFragment.DatePicker$showPicker$lambda$31$lambda$29(Function1.this, (Long) obj);
                return DatePicker$showPicker$lambda$31$lambda$29;
            }
        };
        build.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda18
            @Override // com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener
            public final void onPositiveButtonClick(Object obj) {
                Function1.this.invoke(obj);
            }
        });
        build.show(fragmentManager, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DatePicker$showPicker$lambda$31$lambda$29(Function1 function1, Long l) {
        Intrinsics.checkNotNull(l);
        function1.invoke(new Date(l.longValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstrumentDetailExpireOrderFragment$DatePicker$2$1$1 DatePicker$lambda$37$lambda$36(SmithersContext smithersContext, FragmentManager fragmentManager, Date date, CalendarConstraints calendarConstraints, String str, Function1 function1, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new InstrumentDetailExpireOrderFragment$DatePicker$2$1$1(smithersContext, it, fragmentManager, date, calendarConstraints, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DatePicker$lambda$39$lambda$38(Date date, InstrumentDetailExpireOrderFragment$DatePicker$2$1$1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(date != null ? MfStringUtils.INSTANCE.formatDateShort(date) : null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void Option(final String str, final String str2, final boolean z, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1163266342);
        ComposerKt.sourceInformation(startRestartGroup, "C(Option)N(label,description,selected,onClick,modifier)221@9423L169,228@9640L211,220@9392L465:InstrumentDetailExpireOrderFragment.kt#llbfgc");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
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
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1163266342, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment.Option (InstrumentDetailExpireOrderFragment.kt:220)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1207451741, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            CellFormRadioItemSelectionDetailed Option$lambda$43$lambda$42;
                            Option$lambda$43$lambda$42 = InstrumentDetailExpireOrderFragment.Option$lambda$43$lambda$42((Context) obj);
                            return Option$lambda$43$lambda$42;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1207444755, "CC(remember):InstrumentDetailExpireOrderFragment.kt#9igjgp");
                boolean z2 = ((i3 & 14) == 4) | ((i3 & b.p) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Option$lambda$47$lambda$46;
                            Option$lambda$47$lambda$46 = InstrumentDetailExpireOrderFragment.Option$lambda$47$lambda$46(str, str2, z, function0, (CellFormRadioItemSelectionDetailed) obj);
                            return Option$lambda$47$lambda$46;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier modifier4 = companion;
                AndroidView_androidKt.AndroidView(function1, modifier4, (Function1) rememberedValue2, startRestartGroup, ((i3 >> 9) & b.p) | 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Option$lambda$48;
                        Option$lambda$48 = InstrumentDetailExpireOrderFragment.Option$lambda$48(InstrumentDetailExpireOrderFragment.this, str, str2, z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Option$lambda$48;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CellFormRadioItemSelectionDetailed Option$lambda$43$lambda$42(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CellFormRadioItemSelectionDetailed cellFormRadioItemSelectionDetailed = new CellFormRadioItemSelectionDetailed(it, null, 0, 6, null);
        cellFormRadioItemSelectionDetailed.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormRadioItemSelectionDetailed, true, false, false, 6, null);
        return cellFormRadioItemSelectionDetailed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Option$lambda$47$lambda$46(String str, String str2, boolean z, final Function0 function0, CellFormRadioItemSelectionDetailed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(str);
        it.setSubtitle(str2);
        it.showRadioButton(z);
        it.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    private static final InstrumentDetailExpireOrderViewModel.ExpiryType Content$lambda$26$lambda$10(State<? extends InstrumentDetailExpireOrderViewModel.ExpiryType> state) {
        return state.getValue();
    }

    private static final Date Content$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18$lambda$16(State<? extends Date> state) {
        return state.getValue();
    }

    private static final OrderExpiryConfigModel Content$lambda$26$lambda$25$lambda$21(State<? extends OrderExpiryConfigModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult DatePicker$lambda$35$lambda$34(final FragmentManager fragmentManager, final String str, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.expire.InstrumentDetailExpireOrderFragment$DatePicker$lambda$35$lambda$34$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Fragment findFragmentByTag;
                FragmentManager fragmentManager2 = FragmentManager.this;
                if (fragmentManager2 == null || (findFragmentByTag = fragmentManager2.findFragmentByTag(str)) == null) {
                    return;
                }
                MaterialDatePicker materialDatePicker = findFragmentByTag instanceof MaterialDatePicker ? (MaterialDatePicker) findFragmentByTag : null;
                if (materialDatePicker != null) {
                    materialDatePicker.dismissAllowingStateLoss();
                }
            }
        };
    }
}
