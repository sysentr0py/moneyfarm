package com.moneyfarm.sections.instrument.trading.instrumentDetail.review;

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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.fees.GiaXoFees;
import com.moneyfarm.domain.fees.IsaXoFees;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.composable.BottomSheetEffect;
import com.moneyfarm.sections.instrument.composable.InfoBottomSheetKt;
import com.moneyfarm.sections.instrument.composable.OrderItemContentKt;
import com.moneyfarm.sections.instrument.composable.OrderItemHeaderKt;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import com.moneyfarm.sections.instrument.trading.TradingAbsNavigationFlowFragment;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingViewModel;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentHeaderViewMode;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.model.TradingReviewUIModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: InstrumentDetailReviewOrderFragment.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderFragment;", "Lcom/moneyfarm/sections/instrument/trading/TradingAbsNavigationFlowFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "Companion", "app_playStoreRelease", "orderTypeConfig", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailReviewOrderFragment extends TradingAbsNavigationFlowFragment {
    private static final String FEES_LINK = "link1";
    private static final String KIID_LINK = "link2";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: InstrumentDetailReviewOrderFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioTypeEntity.values().length];
            try {
                iArr[PortfolioTypeEntity.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioTypeEntity.JISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioTypeEntity.ISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PortfolioTypeEntity.LIFE_INSURANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PortfolioTypeEntity.PIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PortfolioTypeEntity.SIPP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InstrumentDetailReviewOrderFragment() {
        final InstrumentDetailReviewOrderFragment instrumentDetailReviewOrderFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InstrumentDetailReviewOrderViewModel>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final InstrumentDetailReviewOrderViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(InstrumentDetailReviewOrderViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    private final InstrumentDetailReviewOrderViewModel getViewModel() {
        return (InstrumentDetailReviewOrderViewModel) this.viewModel.getValue();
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
        getViewModel().trackOrder();
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1099997908, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$11;
                onViewCreated$lambda$11 = InstrumentDetailReviewOrderFragment.onViewCreated$lambda$11(InstrumentDetailReviewOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$11;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11(final InstrumentDetailReviewOrderFragment instrumentDetailReviewOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@3775L1962,73@3760L1977:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1099997908, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.onViewCreated.<anonymous> (InstrumentDetailReviewOrderFragment.kt:73)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-58900568, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$11$lambda$10;
                    onViewCreated$lambda$11$lambda$10 = InstrumentDetailReviewOrderFragment.onViewCreated$lambda$11$lambda$10(InstrumentDetailReviewOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11$lambda$10(final InstrumentDetailReviewOrderFragment instrumentDetailReviewOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3809L1914,74@3793L1930:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-58900568, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentDetailReviewOrderFragment.kt:74)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(350504584, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$11$lambda$10$lambda$9;
                    onViewCreated$lambda$11$lambda$10$lambda$9 = InstrumentDetailReviewOrderFragment.onViewCreated$lambda$11$lambda$10$lambda$9(InstrumentDetailReviewOrderFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$11$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11$lambda$10$lambda$9(final InstrumentDetailReviewOrderFragment instrumentDetailReviewOrderFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3884L29,81@4202L26,82@4267L1137,106@5443L149,109@5671L11,77@3935L1770:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(350504584, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailReviewOrderFragment.kt:75)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(instrumentDetailReviewOrderFragment.getParentViewModel().getOrderTypeFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            Companion companion = INSTANCE;
            TradingReviewUIModel listItemReview = instrumentDetailReviewOrderFragment.getParentViewModel().getListItemReview(InstrumentHeaderViewMode.Trading);
            InstrumentTradingFlowTypeUI type = instrumentDetailReviewOrderFragment.getParentViewModel().getType();
            TradingOrderTypeConfigUIState.Type selectedType = onViewCreated$lambda$11$lambda$10$lambda$9$lambda$1(collectAsStateWithLifecycle).getSelectedType();
            InstrumentTradingViewModel parentViewModel = instrumentDetailReviewOrderFragment.getParentViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1827468738, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(parentViewModel);
            InstrumentDetailReviewOrderFragment$onViewCreated$1$1$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new InstrumentDetailReviewOrderFragment$onViewCreated$1$1$1$1$1(parentViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0<Unit> function0 = (Function0) ((KFunction) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1827471929, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(instrumentDetailReviewOrderFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5;
                        onViewCreated$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5 = InstrumentDetailReviewOrderFragment.onViewCreated$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(InstrumentDetailReviewOrderFragment.this);
                        return onViewCreated$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0<Unit> function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1827508573, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(instrumentDetailReviewOrderFragment);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                        onViewCreated$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = InstrumentDetailReviewOrderFragment.onViewCreated$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(InstrumentDetailReviewOrderFragment.this);
                        return onViewCreated$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.Content(listItemReview, type, selectedType, function0, function02, (Function0) rememberedValue3, WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6)), composer, 12582912, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(InstrumentDetailReviewOrderFragment instrumentDetailReviewOrderFragment) {
        FeesTableBottomSheet.BottomSheetData bottomSheetData = null;
        switch (WhenMappings.$EnumSwitchMapping$0[instrumentDetailReviewOrderFragment.getViewModel().getArgs().getPortfolioType().ordinal()]) {
            case -1:
            case 4:
            case 5:
            case 6:
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                PlatformEntity userPlatform = instrumentDetailReviewOrderFragment.getParentViewModel().userPlatform();
                if (userPlatform != null) {
                    bottomSheetData = GiaXoFees.INSTANCE.getBottomSheetDataSync(userPlatform);
                    break;
                }
                break;
            case 2:
            case 3:
                bottomSheetData = IsaXoFees.INSTANCE.getBottomSheetDataSync();
                break;
        }
        if (bottomSheetData != null) {
            FeesUtils.INSTANCE.showFeesBottomSheet(instrumentDetailReviewOrderFragment, bottomSheetData);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(InstrumentDetailReviewOrderFragment instrumentDetailReviewOrderFragment) {
        CommonUtils.INSTANCE.startActivityURL(instrumentDetailReviewOrderFragment.getContext(), instrumentDetailReviewOrderFragment.getParentViewModel().keyInvestorInformationDocument(), true);
        return Unit.INSTANCE;
    }

    /* compiled from: InstrumentDetailReviewOrderFragment.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJY\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/review/InstrumentDetailReviewOrderFragment$Companion;", "", "<init>", "()V", "FEES_LINK", "", "KIID_LINK", "ctaLabelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "side", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "ctaLabelKey-5seEnfg", "(Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;)Ljava/lang/String;", "titleKey", "titleKey-5seEnfg", "Content", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/instrument/trading/model/TradingReviewUIModel;", "onSendOrder", "Lkotlin/Function0;", "onShowFees", "onShowKiid", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingReviewUIModel;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "bottomSheetEffect", "Lcom/moneyfarm/sections/instrument/composable/BottomSheetEffect;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: InstrumentDetailReviewOrderFragment.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
                int[] iArr2 = new int[ModalBottomSheetValue.values().length];
                try {
                    iArr2[ModalBottomSheetValue.Hidden.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[ModalBottomSheetValue.Expanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[ModalBottomSheetValue.HalfExpanded.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$27(Companion companion, TradingReviewUIModel tradingReviewUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState.Type type, Function0 function0, Function0 function02, Function0 function03, Modifier modifier, int i, int i2, Composer composer, int i3) {
            companion.Content(tradingReviewUIModel, instrumentTradingFlowTypeUI, type, function0, function02, function03, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        /* renamed from: ctaLabelKey-5seEnfg, reason: not valid java name */
        private final String m19700ctaLabelKey5seEnfg(InstrumentTradingFlowTypeUI side, TradingOrderTypeConfigUIState.Type orderType) {
            if (orderType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) {
                return MfSSmithersKey.INSTANCE.m15451x6a7bd7ba();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
            if (i == 1) {
                return MfSSmithersKey.INSTANCE.m15450getPortfolioAssetsInstrumentTradingReviewConfirmBuyJxLJQgU();
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return MfSSmithersKey.INSTANCE.m15452getPortfolioAssetsInstrumentTradingReviewConfirmSellJxLJQgU();
        }

        /* renamed from: titleKey-5seEnfg, reason: not valid java name */
        private final String m19701titleKey5seEnfg(InstrumentTradingFlowTypeUI side, TradingOrderTypeConfigUIState.Type orderType) {
            if (orderType instanceof TradingOrderTypeConfigUIState.Type.RecurringOrder) {
                return MfSSmithersKey.INSTANCE.m15511getPortfolioAssetsInstrumentTradingTitleRecurringOrderJxLJQgU();
            }
            return side.m19713getPageTitleKeyJxLJQgU();
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01ec  */
        /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01e0  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void Content(final TradingReviewUIModel model, final InstrumentTradingFlowTypeUI side, final TradingOrderTypeConfigUIState.Type orderType, final Function0<Unit> onSendOrder, final Function0<Unit> onShowFees, final Function0<Unit> onShowKiid, Modifier modifier, Composer composer, final int i, final int i2) {
            int i3;
            Modifier modifier2;
            Composer composer2;
            final Modifier modifier3;
            ScopeUpdateScope endRestartGroup;
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(side, "side");
            Intrinsics.checkNotNullParameter(orderType, "orderType");
            Intrinsics.checkNotNullParameter(onSendOrder, "onSendOrder");
            Intrinsics.checkNotNullParameter(onShowFees, "onShowFees");
            Intrinsics.checkNotNullParameter(onShowKiid, "onShowKiid");
            Composer startRestartGroup = composer.startRestartGroup(428179923);
            ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(model,side,orderType,onSendOrder,onShowFees,onShowKiid,modifier)149@7200L7,151@7246L53,152@7324L24,156@7539L325,153@7384L494,169@7986L1589,202@9637L4218,167@7892L5963:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if ((i & 6) == 0) {
                i3 = (startRestartGroup.changedInstance(model) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 48) == 0) {
                i3 |= startRestartGroup.changed(side.ordinal()) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= (i & 512) == 0 ? startRestartGroup.changed(orderType) : startRestartGroup.changedInstance(orderType) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onSendOrder) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onShowFees) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onShowKiid) ? 131072 : 65536;
            }
            int i4 = i2 & 64;
            if (i4 != 0) {
                i3 |= 1572864;
            } else if ((1572864 & i) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 1048576 : 524288;
                if (startRestartGroup.shouldExecute((599187 & i3) == 599186, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                } else {
                    Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(428179923, i3, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content (InstrumentDetailReviewOrderFragment.kt:148)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final SmithersContext smithersContext = (SmithersContext) consume;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -835940792, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Hidden;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -835931144, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                boolean Content$lambda$4$lambda$3;
                                Content$lambda$4$lambda$3 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$4$lambda$3(MutableState.this, (ModalBottomSheetValue) obj);
                                return Boolean.valueOf(Content$lambda$4$lambda$3);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(modalBottomSheetValue, null, (Function1) rememberedValue3, true, startRestartGroup, 3462, 2);
                    int i5 = i3;
                    final Modifier modifier4 = companion;
                    composer2 = startRestartGroup;
                    MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(1223754410, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content$lambda$11;
                            Content$lambda$11 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$11(CoroutineScope.this, rememberModalBottomSheetState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            return Content$lambda$11;
                        }
                    }, startRestartGroup, 54), modifier4, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1548759553, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content$lambda$26;
                            Content$lambda$26 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26(Modifier.this, smithersContext, side, orderType, model, onShowFees, onShowKiid, onSendOrder, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            return Content$lambda$26;
                        }
                    }, startRestartGroup, 54), composer2, ((i5 >> 15) & b.p) | 6 | (ModalBottomSheetState.$stable << 9), 6, PointerIconCompat.TYPE_NO_DROP);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content$lambda$27;
                            Content$lambda$27 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$27(InstrumentDetailReviewOrderFragment.Companion.this, model, side, orderType, onSendOrder, onShowFees, onShowKiid, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Content$lambda$27;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (startRestartGroup.shouldExecute((599187 & i3) == 599186, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }

        private static final BottomSheetEffect Content$lambda$1(MutableState<BottomSheetEffect> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean Content$lambda$4$lambda$3(MutableState mutableState, ModalBottomSheetValue it) {
            Intrinsics.checkNotNullParameter(it, "it");
            int i = WhenMappings.$EnumSwitchMapping$1[it.ordinal()];
            if (i == 1) {
                mutableState.setValue(null);
            } else if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$11(final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, MutableState mutableState, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1223754410, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content.<anonymous> (InstrumentDetailReviewOrderFragment.kt:170)");
                }
                BottomSheetEffect Content$lambda$1 = Content$lambda$1(mutableState);
                if (Content$lambda$1 instanceof BottomSheetEffect.GenericMessage) {
                    composer.startReplaceGroup(1185346313);
                    ComposerKt.sourceInformation(composer, "172@8284L104,172@8128L261,176@8463L104,176@8419L148");
                    BottomSheetEffect Content$lambda$12 = Content$lambda$1(mutableState);
                    Intrinsics.checkNotNull(Content$lambda$12, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.composable.BottomSheetEffect.GenericMessage");
                    String title = ((BottomSheetEffect.GenericMessage) Content$lambda$12).getTitle();
                    BottomSheetEffect Content$lambda$13 = Content$lambda$1(mutableState);
                    Intrinsics.checkNotNull(Content$lambda$13, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.composable.BottomSheetEffect.GenericMessage");
                    String message = ((BottomSheetEffect.GenericMessage) Content$lambda$13).getMessage();
                    ComposerKt.sourceInformationMarkerStart(composer, -793041454, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                    Object rememberedValue = composer.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Content$lambda$11$lambda$6$lambda$5;
                                Content$lambda$11$lambda$6$lambda$5 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$11$lambda$6$lambda$5(CoroutineScope.this, modalBottomSheetState);
                                return Content$lambda$11$lambda$6$lambda$5;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    InfoBottomSheetKt.m18981InfoBottomSheetDVSSGEo(title, message, null, null, (Function0) rememberedValue, composer, 0, 12);
                    Boolean valueOf = Boolean.valueOf(!modalBottomSheetState.isVisible());
                    ComposerKt.sourceInformationMarkerStart(composer, -793035726, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                    boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                    InstrumentDetailReviewOrderFragment$Companion$Content$1$2$1 rememberedValue2 = composer.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new InstrumentDetailReviewOrderFragment$Companion$Content$1$2$1(coroutineScope, modalBottomSheetState, null);
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
                    composer.endReplaceGroup();
                } else if ((Content$lambda$1 instanceof BottomSheetEffect.CancelMessage) || Intrinsics.areEqual(Content$lambda$1, BottomSheetEffect.Hide.INSTANCE) || Content$lambda$1 == null) {
                    composer.startReplaceGroup(1185963709);
                    composer.endReplaceGroup();
                } else {
                    if (!(Content$lambda$1 instanceof BottomSheetEffect.GenericKeyMessage)) {
                        composer.startReplaceGroup(-793048841);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1186078967);
                    ComposerKt.sourceInformation(composer, "188@8923L7,189@9056L7,190@9189L112,187@8860L471,195@9405L104,195@9361L148");
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = composer.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    BottomSheetEffect Content$lambda$14 = Content$lambda$1(mutableState);
                    Intrinsics.checkNotNull(Content$lambda$14, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.composable.BottomSheetEffect.GenericKeyMessage");
                    String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(((BottomSheetEffect.GenericKeyMessage) Content$lambda$14).m18956getTitleKeyJxLJQgU(), new MfSParam[0]);
                    ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = composer.consume(localSmithers2);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    BottomSheetEffect Content$lambda$15 = Content$lambda$1(mutableState);
                    Intrinsics.checkNotNull(Content$lambda$15, "null cannot be cast to non-null type com.moneyfarm.sections.instrument.composable.BottomSheetEffect.GenericKeyMessage");
                    String mo10998smithersCeaDx_A2 = ((SmithersContext) consume2).mo10998smithersCeaDx_A(((BottomSheetEffect.GenericKeyMessage) Content$lambda$15).m18955getMessageKeyJxLJQgU(), new MfSParam[0]);
                    ComposerKt.sourceInformationMarkerStart(composer, -793012486, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                    boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                    Object rememberedValue3 = composer.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit Content$lambda$11$lambda$9$lambda$8;
                                Content$lambda$11$lambda$9$lambda$8 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$11$lambda$9$lambda$8(CoroutineScope.this, modalBottomSheetState);
                                return Content$lambda$11$lambda$9$lambda$8;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    InfoBottomSheetKt.m18981InfoBottomSheetDVSSGEo(mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, null, (Function0) rememberedValue3, composer, 0, 12);
                    Boolean valueOf2 = Boolean.valueOf(!modalBottomSheetState.isVisible());
                    ComposerKt.sourceInformationMarkerStart(composer, -793005582, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                    boolean changedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                    InstrumentDetailReviewOrderFragment$Companion$Content$1$4$1 rememberedValue4 = composer.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new InstrumentDetailReviewOrderFragment$Companion$Content$1$4$1(coroutineScope, modalBottomSheetState, null);
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$11$lambda$6$lambda$5(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InstrumentDetailReviewOrderFragment$Companion$Content$1$1$1$1(modalBottomSheetState, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$11$lambda$9$lambda$8(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InstrumentDetailReviewOrderFragment$Companion$Content$1$3$1$1(modalBottomSheetState, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$26(Modifier modifier, final SmithersContext smithersContext, final InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, final TradingOrderTypeConfigUIState.Type type, final TradingReviewUIModel tradingReviewUIModel, final Function0 function0, final Function0 function02, final Function0 function03, final MutableState mutableState, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C205@9737L295,213@10051L3790,203@9655L4186:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1548759553, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content.<anonymous> (InstrumentDetailReviewOrderFragment.kt:203)");
                }
                MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, modifier, null, ComposableLambdaKt.rememberComposableLambda(-1085022174, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$26$lambda$13;
                        Content$lambda$26$lambda$13 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26$lambda$13(SmithersContext.this, instrumentTradingFlowTypeUI, type, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$26$lambda$13;
                    }
                }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-967283767, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit Content$lambda$26$lambda$25;
                        Content$lambda$26$lambda$25 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26$lambda$25(TradingReviewUIModel.this, function0, function02, smithersContext, instrumentTradingFlowTypeUI, type, function03, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return Content$lambda$26$lambda$25;
                    }
                }, composer, 54), composer, 3072, 100663296, 262133);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$26$lambda$13(final SmithersContext smithersContext, final InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, final TradingOrderTypeConfigUIState.Type type, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C207@9810L48,206@9763L247:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1085022174, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content.<anonymous>.<anonymous> (InstrumentDetailReviewOrderFragment.kt:206)");
                }
                MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1523571829, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$26$lambda$13$lambda$12;
                        Content$lambda$26$lambda$13$lambda$12 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26$lambda$13$lambda$12(SmithersContext.this, instrumentTradingFlowTypeUI, type, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$26$lambda$13$lambda$12;
                    }
                }, composer, 54), null, null, false, ComposableSingletons$InstrumentDetailReviewOrderFragmentKt.INSTANCE.getLambda$1380637583$app_playStoreRelease(), null, null, composer, 24582, b.n);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$26$lambda$13$lambda$12(SmithersContext smithersContext, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState.Type type, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C207@9812L44:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1523571829, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailReviewOrderFragment.kt:207)");
                }
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(InstrumentDetailReviewOrderFragment.INSTANCE.m19701titleKey5seEnfg(instrumentTradingFlowTypeUI, type), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$26$lambda$25(final TradingReviewUIModel tradingReviewUIModel, final Function0 function0, final Function0 function02, SmithersContext smithersContext, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, TradingOrderTypeConfigUIState.Type type, Function0 function03, final MutableState mutableState, PaddingValues padding, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "CN(padding)215@10085L3738:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(padding) ? 4 : 2);
            } else {
                i2 = i;
            }
            if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-967283767, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content.<anonymous>.<anonymous> (InstrumentDetailReviewOrderFragment.kt:215)");
                }
                Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, padding2);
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
                ComposerKt.sourceInformationMarkerStart(composer, -926342861, "C223@10513L2933,216@10156L3290,278@13471L330:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null);
                ComposerKt.sourceInformationMarkerStart(composer, -168418648, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(tradingReviewUIModel) | composer.changed(function0) | composer.changed(function02);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                            Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(TradingReviewUIModel.this, mutableState, function0, function02, (LazyListScope) obj);
                            return Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(weight$default, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_PERCENT_X);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(InstrumentDetailReviewOrderFragment.INSTANCE.m19700ctaLabelKey5seEnfg(instrumentTradingFlowTypeUI, type), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null), null, null, null, null, false, false, function03, composer, 0, 252);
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
        public static final Unit Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(final TradingReviewUIModel tradingReviewUIModel, final MutableState mutableState, final Function0 function0, final Function0 function02, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final List<OrderItemUIModel> entries = tradingReviewUIModel.getEntries();
            LazyColumn.items(entries.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$itemsIndexed$default$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    entries.get(i);
                    return null;
                }
            }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$$inlined$itemsIndexed$default$3
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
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
                        ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                    }
                    OrderItemUIModel orderItemUIModel = (OrderItemUIModel) entries.get(i);
                    composer.startReplaceGroup(1085362156);
                    ComposerKt.sourceInformation(composer, "CN(index,item):InstrumentDetailReviewOrderFragment.kt#rgk8xh");
                    Function0 function03 = null;
                    if (orderItemUIModel instanceof OrderItemUIModel.Divider) {
                        composer.startReplaceGroup(727749582);
                        ComposerKt.sourceInformation(composer, "226@10701L30");
                        TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
                        composer.endReplaceGroup();
                    } else if (orderItemUIModel instanceof OrderItemUIModel.ItemInfo) {
                        composer.startReplaceGroup(1085531198);
                        ComposerKt.sourceInformation(composer, "228@10842L996");
                        OrderItemUIModel.ItemInfo itemInfo = (OrderItemUIModel.ItemInfo) orderItemUIModel;
                        boolean z = i == 1;
                        boolean z2 = i == CollectionsKt.getLastIndex(tradingReviewUIModel.getEntries());
                        final OrderItemUIModel.InfoContent info = itemInfo.getInfo();
                        if (info == null) {
                            composer.startReplaceGroup(1085843925);
                        } else {
                            composer.startReplaceGroup(1085843926);
                            ComposerKt.sourceInformation(composer, "*233@11182L568");
                            ComposerKt.sourceInformationMarkerStart(composer, -580044899, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                            boolean changedInstance = composer.changedInstance(info);
                            Object rememberedValue = composer.rememberedValue();
                            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                final MutableState mutableState2 = mutableState;
                                rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$Content$2$2$1$1$1$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        OrderItemUIModel.InfoContent infoContent = OrderItemUIModel.InfoContent.this;
                                        if (!(infoContent instanceof OrderItemUIModel.InfoContent.Action)) {
                                            if (!(infoContent instanceof OrderItemUIModel.InfoContent.Custom)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        } else {
                                            mutableState2.setValue(new BottomSheetEffect.GenericMessage(((OrderItemUIModel.InfoContent.Action) OrderItemUIModel.InfoContent.this).getTitle(), ((OrderItemUIModel.InfoContent.Action) OrderItemUIModel.InfoContent.this).getMarkdown(), null, 4, null));
                                        }
                                    }
                                };
                                composer.updateRememberedValue(rememberedValue);
                            }
                            function03 = (Function0) rememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer);
                        }
                        composer.endReplaceGroup();
                        OrderItemContentKt.OrderItemContent(itemInfo, z, z2, null, function03, composer, 0, 8);
                        composer.endReplaceGroup();
                    } else {
                        if (!(orderItemUIModel instanceof OrderItemUIModel.TicketInfo)) {
                            composer.startReplaceGroup(727748343);
                            composer.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer.startReplaceGroup(727789477);
                        ComposerKt.sourceInformation(composer, "246@11948L21");
                        OrderItemHeaderKt.OrderItemHeader((OrderItemUIModel.TicketInfo) orderItemUIModel, null, composer, 0, 2);
                        composer.endReplaceGroup();
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            String footer = tradingReviewUIModel.getFooter();
            if (footer != null) {
                final String str = footer.length() > 0 ? footer : null;
                if (str != null) {
                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1777326722, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20;
                            Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(str, function0, function02, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20;
                        }
                    }), 3, null);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(String str, final Function0 function0, final Function0 function02, LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            ComposerKt.sourceInformation(composer, "C257@12494L679,252@12186L1170:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
            if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1777326722, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment.Companion.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailReviewOrderFragment.kt:252)");
                }
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1386015717, "CC(remember):InstrumentDetailReviewOrderFragment.kt#9igjgp");
                boolean changed = composer.changed(function0) | composer.changed(function02);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.InstrumentDetailReviewOrderFragment$Companion$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            boolean Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18;
                            Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18 = InstrumentDetailReviewOrderFragment.Companion.Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(Function0.this, function02, (String) obj);
                            return Boolean.valueOf(Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, m1225paddingqDBjuR0$default, (Function1) rememberedValue, R.style.Body2, R.color.TextLabelLight, 0, 0, composer, 0, 96);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean Content$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18(Function0 function0, Function0 function02, String str) {
            if (Intrinsics.areEqual(str, InstrumentDetailReviewOrderFragment.FEES_LINK)) {
                function0.invoke();
                return true;
            }
            if (!Intrinsics.areEqual(str, InstrumentDetailReviewOrderFragment.KIID_LINK)) {
                return false;
            }
            function02.invoke();
            return true;
        }
    }

    private static final TradingOrderTypeConfigUIState onViewCreated$lambda$11$lambda$10$lambda$9$lambda$1(State<TradingOrderTypeConfigUIState> state) {
        return state.getValue();
    }
}
