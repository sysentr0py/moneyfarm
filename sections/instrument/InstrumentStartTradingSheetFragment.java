package com.moneyfarm.sections.instrument;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.core.os.BundleKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: InstrumentStartTradingSheetFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentStartTradingSheetFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "portfolioProductId", "", "getPortfolioProductId", "()Ljava/lang/String;", "portfolioProductId$delegate", "Lkotlin/Lazy;", "portfolioId", "getPortfolioId", "portfolioId$delegate", "portfolioName", "getPortfolioName", "portfolioName$delegate", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "stockDetailUIModel$delegate", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "trackers$delegate", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentStartTradingSheetFragment extends MfBottomSheetFragment {
    private static final String PORTFOLIO_ID_ARG = "portfolioId";
    private static final String PORTFOLIO_NAME_ARG = "portfolioName";
    private static final String PORTFOLIO_PRODUCT_ID_ARG = "portfolioProductId";
    private static final String STOCK_DETAIL_UI_MODEL_ARG = "stockDetail";

    /* renamed from: trackers$delegate, reason: from kotlin metadata */
    private final Lazy trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: portfolioProductId$delegate, reason: from kotlin metadata */
    private final Lazy portfolioProductId = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String portfolioProductId_delegate$lambda$0;
            portfolioProductId_delegate$lambda$0 = InstrumentStartTradingSheetFragment.portfolioProductId_delegate$lambda$0(InstrumentStartTradingSheetFragment.this);
            return portfolioProductId_delegate$lambda$0;
        }
    });

    /* renamed from: portfolioId$delegate, reason: from kotlin metadata */
    private final Lazy portfolioId = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String portfolioId_delegate$lambda$1;
            portfolioId_delegate$lambda$1 = InstrumentStartTradingSheetFragment.portfolioId_delegate$lambda$1(InstrumentStartTradingSheetFragment.this);
            return portfolioId_delegate$lambda$1;
        }
    });

    /* renamed from: portfolioName$delegate, reason: from kotlin metadata */
    private final Lazy portfolioName = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String portfolioName_delegate$lambda$2;
            portfolioName_delegate$lambda$2 = InstrumentStartTradingSheetFragment.portfolioName_delegate$lambda$2(InstrumentStartTradingSheetFragment.this);
            return portfolioName_delegate$lambda$2;
        }
    });

    /* renamed from: stockDetailUIModel$delegate, reason: from kotlin metadata */
    private final Lazy stockDetailUIModel = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StockDetailUIModel stockDetailUIModel_delegate$lambda$3;
            stockDetailUIModel_delegate$lambda$3 = InstrumentStartTradingSheetFragment.stockDetailUIModel_delegate$lambda$3(InstrumentStartTradingSheetFragment.this);
            return stockDetailUIModel_delegate$lambda$3;
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentStartTradingSheetFragment() {
        final InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.trackers = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Trackers>() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.Trackers, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Trackers invoke() {
                ComponentCallbacks componentCallbacks = instrumentStartTradingSheetFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Trackers.class), qualifier, objArr);
            }
        });
    }

    private final String getPortfolioProductId() {
        return (String) this.portfolioProductId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String portfolioProductId_delegate$lambda$0(InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment) {
        Bundle arguments = instrumentStartTradingSheetFragment.getArguments();
        String string = arguments != null ? arguments.getString("portfolioProductId") : null;
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final String getPortfolioId() {
        return (String) this.portfolioId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String portfolioId_delegate$lambda$1(InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment) {
        Bundle arguments = instrumentStartTradingSheetFragment.getArguments();
        String string = arguments != null ? arguments.getString("portfolioId") : null;
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final String getPortfolioName() {
        return (String) this.portfolioName.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String portfolioName_delegate$lambda$2(InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment) {
        Bundle arguments = instrumentStartTradingSheetFragment.getArguments();
        String string = arguments != null ? arguments.getString("portfolioName") : null;
        if (string != null) {
            return string;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final StockDetailUIModel getStockDetailUIModel() {
        return (StockDetailUIModel) this.stockDetailUIModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StockDetailUIModel stockDetailUIModel_delegate$lambda$3(InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment) {
        Bundle arguments = instrumentStartTradingSheetFragment.getArguments();
        StockDetailUIModel stockDetailUIModel = arguments != null ? (StockDetailUIModel) ((Parcelable) BundleCompat.getParcelable(arguments, STOCK_DETAIL_UI_MODEL_ARG, StockDetailUIModel.class)) : null;
        if (stockDetailUIModel != null) {
            return stockDetailUIModel;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final Trackers getTrackers() {
        return (Trackers) this.trackers.getValue();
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-483994663, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$9;
                onViewCreated$lambda$9 = InstrumentStartTradingSheetFragment.onViewCreated$lambda$9(InstrumentStartTradingSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$9;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9(final InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2776L872,56@2761L887:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-483994663, i, -1, "com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment.onViewCreated.<anonymous> (InstrumentStartTradingSheetFragment.kt:56)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(209561173, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$9$lambda$8;
                    onViewCreated$lambda$9$lambda$8 = InstrumentStartTradingSheetFragment.onViewCreated$lambda$9$lambda$8(InstrumentStartTradingSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8(final InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2810L824,57@2794L840:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(209561173, i, -1, "com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment.onViewCreated.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:57)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-2085081803, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$9$lambda$8$lambda$7;
                    onViewCreated$lambda$9$lambda$8$lambda$7 = InstrumentStartTradingSheetFragment.onViewCreated$lambda$9$lambda$8$lambda$7(InstrumentStartTradingSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7(final InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C59@2875L719,58@2832L784:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2085081803, i, -1, "com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:58)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1986117348, "CC(remember):InstrumentStartTradingSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(instrumentStartTradingSheetFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragment$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = InstrumentStartTradingSheetFragment.onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentStartTradingSheetFragment.this, view, (TradingOrderTypeConfigUIState.Type) obj);
                        return onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentStartTradingSheetFragmentKt.Content((Function1) rememberedValue, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment, View view, TradingOrderTypeConfigUIState.Type type) {
        instrumentStartTradingSheetFragment.getTrackers().trackEvent(new TrackableEvent.ShareInvestingInitiateBuy());
        InstrumentTradingActivity.Companion companion = InstrumentTradingActivity.INSTANCE;
        Context context = ((ComposeView) view).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InstrumentTradingActivity.Companion.launch$default(companion, context, instrumentStartTradingSheetFragment.getPortfolioProductId(), instrumentStartTradingSheetFragment.getPortfolioId(), instrumentStartTradingSheetFragment.getPortfolioName(), instrumentStartTradingSheetFragment.getStockDetailUIModel(), InstrumentTradingFlowTypeUI.Buy, type, null, null, null, null, IConstantsKt.UPLOAD_IMAGE_MAX_SIZE, null);
        instrumentStartTradingSheetFragment.dismiss();
        return Unit.INSTANCE;
    }

    /* compiled from: InstrumentStartTradingSheetFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/instrument/InstrumentStartTradingSheetFragment$Companion;", "", "<init>", "()V", "PORTFOLIO_PRODUCT_ID_ARG", "", "PORTFOLIO_ID_ARG", "PORTFOLIO_NAME_ARG", "STOCK_DETAIL_UI_MODEL_ARG", "newInstance", "Lcom/moneyfarm/sections/instrument/InstrumentStartTradingSheetFragment;", "portfolioProductId", "portfolioId", "portfolioName", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InstrumentStartTradingSheetFragment newInstance(String portfolioProductId, String portfolioId, String portfolioName, StockDetailUIModel stockDetailUIModel) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            InstrumentStartTradingSheetFragment instrumentStartTradingSheetFragment = new InstrumentStartTradingSheetFragment();
            instrumentStartTradingSheetFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("portfolioProductId", portfolioProductId), TuplesKt.to("portfolioId", portfolioId), TuplesKt.to("portfolioName", portfolioName), TuplesKt.to(InstrumentStartTradingSheetFragment.STOCK_DETAIL_UI_MODEL_ARG, stockDetailUIModel)));
            return instrumentStartTradingSheetFragment;
        }
    }
}
