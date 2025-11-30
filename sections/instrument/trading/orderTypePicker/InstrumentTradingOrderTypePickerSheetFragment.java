package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowBottomSheet;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentTradingOrderTypePickerSheetFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001c\u0010\u0016\u001a\u00020\u0013*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowBottomSheet;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "launchInfoSheet", "withRecurringPlan", "", "flowType", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "Companion", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingOrderTypePickerSheetFragment extends TradingAbsNavigationFlowBottomSheet {
    private static final String ORDER_TYPE_KEY = "order_type";
    private static final String REQUEST_KEY = "picker_result";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: InstrumentTradingOrderTypePickerSheetFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InstrumentTradingOrderTypePickerSheetFragment() {
        final InstrumentTradingOrderTypePickerSheetFragment instrumentTradingOrderTypePickerSheetFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentTradingOrderTypePickerSheetViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentTradingOrderTypePickerSheetViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentTradingOrderTypePickerSheetViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    private final InstrumentTradingOrderTypePickerSheetViewModel getViewModel() {
        return (InstrumentTradingOrderTypePickerSheetViewModel) this.viewModel.getValue();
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
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-925072972, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$8;
                onViewCreated$lambda$8 = InstrumentTradingOrderTypePickerSheetFragment.onViewCreated$lambda$8(InstrumentTradingOrderTypePickerSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$8;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8(final InstrumentTradingOrderTypePickerSheetFragment instrumentTradingOrderTypePickerSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2524L720,53@2509L735:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925072972, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment.onViewCreated.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:53)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1902212560, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$8$lambda$7;
                    onViewCreated$lambda$8$lambda$7 = InstrumentTradingOrderTypePickerSheetFragment.onViewCreated$lambda$8$lambda$7(InstrumentTradingOrderTypePickerSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$8$lambda$7(final InstrumentTradingOrderTypePickerSheetFragment instrumentTradingOrderTypePickerSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@2558L672,54@2542L688:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1902212560, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:54)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(156385552, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$8$lambda$7$lambda$6;
                    onViewCreated$lambda$8$lambda$7$lambda$6 = InstrumentTradingOrderTypePickerSheetFragment.onViewCreated$lambda$8$lambda$7$lambda$6(InstrumentTradingOrderTypePickerSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$8$lambda$7$lambda$6(final InstrumentTradingOrderTypePickerSheetFragment instrumentTradingOrderTypePickerSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C55@2617L29,58@2761L122,62@2923L267,56@2667L545:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(156385552, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:55)");
            }
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentTradingOrderTypePickerSheetFragment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            InstrumentTradingOrderTypePickerSheetState onViewCreated$lambda$8$lambda$7$lambda$6$lambda$1 = onViewCreated$lambda$8$lambda$7$lambda$6$lambda$1(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composer, -37333270, "CC(remember):InstrumentTradingOrderTypePickerSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentTradingOrderTypePickerSheetFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2;
                        onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2 = InstrumentTradingOrderTypePickerSheetFragment.onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(InstrumentTradingOrderTypePickerSheetFragment.this, (TradingOrderTypeConfigUIState.Type) obj);
                        return onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -37327941, "CC(remember):InstrumentTradingOrderTypePickerSheetFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentTradingOrderTypePickerSheetFragment) | composer.changedInstance(view) | composer.changed(collectAsStateWithLifecycle);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                        onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4 = InstrumentTradingOrderTypePickerSheetFragment.onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(InstrumentTradingOrderTypePickerSheetFragment.this, view, collectAsStateWithLifecycle);
                        return onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentTradingOrderTypePickerSheetFragmentKt.Content(onViewCreated$lambda$8$lambda$7$lambda$6$lambda$1, function1, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(InstrumentTradingOrderTypePickerSheetFragment instrumentTradingOrderTypePickerSheetFragment, TradingOrderTypeConfigUIState.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        instrumentTradingOrderTypePickerSheetFragment.dismiss();
        INSTANCE.setOrderTypeSelectResult(instrumentTradingOrderTypePickerSheetFragment, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(InstrumentTradingOrderTypePickerSheetFragment instrumentTradingOrderTypePickerSheetFragment, View view, State state) {
        instrumentTradingOrderTypePickerSheetFragment.launchInfoSheet(view, onViewCreated$lambda$8$lambda$7$lambda$6$lambda$1(state).getOptions().contains(new TradingOrderTypeConfigUIState.Type.RecurringOrder(false, 1, null)), onViewCreated$lambda$8$lambda$7$lambda$6$lambda$1(state).getFlowType());
        return Unit.INSTANCE;
    }

    private final void launchInfoSheet(View view, boolean z, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        String m15356x5f948de4;
        String m15357getPortfolioAssetsInstrumentTradingModalOrderTypeBuyTextJxLJQgU;
        if (z) {
            m15356x5f948de4 = MfSSmithersKey.INSTANCE.m15359x7f4748f3();
            m15357getPortfolioAssetsInstrumentTradingModalOrderTypeBuyTextJxLJQgU = MfSSmithersKey.INSTANCE.m15358xab48180();
        } else {
            int i = WhenMappings.$EnumSwitchMapping$0[instrumentTradingFlowTypeUI.ordinal()];
            if (i == 1) {
                m15356x5f948de4 = MfSSmithersKey.INSTANCE.m15356x5f948de4();
                m15357getPortfolioAssetsInstrumentTradingModalOrderTypeBuyTextJxLJQgU = MfSSmithersKey.INSTANCE.m15357getPortfolioAssetsInstrumentTradingModalOrderTypeBuyTextJxLJQgU();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m15356x5f948de4 = MfSSmithersKey.INSTANCE.m15365x880212b0();
                m15357getPortfolioAssetsInstrumentTradingModalOrderTypeBuyTextJxLJQgU = MfSSmithersKey.INSTANCE.m15366xa45afc5();
            }
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = new BottomSheetContent(context).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(m15356x5f948de4, new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(m15357getPortfolioAssetsInstrumentTradingModalOrderTypeBuyTextJxLJQgU, new MfSParam[0]));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(childFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* compiled from: InstrumentTradingOrderTypePickerSheetFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J*\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetFragment$Companion;", "", "<init>", "()V", "REQUEST_KEY", "", "ORDER_TYPE_KEY", "setOrderTypeSelectResult", "", "Landroidx/fragment/app/Fragment;", "type", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "collectSelectedOrderType", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onSelected", "Lkotlin/Function1;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setOrderTypeSelectResult(Fragment fragment, TradingOrderTypeConfigUIState.Type type) {
            fragment.getParentFragmentManager().setFragmentResult(InstrumentTradingOrderTypePickerSheetFragment.REQUEST_KEY, BundleKt.bundleOf(TuplesKt.to(InstrumentTradingOrderTypePickerSheetFragment.ORDER_TYPE_KEY, type)));
        }

        public final void collectSelectedOrderType(FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, final Function1<? super TradingOrderTypeConfigUIState.Type, Unit> onSelected) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(onSelected, "onSelected");
            fragmentManager.setFragmentResultListener(InstrumentTradingOrderTypePickerSheetFragment.REQUEST_KEY, lifecycleOwner, new FragmentResultListener() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragment$Companion$$ExternalSyntheticLambda0
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str, Bundle bundle) {
                    InstrumentTradingOrderTypePickerSheetFragment.Companion.collectSelectedOrderType$lambda$0(Function1.this, str, bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void collectSelectedOrderType$lambda$0(Function1 function1, String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "<unused var>");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Parcelable parcelable = (Parcelable) BundleCompat.getParcelable(bundle, InstrumentTradingOrderTypePickerSheetFragment.ORDER_TYPE_KEY, TradingOrderTypeConfigUIState.Type.class);
            if (parcelable == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            function1.invoke(parcelable);
        }
    }

    private static final InstrumentTradingOrderTypePickerSheetState onViewCreated$lambda$8$lambda$7$lambda$6$lambda$1(State<InstrumentTradingOrderTypePickerSheetState> state) {
        return state.getValue();
    }
}
