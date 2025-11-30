package com.moneyfarm.sections.addfunds.recurringPlan;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUiState;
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
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RecurringPlanRootScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aM\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"RecurringPlanRootScreen", "", "productId", "", "viewModel", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel;", "onNavigateToUpdatePeriod", "Lkotlin/Function2;", "", "navigateToSeeMore", "Lkotlin/Function1;", "(Ljava/lang/String;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanRootScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$17(String str, RecurringPlanViewModel recurringPlanViewModel, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        RecurringPlanRootScreen(str, recurringPlanViewModel, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder RecurringPlanRootScreen$lambda$1$lambda$0(String str) {
        return ParametersHolderKt.parametersOf(str);
    }

    public static final void RecurringPlanRootScreen(final String productId, RecurringPlanViewModel recurringPlanViewModel, final Function2<? super String, ? super Integer, Unit> onNavigateToUpdatePeriod, final Function1<? super String, Unit> navigateToSeeMore, Composer composer, final int i, final int i2) {
        int i3;
        RecurringPlanViewModel recurringPlanViewModel2;
        final RecurringPlanViewModel recurringPlanViewModel3;
        final CoroutineScope coroutineScope;
        int i4;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(onNavigateToUpdatePeriod, "onNavigateToUpdatePeriod");
        Intrinsics.checkNotNullParameter(navigateToSeeMore, "navigateToSeeMore");
        Composer startRestartGroup = composer.startRestartGroup(437885776);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanRootScreen)N(productId,viewModel,onNavigateToUpdatePeriod,navigateToSeeMore)36@1561L24,37@1621L29,38@1682L7,39@1721L12,40@1786L44,40@1738L92,43@1872L334,43@1835L371,50@2228L107,55@2374L79,55@2340L113,61@2571L125,61@2534L162,66@2729L155,66@2701L183,76@2939L118,82@3097L785,75@2890L992:RecurringPlanRootScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(productId) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                recurringPlanViewModel2 = recurringPlanViewModel;
                if (startRestartGroup.changedInstance(recurringPlanViewModel2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                recurringPlanViewModel2 = recurringPlanViewModel;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            recurringPlanViewModel2 = recurringPlanViewModel;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onNavigateToUpdatePeriod) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateToSeeMore) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "32@1410L27,32@1396L41");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -98560469, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
                boolean z = (i3 & 14) == 4;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ParametersHolder RecurringPlanRootScreen$lambda$1$lambda$0;
                            RecurringPlanRootScreen$lambda$1$lambda$0 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$1$lambda$0(productId);
                            return RecurringPlanRootScreen$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.startReplaceableGroup(-1614864554);
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(-924953623);
                ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RecurringPlanViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                i3 &= -113;
                recurringPlanViewModel2 = (RecurringPlanViewModel) resolveViewModel;
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(437885776, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen (RecurringPlanRootScreen.kt:35)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = i3;
            final RecurringPlanViewModel recurringPlanViewModel4 = recurringPlanViewModel2;
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(recurringPlanViewModel2.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            startRestartGroup.startReplaceableGroup(-1168520582);
            Scope currentKoinScope2 = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(855682618);
            boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope2);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = Scope.get$default(currentKoinScope2, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            AppRouter appRouter = (AppRouter) rememberedValue3;
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -98548420, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(recurringPlanViewModel4);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RecurringPlanRootScreen$lambda$4$lambda$3;
                        RecurringPlanRootScreen$lambda$4$lambda$3 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$4$lambda$3(RecurringPlanViewModel.this);
                        return RecurringPlanRootScreen$lambda$4$lambda$3;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) rememberedValue4, startRestartGroup, 6, 2);
            Flow<RecurringPlanEffect> effects = recurringPlanViewModel4.getEffects();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -98545378, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(context) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                coroutineScope = coroutineScope2;
                rememberedValue5 = (Function2) new RecurringPlanRootScreenKt$RecurringPlanRootScreen$3$1(appRouter, context, onNavigateToUpdatePeriod, navigateToSeeMore, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            } else {
                coroutineScope = coroutineScope2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectHandlerKt.handleFlowEffects(effects, (Function2) rememberedValue5, startRestartGroup, 0);
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            boolean isVisible = rememberModalBottomSheetState.isVisible();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -98529569, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(coroutineScope) | startRestartGroup.changedInstance(rememberModalBottomSheetState);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RecurringPlanRootScreen$lambda$7$lambda$6;
                        RecurringPlanRootScreen$lambda$7$lambda$6 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$7$lambda$6(CoroutineScope.this, rememberModalBottomSheetState);
                        return RecurringPlanRootScreen$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(isVisible, (Function0) rememberedValue6, startRestartGroup, 0, 0);
            RecurringPlanUiState RecurringPlanRootScreen$lambda$2 = RecurringPlanRootScreen$lambda$2(collectAsStateWithLifecycle);
            RecurringPlanUiState.Success success = RecurringPlanRootScreen$lambda$2 instanceof RecurringPlanUiState.Success ? (RecurringPlanUiState.Success) RecurringPlanRootScreen$lambda$2 : null;
            final RecurringPlanUiState.Success.BottomSheet bottomSheet = success != null ? success.getBottomSheet() : null;
            Boolean valueOf = Boolean.valueOf(rememberModalBottomSheetState.isVisible());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -98523219, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance4 = startRestartGroup.changedInstance(rememberModalBottomSheetState) | startRestartGroup.changedInstance(recurringPlanViewModel4);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = (Function2) new RecurringPlanRootScreenKt$RecurringPlanRootScreen$5$1(rememberModalBottomSheetState, recurringPlanViewModel4, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -98518133, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(bottomSheet) | startRestartGroup.changedInstance(rememberModalBottomSheetState);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = (Function2) new RecurringPlanRootScreenKt$RecurringPlanRootScreen$6$1(bottomSheet, rememberModalBottomSheetState, null);
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(bottomSheet, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, 0);
            recurringPlanViewModel3 = recurringPlanViewModel4;
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(1390775833, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanRootScreen$lambda$10;
                    RecurringPlanRootScreen$lambda$10 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$10(RecurringPlanUiState.Success.BottomSheet.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanRootScreen$lambda$10;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-558906782, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanRootScreen$lambda$16;
                    RecurringPlanRootScreen$lambda$16 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$16(RecurringPlanViewModel.this, collectAsStateWithLifecycle, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanRootScreen$lambda$16;
                }
            }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            recurringPlanViewModel3 = recurringPlanViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanRootScreen$lambda$17;
                    RecurringPlanRootScreen$lambda$17 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$17(productId, recurringPlanViewModel3, onNavigateToUpdatePeriod, navigateToSeeMore, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanRootScreen$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$4$lambda$3(RecurringPlanViewModel recurringPlanViewModel) {
        recurringPlanViewModel.fetchInitialData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$7$lambda$6(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RecurringPlanRootScreenKt$RecurringPlanRootScreen$4$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$10(RecurringPlanUiState.Success.BottomSheet bottomSheet, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:RecurringPlanRootScreen.kt#14zc68");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1390775833, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous> (RecurringPlanRootScreen.kt:77)");
            }
            if (bottomSheet != null) {
                composer.startReplaceGroup(-946622780);
                ComposerKt.sourceInformation(composer, "78@2996L37");
                RecurringPlanBottomSheetKt.RecurringPlanBottomSheet(bottomSheet, null, composer, 0, 2);
            } else {
                composer.startReplaceGroup(-949580087);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$16(final RecurringPlanViewModel recurringPlanViewModel, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@3461L415,83@3107L769:RecurringPlanRootScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-558906782, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous> (RecurringPlanRootScreen.kt:83)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableSingletons$RecurringPlanRootScreenKt.INSTANCE.m18302getLambda$1672702559$app_playStoreRelease(), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(621714330, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringPlanRootScreen$lambda$16$lambda$15;
                    RecurringPlanRootScreen$lambda$16$lambda$15 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$16$lambda$15(RecurringPlanViewModel.this, state, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringPlanRootScreen$lambda$16$lambda$15;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$16$lambda$15(final RecurringPlanViewModel recurringPlanViewModel, State state, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)98@3573L27,99@3631L29,101@3755L97,96@3487L379:RecurringPlanRootScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i |= composer.changed(padding) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621714330, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreen.<anonymous>.<anonymous> (RecurringPlanRootScreen.kt:96)");
            }
            RecurringPlanUiState RecurringPlanRootScreen$lambda$2 = RecurringPlanRootScreen$lambda$2(state);
            ComposerKt.sourceInformationMarkerStart(composer, 467020597, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(recurringPlanViewModel);
            RecurringPlanRootScreenKt$RecurringPlanRootScreen$8$1$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new RecurringPlanRootScreenKt$RecurringPlanRootScreen$8$1$1$1(recurringPlanViewModel);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 467022455, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(recurringPlanViewModel);
            RecurringPlanRootScreenKt$RecurringPlanRootScreen$8$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new RecurringPlanRootScreenKt$RecurringPlanRootScreen$8$1$2$1(recurringPlanViewModel);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
            Function0 function0 = (Function0) kFunction;
            Function0 function02 = (Function0) ((KFunction) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composer, 467026491, "CC(remember):RecurringPlanRootScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(recurringPlanViewModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanRootScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RecurringPlanRootScreen$lambda$16$lambda$15$lambda$14$lambda$13;
                        RecurringPlanRootScreen$lambda$16$lambda$15$lambda$14$lambda$13 = RecurringPlanRootScreenKt.RecurringPlanRootScreen$lambda$16$lambda$15$lambda$14$lambda$13(RecurringPlanViewModel.this);
                        return RecurringPlanRootScreen$lambda$16$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringPlanScreenKt.RecurringPlanGeneralScreen(RecurringPlanRootScreen$lambda$2, padding2, function0, function02, (Function0) rememberedValue3, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanRootScreen$lambda$16$lambda$15$lambda$14$lambda$13(RecurringPlanViewModel recurringPlanViewModel) {
        recurringPlanViewModel.onIntent$app_playStoreRelease(RecurringPlanIntent.NavigateToSeeMore.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final RecurringPlanUiState RecurringPlanRootScreen$lambda$2(State<? extends RecurringPlanUiState> state) {
        return state.getValue();
    }
}
