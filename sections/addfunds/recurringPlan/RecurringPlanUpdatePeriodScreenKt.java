package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.profileinstaller.ProfileVerifier;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.EmptyStateExtensionsKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StatusIcon;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RecurringPlanUpdatePeriodScreen.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a5\u0010\t\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a-\u0010\u0013\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0015\u001a3\u0010\u0016\u001a\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d¨\u0006\u001f²\u0006\u0016\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u008a\u0084\u0002"}, d2 = {"RecurringPlanUpdatePeriodRoute", "", "route", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$UpdatePeriod;", "viewmodel", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$UpdatePeriod;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RecurringPlanUpdatePeriodScreen", "state", "Larrow/core/Either;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$ErrorState;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState;", "modifier", "Landroidx/compose/ui/Modifier;", "sheetState", "Landroidx/compose/material/ModalBottomSheetState;", "(Larrow/core/Either;Landroidx/compose/ui/Modifier;Landroidx/compose/material/ModalBottomSheetState;Landroidx/compose/runtime/Composer;II)V", "RecurringPlanUpdatePeriodSuccess", "showBottomSheet", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "BottomSheet", "availablePeriods", "", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$PeriodEntry;", "onDismiss", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RecurringPlanUpdatePeriodPreview", "(Landroidx/compose/runtime/Composer;I)V", "RecurringPlanUpdatePeriodBottomSheetExpandedPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanUpdatePeriodScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet$lambda$31(List list, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BottomSheet(list, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$45(int i, Composer composer, int i2) {
        RecurringPlanUpdatePeriodBottomSheetExpandedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodPreview$lambda$38(int i, Composer composer, int i2) {
        RecurringPlanUpdatePeriodPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodRoute$lambda$4(RecurringRoutes.UpdatePeriod updatePeriod, RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel, Function0 function0, int i, int i2, Composer composer, int i3) {
        RecurringPlanUpdatePeriodRoute(updatePeriod, recurringPlanUpdatePeriodViewmodel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$19(Either either, Modifier modifier, ModalBottomSheetState modalBottomSheetState, int i, int i2, Composer composer, int i3) {
        RecurringPlanUpdatePeriodScreen(either, modifier, modalBottomSheetState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodSuccess$lambda$25(RecurringPlanUpdatePeriodViewmodel.UiState uiState, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringPlanUpdatePeriodSuccess(uiState, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder RecurringPlanUpdatePeriodRoute$lambda$1$lambda$0(RecurringRoutes.UpdatePeriod updatePeriod) {
        return ParametersHolderKt.parametersOf(updatePeriod);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringPlanUpdatePeriodRoute(final RecurringRoutes.UpdatePeriod route, RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel, final Function0<Unit> onNavigateBack, Composer composer, final int i, final int i2) {
        int i3;
        RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel2;
        Composer composer2;
        final RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel3;
        int i4;
        boolean z;
        RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1 rememberedValue;
        int i5;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer startRestartGroup = composer.startRestartGroup(-318186887);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanUpdatePeriodRoute)N(route,viewmodel,onNavigateBack)59@2759L29,60@2839L32,60@2793L78,63@2876L38:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(route) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                recurringPlanUpdatePeriodViewmodel2 = recurringPlanUpdatePeriodViewmodel;
                if (startRestartGroup.changedInstance(recurringPlanUpdatePeriodViewmodel2)) {
                    i5 = 32;
                    i3 |= i5;
                }
            } else {
                recurringPlanUpdatePeriodViewmodel2 = recurringPlanUpdatePeriodViewmodel;
            }
            i5 = 16;
            i3 |= i5;
        } else {
            recurringPlanUpdatePeriodViewmodel2 = recurringPlanUpdatePeriodViewmodel;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onNavigateBack) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "54@2652L35,54@2638L49");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -834915396, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                boolean z2 = (i3 & 14) == 4;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ParametersHolder RecurringPlanUpdatePeriodRoute$lambda$1$lambda$0;
                            RecurringPlanUpdatePeriodRoute$lambda$1$lambda$0 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodRoute$lambda$1$lambda$0(RecurringRoutes.UpdatePeriod.this);
                            return RecurringPlanUpdatePeriodRoute$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                Function0 function0 = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.startReplaceableGroup(-1614864554);
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(-924953623);
                ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RecurringPlanUpdatePeriodViewmodel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel4 = (RecurringPlanUpdatePeriodViewmodel) resolveViewModel;
                i4 = i3 & (-113);
                recurringPlanUpdatePeriodViewmodel3 = recurringPlanUpdatePeriodViewmodel4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-318186887, i4, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodRoute (RecurringPlanUpdatePeriodScreen.kt:58)");
                }
                int i6 = i4;
                State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(recurringPlanUpdatePeriodViewmodel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                Flow<Unit> navigateBackFlow = recurringPlanUpdatePeriodViewmodel3.getNavigateBackFlow();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -834909415, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                z = (i6 & 896) == 256;
                rememberedValue = startRestartGroup.rememberedValue();
                if (!z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1(onNavigateBack, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectHandlerKt.handleFlowEffects(navigateBackFlow, (Function2) rememberedValue, startRestartGroup, 0);
                RecurringPlanUpdatePeriodScreen(RecurringPlanUpdatePeriodRoute$lambda$2(collectAsStateWithLifecycle), null, null, startRestartGroup, 0, 6);
                composer2 = startRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            i4 = i3;
            recurringPlanUpdatePeriodViewmodel3 = recurringPlanUpdatePeriodViewmodel2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            int i62 = i4;
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(recurringPlanUpdatePeriodViewmodel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            Flow<Unit> navigateBackFlow2 = recurringPlanUpdatePeriodViewmodel3.getNavigateBackFlow();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -834909415, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
            if ((i62 & 896) == 256) {
            }
            rememberedValue = startRestartGroup.rememberedValue();
            if (!z) {
            }
            rememberedValue = new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodRoute$2$1(onNavigateBack, null);
            startRestartGroup.updateRememberedValue(rememberedValue);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectHandlerKt.handleFlowEffects(navigateBackFlow2, (Function2) rememberedValue, startRestartGroup, 0);
            RecurringPlanUpdatePeriodScreen(RecurringPlanUpdatePeriodRoute$lambda$2(collectAsStateWithLifecycle2), null, null, startRestartGroup, 0, 6);
            composer2 = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            recurringPlanUpdatePeriodViewmodel3 = recurringPlanUpdatePeriodViewmodel2;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodRoute$lambda$4;
                    RecurringPlanUpdatePeriodRoute$lambda$4 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodRoute$lambda$4(RecurringRoutes.UpdatePeriod.this, recurringPlanUpdatePeriodViewmodel3, onNavigateBack, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodRoute$lambda$4;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RecurringPlanUpdatePeriodScreen(final Either<RecurringPlanUpdatePeriodViewmodel.ErrorState, RecurringPlanUpdatePeriodViewmodel.UiState> either, Modifier modifier, ModalBottomSheetState modalBottomSheetState, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final ModalBottomSheetState modalBottomSheetState2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        final ModalBottomSheetState modalBottomSheetState3;
        final Modifier modifier4;
        int i4;
        ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetState;
        Composer startRestartGroup = composer.startRestartGroup(-1755544712);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanUpdatePeriodScreen)N(state,modifier,sheetState)76@3227L24,77@3290L79,77@3256L113,85@3457L454,101@3918L1068,83@3375L1611:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(either) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    if ((i & 512) == 0 ? startRestartGroup.changed(modalBottomSheetState4) : startRestartGroup.changedInstance(modalBottomSheetState4)) {
                        i4 = 256;
                        i3 |= i4;
                    }
                }
                i4 = 128;
                i3 |= i4;
            }
            if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "70@3090L107");
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    modalBottomSheetState3 = modalBottomSheetState4;
                    modifier4 = modifier2;
                } else {
                    Modifier modifier5 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 4) != 0) {
                        modalBottomSheetState4 = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
                        i3 &= -897;
                    }
                    modalBottomSheetState3 = modalBottomSheetState4;
                    modifier4 = modifier5;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1755544712, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreen (RecurringPlanUpdatePeriodScreen.kt:75)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                boolean isVisible = modalBottomSheetState3.isVisible();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 843691079, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(coroutineScope) | ((((i3 & 896) ^ 384) > 256 && startRestartGroup.changedInstance(modalBottomSheetState3)) || (i3 & 384) == 256);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RecurringPlanUpdatePeriodScreen$lambda$6$lambda$5;
                            RecurringPlanUpdatePeriodScreen$lambda$6$lambda$5 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$6$lambda$5(CoroutineScope.this, modalBottomSheetState3);
                            return RecurringPlanUpdatePeriodScreen$lambda$6$lambda$5;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                BackHandlerKt.BackHandler(isVisible, (Function0) rememberedValue2, startRestartGroup, 0, 0);
                composer2 = startRestartGroup;
                MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-806360639, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanUpdatePeriodScreen$lambda$12;
                        RecurringPlanUpdatePeriodScreen$lambda$12 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$12(Either.this, coroutineScope, modalBottomSheetState3, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanUpdatePeriodScreen$lambda$12;
                    }
                }, startRestartGroup, 54), null, null, modalBottomSheetState3, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1199886730, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanUpdatePeriodScreen$lambda$18;
                        RecurringPlanUpdatePeriodScreen$lambda$18 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$18(Either.this, coroutineScope, modalBottomSheetState3, modifier4, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanUpdatePeriodScreen$lambda$18;
                    }
                }, startRestartGroup, 54), composer2, (ModalBottomSheetState.$stable << 9) | 6 | ((i3 << 3) & 7168), 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                modalBottomSheetState2 = modalBottomSheetState3;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modalBottomSheetState2 = modalBottomSheetState4;
                modifier3 = modifier2;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanUpdatePeriodScreen$lambda$19;
                        RecurringPlanUpdatePeriodScreen$lambda$19 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$19(Either.this, modifier3, modalBottomSheetState2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanUpdatePeriodScreen$lambda$19;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$6$lambda$5(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodScreen$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$12$lambda$9$lambda$8$lambda$7(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodScreen$2$1$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$18(final Either either, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, final Modifier modifier, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@4222L758,102@3928L1052:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1199886730, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreen.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:102)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.INSTANCE.getLambda$2012736841$app_playStoreRelease(), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(602164930, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17;
                    RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17(Either.this, coroutineScope, modalBottomSheetState, modifier, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17$lambda$15$lambda$14$lambda$13(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodScreen$3$1$1$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RecurringPlanUpdatePeriodSuccess(final RecurringPlanUpdatePeriodViewmodel.UiState uiState, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1084046663);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanUpdatePeriodSuccess)N(state,showBottomSheet,modifier)137@5129L1338:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1084046663, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodSuccess (RecurringPlanUpdatePeriodScreen.kt:136)");
                }
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(modifier4, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 99342863, "C143@5271L889,140@5196L964,167@6169L38,169@6264L7,168@6216L245:RecurringPlanUpdatePeriodScreen.kt#14zc68");
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, ComposableLambdaKt.rememberComposableLambda(1124662865, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23;
                        RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23(Function0.this, uiState, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3078, 6);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier modifier5 = modifier4;
                startRestartGroup = startRestartGroup;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13899getGenericCtaConfirmJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, uiState.getConfirmEnabled(), false, uiState.getOnConfirm(), startRestartGroup, 48, 188);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanUpdatePeriodSuccess$lambda$25;
                        RecurringPlanUpdatePeriodSuccess$lambda$25 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodSuccess$lambda$25(RecurringPlanUpdatePeriodViewmodel.UiState.this, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanUpdatePeriodSuccess$lambda$25;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23(Function0 function0, final RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C144@5285L865:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1124662865, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodSuccess.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:144)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null);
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
            ComposerKt.sourceInformationMarkerStart(composer, 732607017, "C149@5572L74,145@5369L295,158@5917L123,153@5681L455:RecurringPlanUpdatePeriodScreen.kt#14zc68");
            ListItemKt.ListItem(ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.INSTANCE.getLambda$644577661$app_playStoreRelease(), null, null, ComposableLambdaKt.rememberComposableLambda(-676040230, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$20;
                    RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$20 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$20(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$20;
                }
            }, composer, 54), null, null, null, false, composer, 3078, 246);
            ListItemKt.ListItem(ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.INSTANCE.m18306getLambda$1546597338$app_playStoreRelease(), ClickableKt.m687clickableoSLSa3U$default(Modifier.INSTANCE, false, null, null, null, function0, 15, null), null, ComposableLambdaKt.rememberComposableLambda(649929027, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$21;
                    RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$21 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$21(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$21;
                }
            }, composer, 54), null, null, null, true, composer, 12585990, 116);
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
    public static final Unit RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$20(RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C150@5598L26:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-676040230, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodSuccess.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:150)");
            }
            TextKt.m2626Text4IGK_g(uiState.getFrequencyLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodSuccess$lambda$24$lambda$23$lambda$22$lambda$21(RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C159@5943L75:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(649929027, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodSuccess.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:159)");
            }
            TextKt.m2626Text4IGK_g(uiState.getDateLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void BottomSheet(final List<RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry> list, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1408341917);
        ComposerKt.sourceInformation(startRestartGroup, "C(BottomSheet)N(availablePeriods,onDismiss,modifier)179@6627L7,180@6668L995,180@6639L1024:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1408341917, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.BottomSheet (RecurringPlanUpdatePeriodScreen.kt:178)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                BottomSheetContentKt.BottomSheetContent(modifier3, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(100408700, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit BottomSheet$lambda$30;
                        BottomSheet$lambda$30 = RecurringPlanUpdatePeriodScreenKt.BottomSheet$lambda$30(SmithersContext.this, list, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return BottomSheet$lambda$30;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottomSheet$lambda$31;
                        BottomSheet$lambda$31 = RecurringPlanUpdatePeriodScreenKt.BottomSheet$lambda$31(list, function0, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BottomSheet$lambda$31;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheet$lambda$30(SmithersContext smithersContext, List list, final Function0 function0, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C183@6798L10,184@6848L6,181@6678L205,186@6892L10,189@7027L10,190@7080L6,187@6911L208,192@7128L10,194@7148L509:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(100408700, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.BottomSheet.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:181)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16863getRecurringPlanEditScheduleTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
            SpacersKt.Spacer12(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16862getRecurringPlanEditScheduleSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            Composer composer2 = composer;
            SpacersKt.Spacer12(composer2, 0);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -347513090, "C:RecurringPlanUpdatePeriodScreen.kt#14zc68");
            composer2.startReplaceGroup(820074420);
            ComposerKt.sourceInformation(composer2, "*201@7519L96,196@7275L358");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry periodEntry = (RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry) it.next();
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                String title = periodEntry.getTitle();
                String subtitle = periodEntry.getSubtitle();
                StatusIcon.Radio radio = new StatusIcon.Radio(periodEntry.getSelected());
                ComposerKt.sourceInformationMarkerStart(composer2, -574788532, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                boolean changed = composer2.changed(periodEntry) | composer2.changed(function0);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BottomSheet$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26;
                            BottomSheet$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26 = RecurringPlanUpdatePeriodScreenKt.BottomSheet$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry.this, function0);
                            return BottomSheet$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                StepChoiceKt.StepChoice(fillMaxWidth$default, null, title, subtitle, null, radio, null, (Function0) rememberedValue, composer2, (StatusIcon.Radio.$stable << 15) | 6, 82);
                composer2 = composer;
            }
            composer.endReplaceGroup();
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
    public static final Unit BottomSheet$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry periodEntry, Function0 function0) {
        periodEntry.getOnClick().invoke();
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanUpdatePeriodPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2118947256);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanUpdatePeriodPreview)227@8125L142,227@8110L157:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2118947256, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodPreview (RecurringPlanUpdatePeriodScreen.kt:213)");
            }
            startRestartGroup.startReplaceGroup(493821251);
            ComposerKt.sourceInformation(startRestartGroup, "*222@8042L2");
            ArrayList arrayList = new ArrayList(2);
            int i2 = 0;
            while (i2 < 2) {
                String str = "Title " + i2;
                String str2 = "Subtitle " + i2;
                boolean z = i2 == 0;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -160982286, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                arrayList.add(new RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry(str, str2, z, (Function0) rememberedValue));
                i2++;
            }
            startRestartGroup.endReplaceGroup();
            final RecurringPlanUpdatePeriodViewmodel.UiState uiState = new RecurringPlanUpdatePeriodViewmodel.UiState("Frequency", HttpHeaders.DATE, arrayList, true, null, 16, null);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(211538228, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodPreview$lambda$37;
                    RecurringPlanUpdatePeriodPreview$lambda$37 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodPreview$lambda$37(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodPreview$lambda$37;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodPreview$lambda$38;
                    RecurringPlanUpdatePeriodPreview$lambda$38 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodPreview$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodPreview$lambda$38;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodPreview$lambda$37(final RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C228@8151L110,228@8135L126:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(211538228, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodPreview.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:228)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-647757804, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36;
                    RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36(final RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C229@8173L78,229@8165L86:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-647757804, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodPreview.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:229)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1764890192, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36$lambda$35;
                    RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36$lambda$35 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36$lambda$35(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36$lambda$35;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodPreview$lambda$37$lambda$36$lambda$35(RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C230@8191L46:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1764890192, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:230)");
            }
            RecurringPlanUpdatePeriodScreen(EitherKt.right(uiState), null, null, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringPlanUpdatePeriodBottomSheetExpandedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1011940783);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanUpdatePeriodBottomSheetExpandedPreview)252@8748L371,252@8733L386:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1011940783, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodBottomSheetExpandedPreview (RecurringPlanUpdatePeriodScreen.kt:238)");
            }
            startRestartGroup.startReplaceGroup(1812490714);
            ComposerKt.sourceInformation(startRestartGroup, "*247@8665L2");
            ArrayList arrayList = new ArrayList(2);
            int i2 = 0;
            while (i2 < 2) {
                String str = "Title " + i2;
                String str2 = "Subtitle " + i2;
                boolean z = i2 == 0;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 639154681, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                arrayList.add(new RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry(str, str2, z, (Function0) rememberedValue));
                i2++;
            }
            startRestartGroup.endReplaceGroup();
            final RecurringPlanUpdatePeriodViewmodel.UiState uiState = new RecurringPlanUpdatePeriodViewmodel.UiState("Frequency", HttpHeaders.DATE, arrayList, true, null, 16, null);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(466039987, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44;
                    RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$45;
                    RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$45 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$45(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$45;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44(final RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C253@8774L339,253@8758L355:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(466039987, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodBottomSheetExpandedPreview.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:253)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(203413971, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43;
                    RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43(final RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C254@8796L307,254@8788L315:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(203413971, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodBottomSheetExpandedPreview.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:254)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-806600169, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43$lambda$42;
                    RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43$lambda$42 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43$lambda$42(RecurringPlanUpdatePeriodViewmodel.UiState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43$lambda$42;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodBottomSheetExpandedPreview$lambda$44$lambda$43$lambda$42(RecurringPlanUpdatePeriodViewmodel.UiState uiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C257@8915L156,255@8814L275:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-806600169, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodBottomSheetExpandedPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:255)");
            }
            RecurringPlanUpdatePeriodScreen(EitherKt.right(uiState), null, ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Expanded, null, null, true, composer, 3078, 6), composer, ModalBottomSheetState.$stable << 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Either<RecurringPlanUpdatePeriodViewmodel.ErrorState, RecurringPlanUpdatePeriodViewmodel.UiState> RecurringPlanUpdatePeriodRoute$lambda$2(State<? extends Either<RecurringPlanUpdatePeriodViewmodel.ErrorState, RecurringPlanUpdatePeriodViewmodel.UiState>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$12(Either either, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, Composer composer, int i) {
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C*96@3830L57,96@3809L78:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-806360639, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreen.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:86)");
            }
            composer.startReplaceGroup(-1818459853);
            ComposerKt.sourceInformation(composer, "*89@3608L143,87@3503L266");
            if (either.isRight()) {
                List<RecurringPlanUpdatePeriodViewmodel.UiState.PeriodEntry> availablePeriods = ((RecurringPlanUpdatePeriodViewmodel.UiState) ((Either.Right) either).getValue()).getAvailablePeriods();
                ComposerKt.sourceInformationMarkerStart(composer, 151209950, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RecurringPlanUpdatePeriodScreen$lambda$12$lambda$9$lambda$8$lambda$7;
                            RecurringPlanUpdatePeriodScreen$lambda$12$lambda$9$lambda$8$lambda$7 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$12$lambda$9$lambda$8$lambda$7(CoroutineScope.this, modalBottomSheetState);
                            return RecurringPlanUpdatePeriodScreen$lambda$12$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                BottomSheet(availablePeriods, (Function0) rememberedValue, null, composer2, 0, 4);
            } else {
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            if (either.isLeft()) {
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1113727024, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                boolean changedInstance2 = composer2.changedInstance(modalBottomSheetState);
                RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodScreen$2$2$1$1 rememberedValue2 = composer2.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new RecurringPlanUpdatePeriodScreenKt$RecurringPlanUpdatePeriodScreen$2$2$1$1(modalBottomSheetState, null);
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer2, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17(Either either, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, Modifier modifier, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)*128@4894L44,124@4706L250:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(602164930, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreen.<anonymous>.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:111)");
            }
            composer.startReplaceGroup(-1140085811);
            ComposerKt.sourceInformation(composer, "*114@4383L143,112@4279L387");
            if (either.isRight()) {
                RecurringPlanUpdatePeriodViewmodel.UiState uiState = (RecurringPlanUpdatePeriodViewmodel.UiState) ((Either.Right) either).getValue();
                ComposerKt.sourceInformationMarkerStart(composer, -2041962781, "CC(remember):RecurringPlanUpdatePeriodScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17$lambda$15$lambda$14$lambda$13;
                            RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17$lambda$15$lambda$14$lambda$13 = RecurringPlanUpdatePeriodScreenKt.RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17$lambda$15$lambda$14$lambda$13(CoroutineScope.this, modalBottomSheetState);
                            return RecurringPlanUpdatePeriodScreen$lambda$18$lambda$17$lambda$15$lambda$14$lambda$13;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                RecurringPlanUpdatePeriodSuccess(uiState, (Function0) rememberedValue, PaddingKt.padding(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), padding), composer, 0, 0);
            }
            composer.endReplaceGroup();
            if (either.isLeft()) {
                EmptyStateKt.m12026EmptyState8iNrtrE(EmptyStateExtensionsKt.rememberError(EmptyStateData.INSTANCE, null, null, null, null, ((RecurringPlanUpdatePeriodViewmodel.ErrorState) ((Either.Left) either).getValue()).getDismissError(), composer, 6, 15), PaddingKt.m1221padding3ABfNKs(PaddingKt.padding(modifier, padding), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, EmptyStateData.Error.$stable, 4);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
