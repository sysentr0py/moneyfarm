package com.moneyfarm.sections.instrument.corporateactions;

import android.app.Activity;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import com.moneyfarm.MfAbsActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CorporateActionDetailsUICommon.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\tJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsUICommon;", "", "<init>", "()V", "SHOW_CONTACT_US_KEY", "", "setShowContactUs", "", "navBackStackEntry", "Landroidx/navigation/NavBackStackEntry;", "showContactUsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "backStackEntry", "LoadingOverlay", "isLoading", "(ZLandroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "activity", "Lcom/moneyfarm/MfAbsActivity;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionDetailsUICommon {
    public static final int $stable = 0;
    public static final CorporateActionDetailsUICommon INSTANCE = new CorporateActionDetailsUICommon();
    private static final String SHOW_CONTACT_US_KEY = "show_contact_us_key";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingOverlay$lambda$6(CorporateActionDetailsUICommon corporateActionDetailsUICommon, boolean z, int i, Composer composer, int i2) {
        corporateActionDetailsUICommon.LoadingOverlay(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private CorporateActionDetailsUICommon() {
    }

    public final void setShowContactUs(NavBackStackEntry navBackStackEntry) {
        Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
        navBackStackEntry.getSavedStateHandle().set(SHOW_CONTACT_US_KEY, true);
    }

    public final StateFlow<Boolean> showContactUsFlow(NavBackStackEntry backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        return backStackEntry.getSavedStateHandle().getStateFlow(SHOW_CONTACT_US_KEY, false);
    }

    public final void LoadingOverlay(final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1786788346);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoadingOverlay)N(isLoading)21@916L7,21@881L60,23@979L108,23@951L136,29@1161L2,29@1138L25:CorporateActionDetailsUICommon.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1786788346, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsUICommon.LoadingOverlay (CorporateActionDetailsUICommon.kt:20)");
            }
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type com.moneyfarm.MfAbsActivity");
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState((MfAbsActivity) consume, startRestartGroup, 0);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -883312058, "CC(remember):CorporateActionDetailsUICommon.kt#9igjgp");
            int i3 = i2 & 14;
            boolean changed = startRestartGroup.changed(rememberUpdatedState) | (i3 == 4);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsUICommon$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DisposableEffectResult LoadingOverlay$lambda$3$lambda$2;
                        LoadingOverlay$lambda$3$lambda$2 = CorporateActionDetailsUICommon.LoadingOverlay$lambda$3$lambda$2(z, rememberUpdatedState, (DisposableEffectScope) obj);
                        return LoadingOverlay$lambda$3$lambda$2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(valueOf, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue, startRestartGroup, i3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -883306340, "CC(remember):CorporateActionDetailsUICommon.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsUICommon$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(z, (Function0) rememberedValue2, startRestartGroup, i3 | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsUICommon$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LoadingOverlay$lambda$6;
                    LoadingOverlay$lambda$6 = CorporateActionDetailsUICommon.LoadingOverlay$lambda$6(CorporateActionDetailsUICommon.this, z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LoadingOverlay$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult LoadingOverlay$lambda$3$lambda$2(boolean z, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        LoadingOverlay$lambda$0(state).setLoading(z);
        return new DisposableEffectResult() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsUICommon$LoadingOverlay$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MfAbsActivity LoadingOverlay$lambda$0;
                LoadingOverlay$lambda$0 = CorporateActionDetailsUICommon.LoadingOverlay$lambda$0(State.this);
                LoadingOverlay$lambda$0.setLoading(false);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfAbsActivity LoadingOverlay$lambda$0(State<? extends MfAbsActivity> state) {
        return state.getValue();
    }
}
