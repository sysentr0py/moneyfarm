package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOAllAssetsFiltersSheetResultBridge.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ1\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\u00070\u000fH\u0007¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011²\u0006\u001c\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\u00070\u000fX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsFiltersSheetResultBridge;", "", "<init>", "()V", "RESULT_KEY", "", "setResult", "", "navController", "Landroidx/navigation/NavController;", OnfidoLauncher.KEY_RESULT, "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "ResultListener", "onResult", "Lkotlin/Function1;", "(Landroidx/navigation/NavController;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;", "app_playStoreRelease", "onResultUpdated"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XOAllAssetsFiltersSheetResultBridge {
    public static final int $stable = 0;
    public static final XOAllAssetsFiltersSheetResultBridge INSTANCE = new XOAllAssetsFiltersSheetResultBridge();
    private static final String RESULT_KEY = "all-assets-filters-result";

    private XOAllAssetsFiltersSheetResultBridge() {
    }

    public final void setResult(NavController navController, SortTypeEntity<InstrumentsSortFieldEntity> result) {
        SavedStateHandle savedStateHandle;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(result, "result");
        NavBackStackEntry previousBackStackEntry = navController.getPreviousBackStackEntry();
        if (previousBackStackEntry == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        savedStateHandle.set(RESULT_KEY, result);
    }

    public final Unit ResultListener(NavController navController, Function1<? super SortTypeEntity<InstrumentsSortFieldEntity>, Unit> onResult, Composer composer, int i) {
        Unit unit;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        ComposerKt.sourceInformationMarkerStart(composer, -1555596525, "C(ResultListener)N(navController,onResult):XOAllAssetsFiltersSheetResultBridge.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1555596525, i, -1, "com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetResultBridge.ResultListener (XOAllAssetsFiltersSheetResultBridge.kt:29)");
        }
        final NavBackStackEntry currentBackStackEntry = navController.getCurrentBackStackEntry();
        if (currentBackStackEntry == null) {
            composer.startReplaceGroup(-78764481);
            composer.endReplaceGroup();
            unit = null;
        } else {
            composer.startReplaceGroup(-78764480);
            ComposerKt.sourceInformation(composer, "*31@1387L30,33@1451L531,33@1427L555");
            final Lifecycle lifecycle = currentBackStackEntry.getLifecycle();
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onResult, composer, (i >> 3) & 14);
            ComposerKt.sourceInformationMarkerStart(composer, 178773397, "CC(remember):XOAllAssetsFiltersSheetResultBridge.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(currentBackStackEntry) | composer.changed(rememberUpdatedState) | composer.changedInstance(lifecycle);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetResultBridge$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DisposableEffectResult ResultListener$lambda$5$lambda$4$lambda$3;
                        ResultListener$lambda$5$lambda$4$lambda$3 = XOAllAssetsFiltersSheetResultBridge.ResultListener$lambda$5$lambda$4$lambda$3(Lifecycle.this, currentBackStackEntry, rememberUpdatedState, (DisposableEffectScope) obj);
                        return ResultListener$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.DisposableEffect(currentBackStackEntry, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue, composer, 0);
            composer.endReplaceGroup();
            unit = Unit.INSTANCE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ResultListener$lambda$5$lambda$4$lambda$3(final Lifecycle lifecycle, final NavBackStackEntry navBackStackEntry, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetResultBridge$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                XOAllAssetsFiltersSheetResultBridge.ResultListener$lambda$5$lambda$4$lambda$3$lambda$1(NavBackStackEntry.this, state, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.moneyfarm.sections.instrument.discovery.XOAllAssetsFiltersSheetResultBridge$ResultListener$lambda$5$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Lifecycle.this.removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResultListener$lambda$5$lambda$4$lambda$3$lambda$1(NavBackStackEntry navBackStackEntry, State state, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            SortTypeEntity<InstrumentsSortFieldEntity> sortTypeEntity = (SortTypeEntity) navBackStackEntry.getSavedStateHandle().get(RESULT_KEY);
            if (sortTypeEntity != null) {
                ResultListener$lambda$5$lambda$0(state).invoke(sortTypeEntity);
            }
            navBackStackEntry.getSavedStateHandle().remove(RESULT_KEY);
        }
    }

    private static final Function1<SortTypeEntity<InstrumentsSortFieldEntity>, Unit> ResultListener$lambda$5$lambda$0(State<? extends Function1<? super SortTypeEntity<InstrumentsSortFieldEntity>, Unit>> state) {
        return (Function1) state.getValue();
    }
}
