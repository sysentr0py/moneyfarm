package com.moneyfarm.sections.instrument;

import android.content.Context;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.routes.InstrumentDetailRoute;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPacScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: InstrumentDetailActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailActivityKt {
    public static final ComposableSingletons$InstrumentDetailActivityKt INSTANCE = new ComposableSingletons$InstrumentDetailActivityKt();
    private static Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> lambda$1312641724 = ComposableLambdaKt.composableLambdaInstance(1312641724, false, new Function4() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda_1312641724$lambda$4;
            lambda_1312641724$lambda$4 = ComposableSingletons$InstrumentDetailActivityKt.lambda_1312641724$lambda$4((AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            return lambda_1312641724$lambda$4;
        }
    });

    public final Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> getLambda$1312641724$app_playStoreRelease() {
        return lambda$1312641724;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1312641724$lambda$4$lambda$1$lambda$0(ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1312641724$lambda$4$lambda$3$lambda$2(ManagedActivityResultLauncher managedActivityResultLauncher, Context context, InstrumentDetailRoute.PotentialOfPacScreen potentialOfPacScreen, StockDetailUIModel stock, double d) {
        Intrinsics.checkNotNullParameter(stock, "stock");
        managedActivityResultLauncher.launch(InstrumentTradingActivity.Companion.getIntent$default(InstrumentTradingActivity.INSTANCE, context, potentialOfPacScreen.getPortfolioProductId(), potentialOfPacScreen.getPortfolioId(), potentialOfPacScreen.getPortfolioName(), stock, InstrumentTradingFlowTypeUI.Buy, new TradingOrderTypeConfigUIState.Type.RecurringOrder(false, 1, null), Double.valueOf(d), null, null, null, 1792, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1312641724$lambda$4(AnimatedContentScope composable, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
        ComposerKt.sourceInformation(composer, "CN(navBackStackEntry)152@7252L7,153@7395L3,153@7311L87,154@7501L980,154@7435L1047:InstrumentDetailActivity.kt#auvev6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1312641724, i, -1, "com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailActivityKt.lambda$1312641724.<anonymous> (InstrumentDetailActivity.kt:150)");
        }
        final InstrumentDetailRoute.PotentialOfPacScreen potentialOfPacScreen = (InstrumentDetailRoute.PotentialOfPacScreen) NavBackStackEntryKt.toRoute(navBackStackEntry, Reflection.getOrCreateKotlinClass(InstrumentDetailRoute.PotentialOfPacScreen.class));
        Trackers.INSTANCE.trackEvent(new TrackableEvent.ShareInvestingSeePotentialOfPac());
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) consume;
        ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
        ComposerKt.sourceInformationMarkerStart(composer, -1271673537, "CC(remember):InstrumentDetailActivity.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailActivityKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit lambda_1312641724$lambda$4$lambda$1$lambda$0;
                    lambda_1312641724$lambda$4$lambda$1$lambda$0 = ComposableSingletons$InstrumentDetailActivityKt.lambda_1312641724$lambda$4$lambda$1$lambda$0((ActivityResult) obj);
                    return lambda_1312641724$lambda$4$lambda$1$lambda$0;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) rememberedValue, composer, 48);
        ComposerKt.sourceInformationMarkerStart(composer, -1271669168, "CC(remember):InstrumentDetailActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(rememberLauncherForActivityResult) | composer.changedInstance(context) | composer.changed(potentialOfPacScreen);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function2() { // from class: com.moneyfarm.sections.instrument.ComposableSingletons$InstrumentDetailActivityKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1312641724$lambda$4$lambda$3$lambda$2;
                    lambda_1312641724$lambda$4$lambda$3$lambda$2 = ComposableSingletons$InstrumentDetailActivityKt.lambda_1312641724$lambda$4$lambda$3$lambda$2(ManagedActivityResultLauncher.this, context, potentialOfPacScreen, (StockDetailUIModel) obj, ((Double) obj2).doubleValue());
                    return lambda_1312641724$lambda$4$lambda$3$lambda$2;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        PotentialOfPacScreenKt.PotentialOfPacScreen(null, potentialOfPacScreen, null, (Function2) rememberedValue2, composer, 0, 5);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
