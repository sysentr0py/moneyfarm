package com.moneyfarm.sections.recurringOrder;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.navigation.BottomSheetNavigator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute;
import defpackage.isNotAttached;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: RecurringOrderDetailsActivity.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Navigation", "", "viewModel", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsViewModel;", "(Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsViewModel;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$12(RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, int i, Composer composer, int i2) {
        Navigation(recurringOrderDetailsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Navigation(final RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1420403593);
        ComposerKt.sourceInformation(startRestartGroup, "C(Navigation)N(viewModel)76@2955L106,80@3093L45,81@3163L43,84@3261L89,88@3390L1679,83@3212L1857:RecurringOrderDetailsActivity.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(recurringOrderDetailsViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1420403593, i2, -1, "com.moneyfarm.sections.recurringOrder.Navigation (RecurringOrderDetailsActivity.kt:75)");
            }
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -791739562, "CC(remember):RecurringOrderDetailsActivity.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, startRestartGroup, 0);
            composer2 = startRestartGroup;
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-491513710, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Navigation$lambda$1;
                    Navigation$lambda$1 = RecurringOrderDetailsActivityKt.Navigation$lambda$1(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Navigation$lambda$1;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1749364507, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Navigation$lambda$11;
                    Navigation$lambda$11 = RecurringOrderDetailsActivityKt.Navigation$lambda$11(NavHostController.this, recurringOrderDetailsViewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return Navigation$lambda$11;
                }
            }, startRestartGroup, 54), composer2, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Navigation$lambda$12;
                    Navigation$lambda$12 = RecurringOrderDetailsActivityKt.Navigation$lambda$12(RecurringOrderDetailsViewModel.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Navigation$lambda$12;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$1(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@3275L65:RecurringOrderDetailsActivity.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491513710, i, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous> (RecurringOrderDetailsActivity.kt:85)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 0, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11(final NavHostController navHostController, final RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@3770L1293,89@3400L1663:RecurringOrderDetailsActivity.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1749364507, i, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous> (RecurringOrderDetailsActivity.kt:89)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableSingletons$RecurringOrderDetailsActivityKt.INSTANCE.m20786getLambda$116424166$app_playStoreRelease(), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1583098285, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Navigation$lambda$11$lambda$10;
                    Navigation$lambda$11$lambda$10 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10(NavHostController.this, recurringOrderDetailsViewModel, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Navigation$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11$lambda$10(final NavHostController navHostController, final RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)101@3872L1181,101@3795L1258:RecurringOrderDetailsActivity.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (composer.changed(padding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1583098285, i2, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous>.<anonymous> (RecurringOrderDetailsActivity.kt:101)");
            }
            RecurringOrderDetailsRoute.Main main = RecurringOrderDetailsRoute.Main.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -939024656, "CC(remember):RecurringOrderDetailsActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(navHostController) | ((i2 & 14) == 4) | composer.changedInstance(recurringOrderDetailsViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8;
                        Navigation$lambda$11$lambda$10$lambda$9$lambda$8 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10$lambda$9$lambda$8(NavHostController.this, padding, recurringOrderDetailsViewModel, (NavGraphBuilder) obj);
                        return Navigation$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, main, null, null, null, null, (Function1) rememberedValue, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8(final NavHostController navHostController, final PaddingValues paddingValues, final RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1059928763, true, new Function4() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$2;
                Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$2 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$2(NavHostController.this, paddingValues, recurringOrderDetailsViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$2;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(RecurringOrderDetailsRoute.Main.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, RecurringOrderDetailsRoute.CancelPrompt.INSTANCE.getRouteTemplate(), (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(-251859682, true, new Function4() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3;
                Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3(NavHostController.this, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3;
            }
        }), 6, (Object) null);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, RecurringOrderDetailsRoute.NextPurchaseEstimate.INSTANCE.getRouteTemplate(), (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(12844359, true, new Function4() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6;
                Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6(NavHostController.this, recurringOrderDetailsViewModel, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6;
            }
        }), 6, (Object) null);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-2078845020, true, new Function4() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(NavHostController.this, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(RecurringOrderDetailsRoute.Cancel.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$2(NavHostController navHostController, PaddingValues paddingValues, RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)103@3956L199:RecurringOrderDetailsActivity.kt#hafpbo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1059928763, i, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsActivity.kt:103)");
        }
        RecurringOrderDetailsMainKt.RecurringOrderDetailsMain(navHostController, paddingValues, recurringOrderDetailsViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$3(NavHostController navHostController, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)110@4279L190:RecurringOrderDetailsActivity.kt#hafpbo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-251859682, i, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsActivity.kt:110)");
        }
        RecurringOrderDetailsCancelPromptSheetKt.m20809RecurringOrderDetailsCancelPromptSheet3mdZQSU(bottomSheet, navHostController, RecurringOrderDetailsRoute.CancelPrompt.INSTANCE.m20824fromNavBackStackEntryLxUi4JE(it), composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6(NavHostController navHostController, final RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)118@4719L110,118@4705L124,116@4601L250:RecurringOrderDetailsActivity.kt#hafpbo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(12844359, i, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsActivity.kt:116)");
        }
        NavHostController navHostController2 = navHostController;
        ComposerKt.sourceInformationMarkerStart(composer, -541468299, "CC(remember):RecurringOrderDetailsActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(recurringOrderDetailsViewModel);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4;
                    Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4 = RecurringOrderDetailsActivityKt.Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4(RecurringOrderDetailsViewModel.this);
                    return Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceableGroup(-1614864554);
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
        composer.startReplaceableGroup(-924953623);
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RecurringOrderNextPurchaseEstimateViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheet(bottomSheet, navHostController2, (RecurringOrderNextPurchaseEstimateViewModel) resolveViewModel, composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4(RecurringOrderDetailsViewModel recurringOrderDetailsViewModel) {
        return ParametersHolderKt.parametersOf(recurringOrderDetailsViewModel.getNextPurchaseEstimateFlow().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Navigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(NavHostController navHostController, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)124@5005L15,124@4954L67:RecurringOrderDetailsActivity.kt#hafpbo");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2078845020, i, -1, "com.moneyfarm.sections.recurringOrder.Navigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsActivity.kt:124)");
        }
        NavHostController navHostController2 = navHostController;
        composer.startReplaceableGroup(-1614864554);
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
        composer.startReplaceableGroup(-924953623);
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(RecurringOrderCancelViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        RecurringOrderCancelScreenKt.RecurringOrderCancelScreen(navHostController2, paddingValues, (RecurringOrderCancelViewModel) resolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
