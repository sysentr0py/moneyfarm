package com.moneyfarm.sections.disinvestment.composables;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.navigation.BottomSheetNavigator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.disinvestment.DisinvestmentRoute;
import com.moneyfarm.sections.disinvestment.DisinvestmentViewModel;
import com.moneyfarm.sections.disinvestment.copies.DisinvestmentCopies;
import com.moneyfarm.sections.disinvestment.models.Reason;
import com.moneyfarm.sections.disinvestment.tracking.DisinvestmentTracking;
import defpackage.isNotAttached;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DisinvestmentScreen.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"DisinvestmentScreen", "", "viewModel", "Lcom/moneyfarm/sections/disinvestment/DisinvestmentViewModel;", "setLoading", "Lkotlin/Function1;", "", "(Lcom/moneyfarm/sections/disinvestment/DisinvestmentViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "hasBackStack", "onTrackPrevious", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DisinvestmentScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$33(DisinvestmentViewModel disinvestmentViewModel, Function1 function1, int i, Composer composer, int i2) {
        DisinvestmentScreen(disinvestmentViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DisinvestmentScreen(final DisinvestmentViewModel viewModel, final Function1<? super Boolean, Unit> setLoading, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(setLoading, "setLoading");
        Composer startRestartGroup = composer.startRestartGroup(-101251130);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisinvestmentScreen)N(viewModel,setLoading)46@2285L7,47@2335L121,51@2488L45,52@2558L43,53@2626L34,54@2688L42,55@2781L301,65@3137L275,75@3452L3898,64@3088L4262:DisinvestmentScreen.kt#vmrg1q");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-101251130, i2, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen (DisinvestmentScreen.kt:45)");
            }
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            final ComponentActivity componentActivity = (ComponentActivity) consume;
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1481922803, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1481927208, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1481929200, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1481932435, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new NavController.OnDestinationChangedListener() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda2
                    @Override // androidx.navigation.NavController.OnDestinationChangedListener
                    public final void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle) {
                        DisinvestmentScreenKt.DisinvestmentScreen$lambda$8$lambda$7(MutableState.this, navController, navDestination, bundle);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            rememberNavController.addOnDestinationChangedListener((NavController.OnDestinationChangedListener) rememberedValue4);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(227882831, true, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentScreen$lambda$9;
                    DisinvestmentScreen$lambda$9 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$9(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentScreen$lambda$9;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1470904232, true, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentScreen$lambda$32;
                    DisinvestmentScreen$lambda$32 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32(DisinvestmentViewModel.this, componentActivity, rememberNavController, mutableState, mutableState2, rememberModalBottomSheetState, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentScreen$lambda$32;
                }
            }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentScreen$lambda$33;
                    DisinvestmentScreen$lambda$33 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$33(DisinvestmentViewModel.this, setLoading, i, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentScreen$lambda$33;
                }
            });
        }
    }

    private static final boolean DisinvestmentScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void DisinvestmentScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisinvestmentScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DisinvestmentScreen$lambda$8$lambda$7(MutableState mutableState, NavController controller, NavDestination destination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (Intrinsics.areEqual(destination.getRoute(), DisinvestmentRoute.BottomsheetCloseConfirmation.ROUTE)) {
            return;
        }
        DisinvestmentScreen$lambda$3(mutableState, controller.getPreviousBackStackEntry() != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$9(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@3151L251:DisinvestmentScreen.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(227882831, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous> (DisinvestmentScreen.kt:66)");
            }
            BottomSheetContentKt.BottomSheetContent(null, PaddingKt.m1218PaddingValuesa9UjIt4$default(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 10, null), null, null, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 0, 29);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32(final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, final NavHostController navHostController, final MutableState mutableState, final MutableState mutableState2, final ModalBottomSheetState modalBottomSheetState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@3495L1290,104@4796L2548,76@3462L3882:DisinvestmentScreen.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1470904232, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous> (DisinvestmentScreen.kt:76)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-424241961, true, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentScreen$lambda$32$lambda$19;
                    DisinvestmentScreen$lambda$32$lambda$19 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$19(DisinvestmentViewModel.this, componentActivity, navHostController, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentScreen$lambda$32$lambda$19;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1788435344, true, new Function3() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DisinvestmentScreen$lambda$32$lambda$31;
                    DisinvestmentScreen$lambda$32$lambda$31 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31(NavHostController.this, disinvestmentViewModel, componentActivity, modalBottomSheetState, mutableState2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DisinvestmentScreen$lambda$32$lambda$31;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$19(final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, final NavHostController navHostController, final MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3633L788,96@4453L300,78@3513L1258:DisinvestmentScreen.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-424241961, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous> (DisinvestmentScreen.kt:78)");
            }
            MfToolbarKt.MfToolbar(ComposableSingletons$DisinvestmentScreenKt.INSTANCE.getLambda$251447566$app_playStoreRelease(), null, null, false, ComposableLambdaKt.rememberComposableLambda(-2104972406, true, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$15;
                    DisinvestmentScreen$lambda$32$lambda$19$lambda$15 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$19$lambda$15(DisinvestmentViewModel.this, componentActivity, navHostController, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentScreen$lambda$32$lambda$19$lambda$15;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-343182975, true, new Function3() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$18;
                    DisinvestmentScreen$lambda$32$lambda$19$lambda$18 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$19$lambda$18(DisinvestmentViewModel.this, componentActivity, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return DisinvestmentScreen$lambda$32$lambda$19$lambda$18;
                }
            }, composer, 54), null, composer, 221190, 78);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$15(final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, final NavHostController navHostController, MutableState mutableState, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:DisinvestmentScreen.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2104972406, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous>.<anonymous> (DisinvestmentScreen.kt:81)");
            }
            if (DisinvestmentScreen$lambda$2(mutableState)) {
                composer.startReplaceGroup(1584598420);
                ComposerKt.sourceInformation(composer, "83@3761L206,82@3707L364");
                ComposerKt.sourceInformationMarkerStart(composer, 51118552, "CC(remember):DisinvestmentScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(disinvestmentViewModel) | composer.changedInstance(componentActivity);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$12$lambda$11;
                            DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$12$lambda$11 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$12$lambda$11(ComponentActivity.this, mutableState2, disinvestmentViewModel);
                            return DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$12$lambda$11;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$DisinvestmentScreenKt.INSTANCE.getLambda$1833957683$app_playStoreRelease(), composer, 24576, 14);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1585017168);
                ComposerKt.sourceInformation(composer, "91@4187L81,90@4133L240");
                ComposerKt.sourceInformationMarkerStart(composer, 51132059, "CC(remember):DisinvestmentScreen.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(navHostController);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$14$lambda$13;
                            DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$14$lambda$13 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$14$lambda$13(NavHostController.this);
                            return DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$14$lambda$13;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton((Function0) rememberedValue2, null, false, null, ComposableSingletons$DisinvestmentScreenKt.INSTANCE.getLambda$1318758986$app_playStoreRelease(), composer, 24576, 14);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$12$lambda$11(ComponentActivity componentActivity, MutableState mutableState, DisinvestmentViewModel disinvestmentViewModel) {
        String DisinvestmentScreen$lambda$5 = DisinvestmentScreen$lambda$5(mutableState);
        if (DisinvestmentScreen$lambda$5 != null) {
            disinvestmentViewModel.trackAction(DisinvestmentScreen$lambda$5);
        }
        new DisinvestmentScreenKt$DisinvestmentScreen$3$1$1$1$1$2(componentActivity.getOnBackPressedDispatcher());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$15$lambda$14$lambda$13(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, DisinvestmentRoute.BottomsheetCloseConfirmation.ROUTE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$18(final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C98@4529L35,97@4479L252:DisinvestmentScreen.kt#vmrg1q");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-343182975, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous>.<anonymous> (DisinvestmentScreen.kt:97)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 913645284, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(disinvestmentViewModel) | composer.changedInstance(componentActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$18$lambda$17$lambda$16;
                        DisinvestmentScreen$lambda$32$lambda$19$lambda$18$lambda$17$lambda$16 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$19$lambda$18$lambda$17$lambda$16(DisinvestmentViewModel.this, componentActivity);
                        return DisinvestmentScreen$lambda$32$lambda$19$lambda$18$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$DisinvestmentScreenKt.INSTANCE.m18735getLambda$49480675$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$19$lambda$18$lambda$17$lambda$16(DisinvestmentViewModel disinvestmentViewModel, ComponentActivity componentActivity) {
        disinvestmentViewModel.onContactUs(componentActivity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31(NavHostController navHostController, final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, final ModalBottomSheetState modalBottomSheetState, final MutableState mutableState, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)108@4962L2372,105@4821L2513:DisinvestmentScreen.kt#vmrg1q");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1788435344, i2, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous> (DisinvestmentScreen.kt:105)");
            }
            DisinvestmentRoute.ReasonQuestion reasonQuestion = DisinvestmentRoute.ReasonQuestion.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 699454868, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(disinvestmentViewModel) | composer.changedInstance(componentActivity) | ((i2 & 14) == 4) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29;
                        DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29(DisinvestmentViewModel.this, componentActivity, mutableState, padding, modalBottomSheetState, (NavGraphBuilder) obj);
                        return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29;
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, reasonQuestion, null, null, null, null, (Function1) rememberedValue, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29(final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, final MutableState mutableState, final PaddingValues paddingValues, final ModalBottomSheetState modalBottomSheetState, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(375874552, true, new Function4() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22;
                DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22(DisinvestmentViewModel.this, componentActivity, mutableState, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(DisinvestmentRoute.ReasonQuestion.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> m18734getLambda$1236767903$app_playStoreRelease = ComposableSingletons$DisinvestmentScreenKt.INSTANCE.m18734getLambda$1236767903$app_playStoreRelease();
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(DisinvestmentRoute.ReasonAnswer.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, m18734getLambda$1236767903$app_playStoreRelease);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, DisinvestmentRoute.BottomsheetCloseConfirmation.ROUTE, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(-521692709, true, new Function4() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28;
                DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(PaddingValues.this, disinvestmentViewModel, modalBottomSheetState, componentActivity, mutableState, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28;
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22(final DisinvestmentViewModel disinvestmentViewModel, final ComponentActivity componentActivity, MutableState mutableState, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)117@5404L7,121@5659L176,118@5432L425:DisinvestmentScreen.kt#vmrg1q");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(375874552, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DisinvestmentScreen.kt:110)");
        }
        disinvestmentViewModel.trackAction(DisinvestmentTracking.ReasonQuestion.STARTED);
        mutableState.setValue(DisinvestmentTracking.ReasonQuestion.PREVIOUS);
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) consume;
        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        ActionCardTitle.Medium medium = new ActionCardTitle.Medium("Click me", false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 438212040, "CC(remember):DisinvestmentScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(disinvestmentViewModel) | composer.changedInstance(context) | composer.changedInstance(componentActivity);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22$lambda$21$lambda$20;
                    DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22$lambda$21$lambda$20 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22$lambda$21$lambda$20(DisinvestmentViewModel.this, context, componentActivity);
                    return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22$lambda$21$lambda$20;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ActionCardKt.ActionCard(m1221padding3ABfNKs, new ActionCardInteraction.Chevron((Function0) rememberedValue), null, medium, null, null, null, null, null, composer, 0, 500);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$22$lambda$21$lambda$20(DisinvestmentViewModel disinvestmentViewModel, Context context, ComponentActivity componentActivity) {
        disinvestmentViewModel.onReasonSelected(context, Reason.PERFORMANCE);
        componentActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28(final PaddingValues paddingValues, final DisinvestmentViewModel disinvestmentViewModel, final ModalBottomSheetState modalBottomSheetState, final ComponentActivity componentActivity, final MutableState mutableState, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)133@6122L24,135@6183L1119,135@6168L1134:DisinvestmentScreen.kt#vmrg1q");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-521692709, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DisinvestmentScreen.kt:133)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(rememberedValue);
        }
        final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1523893417, true, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27;
                DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(PaddingValues.this, coroutineScope, disinvestmentViewModel, modalBottomSheetState, componentActivity, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27;
            }
        }, composer, 54), composer, 24576, 15);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27(PaddingValues paddingValues, final CoroutineScope coroutineScope, final DisinvestmentViewModel disinvestmentViewModel, final ModalBottomSheetState modalBottomSheetState, final ComponentActivity componentActivity, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C141@6614L316,149@7079L175,136@6209L1071:DisinvestmentScreen.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1523893417, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DisinvestmentScreen.kt:136)");
            }
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
            String title = DisinvestmentCopies.CloseConfirmation.INSTANCE.getTitle();
            String text = DisinvestmentCopies.CloseConfirmation.INSTANCE.getText();
            String ctaNegative = DisinvestmentCopies.CloseConfirmation.INSTANCE.getCtaNegative();
            ComposerKt.sourceInformationMarkerStart(composer, 122288307, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(disinvestmentViewModel) | composer.changedInstance(modalBottomSheetState) | composer.changedInstance(componentActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23;
                        DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23(CoroutineScope.this, modalBottomSheetState, componentActivity, mutableState, disinvestmentViewModel);
                        return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            Function0 function02 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            String ctaPositive = DisinvestmentCopies.CloseConfirmation.INSTANCE.getCtaPositive();
            ComposerKt.sourceInformationMarkerStart(composer, 122303046, "CC(remember):DisinvestmentScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                        DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 = DisinvestmentScreenKt.DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(CoroutineScope.this, modalBottomSheetState);
                        return DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DisinvestmentCloseConfirmationKt.DisinvestmentCloseConfirmation(padding, title, text, ctaNegative, function02, ctaPositive, (Function0) rememberedValue2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState, ComponentActivity componentActivity, MutableState mutableState, DisinvestmentViewModel disinvestmentViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$1$1$1(modalBottomSheetState, componentActivity, mutableState, disinvestmentViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentScreen$lambda$32$lambda$31$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new DisinvestmentScreenKt$DisinvestmentScreen$3$2$1$1$2$1$2$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }
}
