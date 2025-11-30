package com.moneyfarm.sections.instrument.trading.foreignTaxForm;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailScreenKt;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.routes.ForeignTaxFormRoute;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserScreenKt;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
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
import kotlin.text.StringsKt;

/* compiled from: ForeignTaxScreen.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aF\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u0084\u0002"}, d2 = {"ForeignTaxScreen", "", "source", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "onFinish", "Lkotlin/Function0;", "onClose", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", OnfidoLauncher.KEY_RESULT, "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "backStackState", "Landroidx/navigation/NavBackStackEntry;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ForeignTaxScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$27(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ForeignTaxScreen(foreignTaxSource, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ForeignTaxScreen(final ForeignTaxFormActivity.ForeignTaxSource source, final Function0<Unit> onFinish, final Function1<? super Boolean, Unit> onClose, Composer composer, final int i) {
        int i2;
        Composer composer2;
        NavDestination destination;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer startRestartGroup = composer.startRestartGroup(1564800441);
        ComposerKt.sourceInformation(startRestartGroup, "C(ForeignTaxScreen)N(source,onFinish,onClose)29@1561L23,30@1625L30,35@1880L710,54@2597L1703,34@1851L2449:ForeignTaxScreen.kt#ptyk5o");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(source.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onFinish) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onClose) ? 256 : 128;
        }
        final boolean z = false;
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1564800441, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen (ForeignTaxScreen.kt:28)");
            }
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], startRestartGroup, 0);
            NavBackStackEntry ForeignTaxScreen$lambda$0 = ForeignTaxScreen$lambda$0(NavHostControllerKt.currentBackStackEntryAsState(rememberNavController, startRestartGroup, 0));
            String route = (ForeignTaxScreen$lambda$0 == null || (destination = ForeignTaxScreen$lambda$0.getDestination()) == null) ? null : destination.getRoute();
            if (route != null) {
                String canonicalName = ForeignTaxFormRoute.FormResult.class.getCanonicalName();
                if (canonicalName == null) {
                    canonicalName = "";
                }
                if (!StringsKt.startsWith$default(route, canonicalName, false, 2, (Object) null)) {
                    z = true;
                }
            }
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-301122598, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxScreen$lambda$4;
                    ForeignTaxScreen$lambda$4 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$4(z, onFinish, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxScreen$lambda$4;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1788612735, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit ForeignTaxScreen$lambda$26;
                    ForeignTaxScreen$lambda$26 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26(NavHostController.this, source, onClose, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return ForeignTaxScreen$lambda$26;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxScreen$lambda$27;
                    ForeignTaxScreen$lambda$27 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$27(ForeignTaxFormActivity.ForeignTaxSource.this, onFinish, onClose, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxScreen$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$4$lambda$3(final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@2411L21,47@2390L86:ForeignTaxScreen.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-486073018, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen.<anonymous>.<anonymous> (ForeignTaxScreen.kt:47)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1035266491, "CC(remember):ForeignTaxScreen.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ForeignTaxScreen$lambda$4$lambda$3$lambda$2$lambda$1;
                        ForeignTaxScreen$lambda$4$lambda$3$lambda$2$lambda$1 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$4$lambda$3$lambda$2$lambda$1(Function0.this);
                        return ForeignTaxScreen$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableSingletons$ForeignTaxScreenKt.INSTANCE.getLambda$1210361642$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$4$lambda$3$lambda$2$lambda$1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26(final NavHostController navHostController, final ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, final Function1 function1, PaddingValues paddingValues, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        ComposerKt.sourceInformation(composer, "CN(paddingValues)55@2733L1561,55@2624L1670:ForeignTaxScreen.kt#ptyk5o");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1788612735, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen.<anonymous> (ForeignTaxScreen.kt:55)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ForeignTaxFormRoute.UserInfo userInfo = ForeignTaxFormRoute.UserInfo.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -869914022, "CC(remember):ForeignTaxScreen.kt#9igjgp");
            boolean changed = composer.changed(foreignTaxSource.ordinal()) | composer.changedInstance(navHostController) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24;
                        ForeignTaxScreen$lambda$26$lambda$25$lambda$24 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24(ForeignTaxFormActivity.ForeignTaxSource.this, navHostController, function1, (NavGraphBuilder) obj);
                        return ForeignTaxScreen$lambda$26$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, userInfo, fillMaxSize$default, null, null, null, (Function1) rememberedValue, composer, 432, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24(final ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, final NavHostController navHostController, final Function1 function1, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-626207207, true, new Function4() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11;
                ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11(ForeignTaxFormActivity.ForeignTaxSource.this, navHostController, function1, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(ForeignTaxFormRoute.UserInfo.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-1427014896, true, new Function4() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16;
                ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(ForeignTaxFormRoute.FormDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(-1938027055, true, new Function4() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23;
                ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23(ForeignTaxFormActivity.ForeignTaxSource.this, navHostController, function1, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(ForeignTaxFormRoute.FormResult.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, final NavHostController navHostController, final Function1 function1, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)59@2907L284,65@3231L24,57@2806L467:ForeignTaxScreen.kt#ptyk5o");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-626207207, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ForeignTaxScreen.kt:57)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -489700395, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7;
                    ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7(NavHostController.this, (String) obj, (String) obj2);
                    return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function2 function2 = (Function2) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -489690287, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        boolean changed = composer.changed(function1);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$10$lambda$9;
                    ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$10$lambda$9 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$10$lambda$9(Function1.this);
                    return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$10$lambda$9;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ForeignTaxFormUserScreenKt.ForeignTaxFormUserScreen(null, null, foreignTaxSource, function2, (Function0) rememberedValue2, composer, 0, 3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7(NavHostController navHostController, String requestId, String documentId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        final ForeignTaxFormRoute.FormDetail formDetail = new ForeignTaxFormRoute.FormDetail(requestId, documentId);
        navHostController.navigate((NavHostController) formDetail, new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6;
                ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6(ForeignTaxFormRoute.FormDetail.this, (NavOptionsBuilder) obj);
                return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6(ForeignTaxFormRoute.FormDetail formDetail, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo((NavOptionsBuilder) formDetail, new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6$lambda$5;
                ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6$lambda$5 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6$lambda$5((PopUpToBuilder) obj);
                return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6$lambda$5;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$8$lambda$7$lambda$6$lambda$5(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$11$lambda$10$lambda$9(Function1 function1) {
        function1.invoke(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16$lambda$15$lambda$14(NavHostController navHostController, boolean z) {
        NavController.navigate$default(navHostController, new ForeignTaxFormRoute.FormResult(z), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(Function1 function1, ForeignTaxFormRoute.FormResult formResult) {
        function1.invoke(Boolean.valueOf(formResult.getResult()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    private static final NavBackStackEntry ForeignTaxScreen$lambda$0(State<NavBackStackEntry> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$4(boolean z, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1894L686:ForeignTaxScreen.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-301122598, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen.<anonymous> (ForeignTaxScreen.kt:36)");
            }
            WindowInsets m1300WindowInsetsa9UjIt4$default = WindowInsetsKt.m1300WindowInsetsa9UjIt4$default(Dp.m8848constructorimpl(0), 0.0f, 0.0f, 0.0f, 14, null);
            ComposableLambda composableLambda = null;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (z) {
                composer.startReplaceGroup(1443816494);
                ComposerKt.sourceInformation(composer, "46@2364L134");
                composableLambda = ComposableLambdaKt.rememberComposableLambda(-486073018, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ForeignTaxScreen$lambda$4$lambda$3;
                        ForeignTaxScreen$lambda$4$lambda$3 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$4$lambda$3(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                        return ForeignTaxScreen$lambda$4$lambda$3;
                    }
                }, composer, 54);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1444002556);
                composer.endReplaceGroup();
            }
            MfToolbarKt.MfToolbar(ComposableSingletons$ForeignTaxScreenKt.INSTANCE.m19543getLambda$1046948029$app_playStoreRelease(), fillMaxWidth$default, m1300WindowInsetsa9UjIt4$default, false, composableLambda, null, null, composer, 54, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16(final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)71@3482L3,71@3464L21,75@3649L129,72@3502L294:ForeignTaxScreen.kt#ptyk5o");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1427014896, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ForeignTaxScreen.kt:70)");
        }
        ForeignTaxFormRoute.FormDetail formDetail = (ForeignTaxFormRoute.FormDetail) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(ForeignTaxFormRoute.FormDetail.class));
        ComposerKt.sourceInformationMarkerStart(composer, -1266743213, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda16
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
        BackHandlerKt.BackHandler(true, (Function0) rememberedValue, composer, 54, 0);
        String documentId = formDetail.getDocumentId();
        String requestId = formDetail.getRequestId();
        ComposerKt.sourceInformationMarkerStart(composer, -1266737743, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16$lambda$15$lambda$14;
                    ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16$lambda$15$lambda$14 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16$lambda$15$lambda$14(NavHostController.this, ((Boolean) obj).booleanValue());
                    return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$16$lambda$15$lambda$14;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        FormDetailScreenKt.FormDetailScreen(requestId, documentId, null, null, (Function1) rememberedValue2, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, final NavHostController navHostController, final Function1 function1, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)83@4005L3,83@3987L21,88@4220L32,87@4152L31,84@4025L245:ForeignTaxScreen.kt#ptyk5o");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1938027055, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ForeignTaxScreen.kt:82)");
        }
        final ForeignTaxFormRoute.FormResult formResult = (ForeignTaxFormRoute.FormResult) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(ForeignTaxFormRoute.FormResult.class));
        ComposerKt.sourceInformationMarkerStart(composer, 1571811028, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda1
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
        BackHandlerKt.BackHandler(true, (Function0) rememberedValue, composer, 54, 0);
        boolean result = formResult.getResult();
        ComposerKt.sourceInformationMarkerStart(composer, 1571817937, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19;
                    ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19(NavHostController.this);
                    return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$20$lambda$19;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function0 = (Function0) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1571815760, "CC(remember):ForeignTaxScreen.kt#9igjgp");
        boolean changed = composer.changed(function1) | composer.changed(formResult);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21;
                    ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21 = ForeignTaxScreenKt.ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(Function1.this, formResult);
                    return ForeignTaxScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        FormResultScreenKt.FormResultScreen(null, result, foreignTaxSource, function0, (Function0) rememberedValue3, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
