package com.moneyfarm.sections.addfunds.recurringPlan;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.paging.LoadState;
import androidx.paging.LoadStates;
import androidx.paging.PagingData;
import androidx.paging.compose.LazyFoundationExtensionsKt;
import androidx.paging.compose.LazyPagingItems;
import androidx.paging.compose.LazyPagingItemsKt;
import com.moneyfarm.R;
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreState;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import com.moneyfarm.sections.addfunds.recurringPlan.composable.ActivityItemContentKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RecurringMoreDetailScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a-\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0013²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"RecurringMoreDetailScreen", "", "route", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$RecurringMoreDetails;", "viewmodel", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringMoreDetailViewModel;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringRoutes$RecurringMoreDetails;Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringMoreDetailViewModel;Landroidx/compose/runtime/Composer;II)V", "RecurringMoreDetailLayout", "state", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringMoreState;", "modifier", "Landroidx/compose/ui/Modifier;", "onReload", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringMoreState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "RecurringMoreDetailLayoutPreview", "(Landroidx/compose/runtime/Composer;I)V", "RecurringMoreDetailLayoutLoadingPreview", "RecurringMoreDetailLayoutErrorPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringMoreDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayout$lambda$16(RecurringMoreState recurringMoreState, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        RecurringMoreDetailLayout(recurringMoreState, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutErrorPreview$lambda$74(int i, Composer composer, int i2) {
        RecurringMoreDetailLayoutErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutLoadingPreview$lambda$68(int i, Composer composer, int i2) {
        RecurringMoreDetailLayoutLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutPreview$lambda$62(int i, Composer composer, int i2) {
        RecurringMoreDetailLayoutPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailScreen$lambda$8(RecurringRoutes.RecurringMoreDetails recurringMoreDetails, RecurringMoreDetailViewModel recurringMoreDetailViewModel, int i, int i2, Composer composer, int i3) {
        RecurringMoreDetailScreen(recurringMoreDetails, recurringMoreDetailViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder RecurringMoreDetailScreen$lambda$1$lambda$0(RecurringRoutes.RecurringMoreDetails recurringMoreDetails) {
        return ParametersHolderKt.parametersOf(recurringMoreDetails);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringMoreDetailScreen(final RecurringRoutes.RecurringMoreDetails route, RecurringMoreDetailViewModel recurringMoreDetailViewModel, Composer composer, final int i, final int i2) {
        int i3;
        RecurringMoreDetailViewModel recurringMoreDetailViewModel2;
        final RecurringMoreDetailViewModel recurringMoreDetailViewModel3;
        boolean changedInstance;
        Object rememberedValue;
        boolean changed;
        Object rememberedValue2;
        boolean changedInstance2;
        Object rememberedValue3;
        Object rememberedValue4;
        int i4;
        Intrinsics.checkNotNullParameter(route, "route");
        Composer startRestartGroup = composer.startRestartGroup(-1355018319);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringMoreDetailScreen)N(route,viewmodel)49@2136L44,49@2088L92,52@2212L7,53@2251L12,54@2305L258,54@2268L295,63@2600L29,65@2668L2,65@2635L35:RecurringMoreDetailScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(route) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                recurringMoreDetailViewModel2 = recurringMoreDetailViewModel;
                if (startRestartGroup.changedInstance(recurringMoreDetailViewModel2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                recurringMoreDetailViewModel2 = recurringMoreDetailViewModel;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            recurringMoreDetailViewModel2 = recurringMoreDetailViewModel;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "45@2044L35,45@2030L49");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797508972, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
                boolean z = (i3 & 14) == 4;
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (z || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ParametersHolder RecurringMoreDetailScreen$lambda$1$lambda$0;
                            RecurringMoreDetailScreen$lambda$1$lambda$0 = RecurringMoreDetailScreenKt.RecurringMoreDetailScreen$lambda$1$lambda$0(RecurringRoutes.RecurringMoreDetails.this);
                            return RecurringMoreDetailScreen$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                Function0 function0 = (Function0) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.startReplaceableGroup(-1614864554);
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(-924953623);
                ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RecurringMoreDetailViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                i3 &= -113;
                recurringMoreDetailViewModel3 = (RecurringMoreDetailViewModel) resolveViewModel;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1355018319, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreen (RecurringMoreDetailScreen.kt:48)");
                }
                Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797506019, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
                changedInstance = startRestartGroup.changedInstance(recurringMoreDetailViewModel3);
                rememberedValue = startRestartGroup.rememberedValue();
                if (!changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RecurringMoreDetailScreen$lambda$3$lambda$2;
                            RecurringMoreDetailScreen$lambda$3$lambda$2 = RecurringMoreDetailScreenKt.RecurringMoreDetailScreen$lambda$3$lambda$2(RecurringMoreDetailViewModel.this);
                            return RecurringMoreDetailScreen$lambda$3$lambda$2;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) rememberedValue, startRestartGroup, 6, 2);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Context context = (Context) consume;
                startRestartGroup.startReplaceableGroup(-1168520582);
                Scope currentKoinScope2 = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(855682618);
                changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope2);
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (!changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = Scope.get$default(currentKoinScope2, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                AppRouter appRouter = (AppRouter) rememberedValue2;
                Flow<RecurringPlanEffect> effects = recurringMoreDetailViewModel3.getEffects();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797500397, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
                changedInstance2 = startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(context);
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (!changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = (Function2) new RecurringMoreDetailScreenKt$RecurringMoreDetailScreen$3$1(appRouter, context, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectHandlerKt.handleFlowEffects(effects, (Function2) rememberedValue3, startRestartGroup, 0);
                State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(recurringMoreDetailViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                startRestartGroup = startRestartGroup;
                RecurringMoreState RecurringMoreDetailScreen$lambda$5 = RecurringMoreDetailScreen$lambda$5(collectAsStateWithLifecycle);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797489037, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
                rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                RecurringMoreDetailLayout(RecurringMoreDetailScreen$lambda$5, null, (Function0) rememberedValue4, startRestartGroup, 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            recurringMoreDetailViewModel3 = recurringMoreDetailViewModel2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797506019, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            changedInstance = startRestartGroup.changedInstance(recurringMoreDetailViewModel3);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit RecurringMoreDetailScreen$lambda$3$lambda$2;
                    RecurringMoreDetailScreen$lambda$3$lambda$2 = RecurringMoreDetailScreenKt.RecurringMoreDetailScreen$lambda$3$lambda$2(RecurringMoreDetailViewModel.this);
                    return RecurringMoreDetailScreen$lambda$3$lambda$2;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LifecycleEffectKt.LifecycleEventEffect(event2, null, (Function0) rememberedValue, startRestartGroup, 6, 2);
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context2 = (Context) consume2;
            startRestartGroup.startReplaceableGroup(-1168520582);
            Scope currentKoinScope22 = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(855682618);
            changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope22);
            rememberedValue2 = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue2 = Scope.get$default(currentKoinScope22, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
            startRestartGroup.updateRememberedValue(rememberedValue2);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            AppRouter appRouter2 = (AppRouter) rememberedValue2;
            Flow<RecurringPlanEffect> effects2 = recurringMoreDetailViewModel3.getEffects();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797500397, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            changedInstance2 = startRestartGroup.changedInstance(appRouter2) | startRestartGroup.changedInstance(context2);
            rememberedValue3 = startRestartGroup.rememberedValue();
            if (!changedInstance2) {
            }
            rememberedValue3 = (Function2) new RecurringMoreDetailScreenKt$RecurringMoreDetailScreen$3$1(appRouter2, context2, null);
            startRestartGroup.updateRememberedValue(rememberedValue3);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectHandlerKt.handleFlowEffects(effects2, (Function2) rememberedValue3, startRestartGroup, 0);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(recurringMoreDetailViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            startRestartGroup = startRestartGroup;
            RecurringMoreState RecurringMoreDetailScreen$lambda$52 = RecurringMoreDetailScreen$lambda$5(collectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -797489037, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringMoreDetailLayout(RecurringMoreDetailScreen$lambda$52, null, (Function0) rememberedValue4, startRestartGroup, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            recurringMoreDetailViewModel3 = recurringMoreDetailViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailScreen$lambda$8;
                    RecurringMoreDetailScreen$lambda$8 = RecurringMoreDetailScreenKt.RecurringMoreDetailScreen$lambda$8(RecurringRoutes.RecurringMoreDetails.this, recurringMoreDetailViewModel3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailScreen$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailScreen$lambda$3$lambda$2(RecurringMoreDetailViewModel recurringMoreDetailViewModel) {
        recurringMoreDetailViewModel.fetchInitialData();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RecurringMoreDetailLayout(final RecurringMoreState recurringMoreState, Modifier modifier, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-181265504);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringMoreDetailLayout)N(state,modifier,onReload)78@3069L1461,70@2810L1720:RecurringMoreDetailScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(recurringMoreState) : startRestartGroup.changedInstance(recurringMoreState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
            }
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                final Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-181265504, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayout (RecurringMoreDetailScreen.kt:69)");
                }
                Modifier modifier4 = companion;
                composer2 = startRestartGroup;
                MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableSingletons$RecurringMoreDetailScreenKt.INSTANCE.getLambda$287748289$app_playStoreRelease(), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1799434904, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit RecurringMoreDetailLayout$lambda$15;
                        RecurringMoreDetailLayout$lambda$15 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayout$lambda$15(RecurringMoreState.this, companion, function0, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return RecurringMoreDetailLayout$lambda$15;
                    }
                }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringMoreDetailLayout$lambda$16;
                        RecurringMoreDetailLayout$lambda$16 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayout$lambda$16(RecurringMoreState.this, modifier3, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringMoreDetailLayout$lambda$16;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayout$lambda$15(RecurringMoreState recurringMoreState, Modifier modifier, Function0 function0, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)79@3113L7:RecurringMoreDetailScreen.kt#14zc68");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1799434904, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayout.<anonymous> (RecurringMoreDetailScreen.kt:79)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            if (recurringMoreState instanceof RecurringMoreState.Data) {
                composer.startReplaceGroup(-1478268836);
                ComposerKt.sourceInformation(composer, "83@3232L26,84@3404L343,84@3275L472");
                final LazyPagingItems collectAsLazyPagingItems = LazyPagingItemsKt.collectAsLazyPagingItems(((RecurringMoreState.Data) recurringMoreState).getProviders(), null, composer, 0, 1);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1614888607, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(collectAsLazyPagingItems) | ((i2 & 14) == 4);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12;
                            RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12(LazyPagingItems.this, padding, (LazyListScope) obj);
                            return RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ActivityItemContentKt.ActivityItemCardPaginated(m1225paddingqDBjuR0$default, (Function1) rememberedValue, composer, 0, 0);
                composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(recurringMoreState, RecurringMoreState.Loading.INSTANCE)) {
                composer.startReplaceGroup(1614901291);
                ComposerKt.sourceInformation(composer, "96@3805L195");
                Modifier then = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, then);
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
                Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 690096903, "C100@3959L27:RecurringMoreDetailScreen.kt#14zc68");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                if (!(recurringMoreState instanceof RecurringMoreState.Error)) {
                    composer.startReplaceGroup(1614880890);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-1477420955);
                ComposerKt.sourceInformation(composer, "103@4045L469");
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), function0, 1, null), modifier.then(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM())), 0, composer, EmptyStateData.Error.$stable, 4);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12(final LazyPagingItems lazyPagingItems, final PaddingValues paddingValues, LazyListScope ActivityItemCardPaginated) {
        Intrinsics.checkNotNullParameter(ActivityItemCardPaginated, "$this$ActivityItemCardPaginated");
        LazyListScope.items$default(ActivityItemCardPaginated, lazyPagingItems.getItemCount(), LazyFoundationExtensionsKt.itemKey(lazyPagingItems, new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$9;
                RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$9 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$9((BasicInvestmentListItem) obj);
                return RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$9;
            }
        }), null, ComposableLambdaKt.composableLambdaInstance(-1999557249, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$11;
                RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$11 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$11(LazyPagingItems.this, paddingValues, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$11;
            }
        }), 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$9(BasicInvestmentListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayout$lambda$15$lambda$13$lambda$12$lambda$11(LazyPagingItems lazyPagingItems, PaddingValues paddingValues, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index):RecurringMoreDetailScreen.kt#14zc68");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999557249, i2, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:89)");
            }
            BasicInvestmentListItem basicInvestmentListItem = (BasicInvestmentListItem) lazyPagingItems.get(i);
            if (basicInvestmentListItem == null) {
                composer.startReplaceGroup(-1908525739);
            } else {
                composer.startReplaceGroup(-1908525738);
                ComposerKt.sourceInformation(composer, "*90@3632L49");
                RecurringPlanScreenKt.InstrumentListItem(basicInvestmentListItem, PaddingKt.padding(Modifier.INSTANCE, paddingValues), composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringMoreDetailLayoutPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1156763832);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringMoreDetailLayoutPreview)121@4756L2,122@4860L2,123@4965L2,124@5070L2,125@5178L2,126@5281L2,127@5387L2,128@5492L2,129@5594L2,130@5698L2,131@5801L2,132@5910L2,133@6014L2,134@6123L2,135@6226L2,136@6332L2,137@6435L2,138@6541L2,139@6646L2,140@6751L2,155@7198L133,155@7183L148:RecurringMoreDetailScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156763832, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutPreview (RecurringMoreDetailScreen.kt:119)");
            }
            BasicInvestmentListItem[] basicInvestmentListItemArr = new BasicInvestmentListItem[20];
            int i2 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746494218, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda14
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
            basicInvestmentListItemArr[0] = new BasicInvestmentListItem("Tesla", "", i2, "20$", (Function0) rememberedValue);
            int i3 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746497546, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda26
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
            basicInvestmentListItemArr[1] = new BasicInvestmentListItem("Apple", "", i3, "35$", (Function0) rememberedValue2);
            int i4 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746500906, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[2] = new BasicInvestmentListItem("Amazon", "", i4, "42$", (Function0) rememberedValue3);
            int i5 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746504266, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[3] = new BasicInvestmentListItem("Google", "", i5, "50$", (Function0) rememberedValue4);
            int i6 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746507722, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[4] = new BasicInvestmentListItem("Microsoft", "", i6, "55$", (Function0) rememberedValue5);
            int i7 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746511018, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[5] = new BasicInvestmentListItem("Meta", "", i7, "33$", (Function0) rememberedValue6);
            int i8 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746514410, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[6] = new BasicInvestmentListItem("Netflix", "", i8, "29$", (Function0) rememberedValue7);
            int i9 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746517770, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[7] = new BasicInvestmentListItem("Nvidia", "", i9, "60$", (Function0) rememberedValue8);
            int i10 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746521034, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[8] = new BasicInvestmentListItem("AMD", "", i10, "22$", (Function0) rememberedValue9);
            int i11 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746524362, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[9] = new BasicInvestmentListItem("Intel", "", i11, "18$", (Function0) rememberedValue10);
            int i12 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746527658, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue11 = startRestartGroup.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[10] = new BasicInvestmentListItem("Visa", "", i12, "40$", (Function0) rememberedValue11);
            int i13 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746531146, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue12 = startRestartGroup.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[11] = new BasicInvestmentListItem("Mastercard", "", i13, "45$", (Function0) rememberedValue12);
            int i14 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746534474, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue13 = startRestartGroup.rememberedValue();
            if (rememberedValue13 == Composer.INSTANCE.getEmpty()) {
                rememberedValue13 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[12] = new BasicInvestmentListItem("Adobe", "", i14, "48$", (Function0) rememberedValue13);
            int i15 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746537962, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue14 = startRestartGroup.rememberedValue();
            if (rememberedValue14 == Composer.INSTANCE.getEmpty()) {
                rememberedValue14 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[13] = new BasicInvestmentListItem("Salesforce", "", i15, "38$", (Function0) rememberedValue14);
            int i16 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746541258, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue15 = startRestartGroup.rememberedValue();
            if (rememberedValue15 == Composer.INSTANCE.getEmpty()) {
                rememberedValue15 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[14] = new BasicInvestmentListItem("Uber", "", i16, "27$", (Function0) rememberedValue15);
            int i17 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746544650, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue16 = startRestartGroup.rememberedValue();
            if (rememberedValue16 == Composer.INSTANCE.getEmpty()) {
                rememberedValue16 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue16);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[15] = new BasicInvestmentListItem("Spotify", "", i17, "26$", (Function0) rememberedValue16);
            int i18 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746547946, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue17 = startRestartGroup.rememberedValue();
            if (rememberedValue17 == Composer.INSTANCE.getEmpty()) {
                rememberedValue17 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[16] = new BasicInvestmentListItem("Snap", "", i18, "15$", (Function0) rememberedValue17);
            int i19 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746551338, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue18 = startRestartGroup.rememberedValue();
            if (rememberedValue18 == Composer.INSTANCE.getEmpty()) {
                rememberedValue18 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue18);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[17] = new BasicInvestmentListItem("Twitter", "", i19, "19$", (Function0) rememberedValue18);
            int i20 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746554698, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue19 = startRestartGroup.rememberedValue();
            if (rememberedValue19 == Composer.INSTANCE.getEmpty()) {
                rememberedValue19 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue19);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[18] = new BasicInvestmentListItem("PayPal", "", i20, "30$", (Function0) rememberedValue19);
            int i21 = R.drawable.ic_placeholder_stock;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746558058, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue20 = startRestartGroup.rememberedValue();
            if (rememberedValue20 == Composer.INSTANCE.getEmpty()) {
                rememberedValue20 = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue20);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            basicInvestmentListItemArr[19] = new BasicInvestmentListItem("Square", "", i21, "25$", (Function0) rememberedValue20);
            final RecurringMoreState.Data data = new RecurringMoreState.Data(FlowKt.flowOf(PagingData.Companion.from$default(PagingData.INSTANCE, CollectionsKt.listOf((Object[]) basicInvestmentListItemArr), new LoadStates(new LoadState.NotLoading(false), new LoadState.NotLoading(false), new LoadState.NotLoading(false)), null, 4, null)));
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(129022916, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutPreview$lambda$61;
                    RecurringMoreDetailLayoutPreview$lambda$61 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutPreview$lambda$61(RecurringMoreState.Data.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutPreview$lambda$61;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutPreview$lambda$62;
                    RecurringMoreDetailLayoutPreview$lambda$62 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutPreview$lambda$62(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutPreview$lambda$62;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutPreview$lambda$61(final RecurringMoreState.Data data, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C156@7224L101,156@7208L117:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(129022916, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutPreview.<anonymous> (RecurringMoreDetailScreen.kt:156)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1585287844, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutPreview$lambda$61$lambda$60;
                    RecurringMoreDetailLayoutPreview$lambda$61$lambda$60 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutPreview$lambda$61$lambda$60(RecurringMoreState.Data.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutPreview$lambda$61$lambda$60;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutPreview$lambda$61$lambda$60(final RecurringMoreState.Data data, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C157@7246L69,157@7238L77:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1585287844, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutPreview.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:157)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(255329760, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutPreview$lambda$61$lambda$60$lambda$59;
                    RecurringMoreDetailLayoutPreview$lambda$61$lambda$60$lambda$59 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutPreview$lambda$61$lambda$60$lambda$59(RecurringMoreState.Data.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutPreview$lambda$61$lambda$60$lambda$59;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutPreview$lambda$61$lambda$60$lambda$59(RecurringMoreState.Data data, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C158@7299L2,158@7264L37:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(255329760, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutPreview.<anonymous>.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:158)");
            }
            RecurringMoreState.Data data2 = data;
            ComposerKt.sourceInformationMarkerStart(composer, 558765186, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringMoreDetailLayout(data2, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringMoreDetailLayoutLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1793808246);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringMoreDetailLayoutLoadingPreview)169@7496L133,169@7481L148:RecurringMoreDetailScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1793808246, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutLoadingPreview (RecurringMoreDetailScreen.kt:167)");
            }
            final RecurringMoreState.Loading loading = RecurringMoreState.Loading.INSTANCE;
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-793945970, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutLoadingPreview$lambda$67;
                    RecurringMoreDetailLayoutLoadingPreview$lambda$67 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutLoadingPreview$lambda$67(RecurringMoreState.Loading.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutLoadingPreview$lambda$67;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutLoadingPreview$lambda$68;
                    RecurringMoreDetailLayoutLoadingPreview$lambda$68 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutLoadingPreview$lambda$68(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutLoadingPreview$lambda$68;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutLoadingPreview$lambda$67(final RecurringMoreState.Loading loading, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C170@7522L101,170@7506L117:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-793945970, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutLoadingPreview.<anonymous> (RecurringMoreDetailScreen.kt:170)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1662319186, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66;
                    RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66(RecurringMoreState.Loading.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66(final RecurringMoreState.Loading loading, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C171@7544L69,171@7536L77:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1662319186, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutLoadingPreview.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:171)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(115324658, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66$lambda$65;
                    RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66$lambda$65 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66$lambda$65(RecurringMoreState.Loading.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66$lambda$65;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutLoadingPreview$lambda$67$lambda$66$lambda$65(RecurringMoreState.Loading loading, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@7597L2,172@7562L37:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(115324658, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutLoadingPreview.<anonymous>.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:172)");
            }
            RecurringMoreState.Loading loading2 = loading;
            ComposerKt.sourceInformationMarkerStart(composer, -842151660, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringMoreDetailLayout(loading2, null, (Function0) rememberedValue, composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringMoreDetailLayoutErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2135414014);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringMoreDetailLayoutErrorPreview)183@7816L133,183@7801L148:RecurringMoreDetailScreen.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2135414014, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutErrorPreview (RecurringMoreDetailScreen.kt:181)");
            }
            final RecurringMoreState.Error error = new RecurringMoreState.Error(MfErrorEntity.EmptyError.INSTANCE);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1519695362, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutErrorPreview$lambda$73;
                    RecurringMoreDetailLayoutErrorPreview$lambda$73 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutErrorPreview$lambda$73(RecurringMoreState.Error.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutErrorPreview$lambda$73;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutErrorPreview$lambda$74;
                    RecurringMoreDetailLayoutErrorPreview$lambda$74 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutErrorPreview$lambda$74(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutErrorPreview$lambda$74;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutErrorPreview$lambda$73(final RecurringMoreState.Error error, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C184@7842L101,184@7826L117:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1519695362, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutErrorPreview.<anonymous> (RecurringMoreDetailScreen.kt:184)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(245050146, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72;
                    RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72(RecurringMoreState.Error.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72(final RecurringMoreState.Error error, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C185@7864L69,185@7856L77:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(245050146, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutErrorPreview.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:185)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1708350822, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72$lambda$71;
                    RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72$lambda$71 = RecurringMoreDetailScreenKt.RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72$lambda$71(RecurringMoreState.Error.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72$lambda$71;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringMoreDetailLayoutErrorPreview$lambda$73$lambda$72$lambda$71(RecurringMoreState.Error error, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C186@7917L2,186@7882L37:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1708350822, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailLayoutErrorPreview.<anonymous>.<anonymous>.<anonymous> (RecurringMoreDetailScreen.kt:186)");
            }
            RecurringMoreState.Error error2 = error;
            ComposerKt.sourceInformationMarkerStart(composer, 1047634568, "CC(remember):RecurringMoreDetailScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RecurringMoreDetailLayout(error2, null, (Function0) rememberedValue, composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final RecurringMoreState RecurringMoreDetailScreen$lambda$5(State<? extends RecurringMoreState> state) {
        return state.getValue();
    }
}
