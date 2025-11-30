package com.moneyfarm.sections.instrument.corporateactions;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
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
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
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
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import defpackage.isNotAttached;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.Json;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: CorporateActionDetailsActivity.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"CorporateActionDetailsScreen", "", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "(Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "showContactUs", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionDetailsActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$20(AppRouter appRouter, int i, Composer composer, int i2) {
        CorporateActionDetailsScreen(appRouter, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CorporateActionDetailsScreen(final AppRouter appRouter, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Composer startRestartGroup = composer.startRestartGroup(86630485);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionDetailsScreen)N(appRouter)93@3650L106,97@3788L45,98@3858L43,100@3955L89,104@4084L3968,99@3906L4146:CorporateActionDetailsActivity.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(appRouter) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(86630485, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen (CorporateActionDetailsActivity.kt:92)");
            }
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1647526722, "CC(remember):CorporateActionDetailsActivity.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, startRestartGroup, 0);
            composer2 = startRestartGroup;
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-1565320276, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsScreen$lambda$1;
                    CorporateActionDetailsScreen$lambda$1 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$1(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsScreen$lambda$1;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(180995459, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsScreen$lambda$19;
                    CorporateActionDetailsScreen$lambda$19 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19(NavHostController.this, appRouter, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsScreen$lambda$19;
                }
            }, startRestartGroup, 54), composer2, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsScreen$lambda$20;
                    CorporateActionDetailsScreen$lambda$20 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$20(AppRouter.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsScreen$lambda$20;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$1(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C101@3969L65:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1565320276, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous> (CorporateActionDetailsActivity.kt:101)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 0, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19(final NavHostController navHostController, final AppRouter appRouter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C106@4127L1551,140@5689L2357,105@4094L3952:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(180995459, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous> (CorporateActionDetailsActivity.kt:105)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-2001998556, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionDetailsScreen$lambda$19$lambda$8;
                    CorporateActionDetailsScreen$lambda$19$lambda$8 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$8(NavHostController.this, appRouter, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionDetailsScreen$lambda$19$lambda$8;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(2087250763, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CorporateActionDetailsScreen$lambda$19$lambda$18;
                    CorporateActionDetailsScreen$lambda$19$lambda$18 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$18(NavHostController.this, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CorporateActionDetailsScreen$lambda$19$lambda$18;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$8(final NavHostController navHostController, final AppRouter appRouter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C116@4530L1116,107@4145L1519:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2001998556, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:107)");
            }
            MfToolbarKt.MfToolbar(ComposableSingletons$CorporateActionDetailsActivityKt.INSTANCE.m19026getLambda$1287465459$app_playStoreRelease(), null, null, false, ComposableSingletons$CorporateActionDetailsActivityKt.INSTANCE.m19027getLambda$1917668335$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(-1999383750, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7;
                    CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7(NavHostController.this, appRouter, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7;
                }
            }, composer, 54), null, composer, 221190, 78);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7(NavHostController navHostController, final AppRouter appRouter, RowScope MfToolbar, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C117@4583L7,120@4799L34,122@4903L721,122@4859L765:CorporateActionDetailsActivity.kt#plyec");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(MfToolbar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999383750, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:117)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            AnimatedVisibilityKt.AnimatedVisibility(MfToolbar, CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$3(FlowExtKt.collectAsStateWithLifecycle((Flow<? extends boolean>) FlowKt.transformLatest(navHostController.getCurrentBackStackEntryFlow(), new CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$$inlined$flatMapLatest$1(null)), false, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 48, 14)), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(892267362, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6;
                    CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6(AppRouter.this, context, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, (i2 & 14) | 1572864, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6(final AppRouter appRouter, final Context context, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C124@4987L286,123@4933L665:CorporateActionDetailsActivity.kt#plyec");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(892267362, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:123)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1524521344, "CC(remember):CorporateActionDetailsActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(appRouter) | composer.changedInstance(context);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                    CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(AppRouter.this, context);
                    return CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$CorporateActionDetailsActivityKt.INSTANCE.getLambda$631424838$app_playStoreRelease(), composer, 24576, 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(AppRouter appRouter, Context context) {
        AppRouter.navigateTo$default(appRouter, context, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Generic, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$18(final NavHostController navHostController, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)141@5742L7,142@5821L446,153@6405L1631,150@6281L1755:CorporateActionDetailsActivity.kt#plyec");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2087250763, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:141)");
            }
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            Bundle extras = ((ComponentActivity) consume).getIntent().getExtras();
            ComposerKt.sourceInformationMarkerStart(composer, 98260681, "CC(remember):CorporateActionDetailsActivity.kt#9igjgp");
            boolean changed = composer.changed(extras);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                String string = extras != null ? extras.getString("instrumentId") : null;
                if (string == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                String string2 = extras.getString(CorporateActionDetailsActivity.CORPORATE_ACTION_ID);
                if (string2 != null) {
                    rememberedValue = new CorporateActionDetailsRoute.Main(string, string2, extras.getString("portfolioId"));
                    composer.updateRememberedValue(rememberedValue);
                } else {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
            CorporateActionDetailsRoute.Main main = (CorporateActionDetailsRoute.Main) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 98280554, "CC(remember):CorporateActionDetailsActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(navHostController) | ((i2 & 14) == 4);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16;
                        CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16(NavHostController.this, padding, (NavGraphBuilder) obj);
                        return CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, main, null, null, null, null, (Function1) rememberedValue2, composer, 0, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16(final NavHostController navHostController, final PaddingValues paddingValues, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1006357021, true, new Function4() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$10;
                CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$10 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$10(NavHostController.this, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$10;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.Main.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        KType typeOf = Reflection.typeOf(CorporateActionElectOptionUIModel.class);
        final Json.Companion companion = Json.INSTANCE;
        final boolean z = false;
        Map mapOf = MapsKt.mapOf(TuplesKt.to(typeOf, new NavType<CorporateActionElectOptionUIModel>(z) { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$$inlined$serializableType$default$1
            /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionUIModel] */
            @Override // androidx.navigation.NavType
            public CorporateActionElectOptionUIModel get(Bundle bundle, String key) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                String string = bundle.getString(key);
                if (string != null) {
                    return parseValue(string);
                }
                return null;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionUIModel] */
            @Override // androidx.navigation.NavType
            public CorporateActionElectOptionUIModel parseValue(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Json json = companion;
                json.getSerializersModule();
                return json.decodeFromString(CorporateActionElectOptionUIModel.INSTANCE.serializer(), value);
            }

            @Override // androidx.navigation.NavType
            public String serializeAsValue(CorporateActionElectOptionUIModel value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Json json = companion;
                json.getSerializersModule();
                return json.encodeToString(CorporateActionElectOptionUIModel.INSTANCE.serializer(), value);
            }

            @Override // androidx.navigation.NavType
            public void put(Bundle bundle, String key, CorporateActionElectOptionUIModel value) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                bundle.putString(key, serializeAsValue(value));
            }
        }));
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-1751114406, true, new Function4() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12;
                CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(NavHostController.this, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.ElectOption.class), (Map<KType, NavType<?>>) mapOf, (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        Map<KType, NavType<?>> typeMap = CorporateActionDetailsRoute.ElectResult.INSTANCE.getTypeMap();
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(-1700429413, true, new Function4() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$14;
                CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$14 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$14(NavHostController.this, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$14;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.ElectResult.class), typeMap, (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, CorporateActionDetailsRoute.OptionsPicker.INSTANCE.getRouteTemplate(), (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(-1450952800, true, new Function4() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivityKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15 = CorporateActionDetailsActivityKt.CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavHostController.this, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$10(NavHostController navHostController, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)155@6547L15,155@6490L73:CorporateActionDetailsActivity.kt#plyec");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1006357021, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:155)");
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
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CorporateActionDetailsMainViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreen(navHostController2, paddingValues, (CorporateActionDetailsMainViewModel) resolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$12(NavHostController navHostController, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)162@6896L99,162@6875L120,165@7073L15,165@7016L73:CorporateActionDetailsActivity.kt#plyec");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1751114406, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:162)");
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 806237341, "CC(remember):CorporateActionDetailsActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(it);
        CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$2$1$1 rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$2$1$1(it, null);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
        NavHostController navHostController2 = navHostController;
        composer.startReplaceableGroup(-1614864554);
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
        composer.startReplaceableGroup(-924953623);
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CorporateActionElectOptionViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        CorporateActionElectOptionScreenKt.CorporateActionElectOptionScreen(navHostController2, paddingValues, (CorporateActionElectOptionViewModel) resolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavHostController navHostController, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)180@7810L194:CorporateActionDetailsActivity.kt#plyec");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1450952800, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:180)");
        }
        CorporateActionDetailsOptionsPickerSheetKt.CorporateActionDetailsOptionsPickerSheet(bottomSheet, navHostController, CorporateActionDetailsRoute.OptionsPicker.INSTANCE.fromNavBackStackEntry(it), composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    private static final boolean CorporateActionDetailsScreen$lambda$19$lambda$8$lambda$7$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionDetailsScreen$lambda$19$lambda$18$lambda$17$lambda$16$lambda$14(NavHostController navHostController, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)172@7403L183,172@7382L204,177@7664L12,177@7607L77:CorporateActionDetailsActivity.kt#plyec");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1700429413, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionDetailsActivity.kt:170)");
        }
        CorporateActionDetailsRoute.ElectResult.ArgsWrapper args = ((CorporateActionDetailsRoute.ElectResult) NavBackStackEntryKt.toRoute(it, Reflection.getOrCreateKotlinClass(CorporateActionDetailsRoute.ElectResult.class))).getArgs();
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -2025089070, "CC(remember):CorporateActionDetailsActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(args) | composer.changedInstance(it);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = (Function2) new CorporateActionDetailsActivityKt$CorporateActionDetailsScreen$2$2$1$1$3$1$1(args, it, null);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
        NavHostController navHostController2 = navHostController;
        composer.startReplaceableGroup(-1168520582);
        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
        composer.startReplaceableGroup(855682618);
        boolean changed = composer.changed((Object) null) | composer.changed(currentKoinScope);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
            composer.updateRememberedValue(rememberedValue2);
        }
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        CorporateActionElectResultScreenKt.m19142CorporateActionElectResultScreenkxMqPLA(navHostController2, paddingValues, (AppRouter) rememberedValue2, args, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
