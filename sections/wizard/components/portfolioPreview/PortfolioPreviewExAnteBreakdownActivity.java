package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.IntentCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.fees.CommonPricing2025StaticFees;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt;
import com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: PortfolioPreviewExAnteBreakdownActivity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExAnteBreakdownActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "getGetStaticFeesUseCase", "()Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "getStaticFeesUseCase$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease", "feesState", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewExAnteBreakdownActivity extends MfAbsPinActivity {
    private static final String PARAM_DATA = "PARAM_DATA";
    private final boolean edgeToEdgeContent = true;

    /* renamed from: getStaticFeesUseCase$delegate, reason: from kotlin metadata */
    private final Lazy getStaticFeesUseCase;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioPreviewExAnteBreakdownActivity() {
        final PortfolioPreviewExAnteBreakdownActivity portfolioPreviewExAnteBreakdownActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.getStaticFeesUseCase = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<GetStaticFeesUseCase>() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final GetStaticFeesUseCase invoke() {
                ComponentCallbacks componentCallbacks = portfolioPreviewExAnteBreakdownActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(GetStaticFeesUseCase.class), qualifier, objArr);
            }
        });
    }

    /* compiled from: PortfolioPreviewExAnteBreakdownActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExAnteBreakdownActivity$Companion;", "", "<init>", "()V", PortfolioPreviewExAnteBreakdownActivity.PARAM_DATA, "", "launch", "", "context", "Landroid/content/Context;", "uiState", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, CostsAndChargesUiState.Success.Breakdown uiState) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uiState, "uiState");
            context.startActivity(new Intent(context, (Class<?>) PortfolioPreviewExAnteBreakdownActivity.class).putExtra(PortfolioPreviewExAnteBreakdownActivity.PARAM_DATA, uiState));
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    private final GetStaticFeesUseCase getGetStaticFeesUseCase() {
        return (GetStaticFeesUseCase) this.getStaticFeesUseCase.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object parcelableExtra = IntentCompat.getParcelableExtra(getIntent(), PARAM_DATA, CostsAndChargesUiState.Success.Breakdown.class);
        if (parcelableExtra != null) {
            final CostsAndChargesUiState.Success.Breakdown breakdown = (CostsAndChargesUiState.Success.Breakdown) parcelableExtra;
            ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1889947268, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$3;
                    onCreate$lambda$3 = PortfolioPreviewExAnteBreakdownActivity.onCreate$lambda$3(CostsAndChargesUiState.Success.Breakdown.this, this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$3;
                }
            }), 1, null);
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(final CostsAndChargesUiState.Success.Breakdown breakdown, PortfolioPreviewExAnteBreakdownActivity portfolioPreviewExAnteBreakdownActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1790L24,50@2117L29,52@2175L231,52@2160L246:PortfolioPreviewExAnteBreakdownActivity.kt#j503hs");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1889947268, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity.onCreate.<anonymous> (PortfolioPreviewExAnteBreakdownActivity.kt:44)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(CommonPricing2025StaticFees.getBottomSheetData$default(CommonPricing2025StaticFees.INSTANCE, breakdown.getFeesAlert().getProduct(), breakdown.getFeesAlert().getPlatform(), portfolioPreviewExAnteBreakdownActivity.getGetStaticFeesUseCase(), (CoroutineScope) rememberedValue, null, 16, null), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(334315256, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$3$lambda$2;
                    onCreate$lambda$3$lambda$2 = PortfolioPreviewExAnteBreakdownActivity.onCreate$lambda$3$lambda$2(CostsAndChargesUiState.Success.Breakdown.this, collectAsStateWithLifecycle, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2(final CostsAndChargesUiState.Success.Breakdown breakdown, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2209L183,53@2193L199:PortfolioPreviewExAnteBreakdownActivity.kt#j503hs");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(334315256, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity.onCreate.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownActivity.kt:53)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-448438824, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$3$lambda$2$lambda$1;
                    onCreate$lambda$3$lambda$2$lambda$1 = PortfolioPreviewExAnteBreakdownActivity.onCreate$lambda$3$lambda$2$lambda$1(CostsAndChargesUiState.Success.Breakdown.this, state, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$3$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3$lambda$2$lambda$1(CostsAndChargesUiState.Success.Breakdown breakdown, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@2231L143:PortfolioPreviewExAnteBreakdownActivity.kt#j503hs");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-448438824, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExAnteBreakdownActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownActivity.kt:54)");
            }
            PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen(breakdown, onCreate$lambda$3$lambda$0(state), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final FeesUtils.FeesUI onCreate$lambda$3$lambda$0(State<? extends FeesUtils.FeesUI> state) {
        return state.getValue();
    }
}
