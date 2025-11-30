package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.ColumnScope;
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
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import defpackage.isNotAttached;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: XODiscoveryParentActivity.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"RootNavigation", "", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "parentViewModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryParentViewModel;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryParentActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$12(XODiscoveryRootArgs.LaunchMode launchMode, XODiscoveryParentViewModel xODiscoveryParentViewModel, int i, Composer composer, int i2) {
        RootNavigation(launchMode, xODiscoveryParentViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RootNavigation(final XODiscoveryRootArgs.LaunchMode launchMode, final XODiscoveryParentViewModel xODiscoveryParentViewModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1627662133);
        ComposerKt.sourceInformation(startRestartGroup, "C(RootNavigation)N(launchMode,parentViewModel)110@4270L2529,110@4255L2544:XODiscoveryParentActivity.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(launchMode) : startRestartGroup.changedInstance(launchMode) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(xODiscoveryParentViewModel) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1627662133, i2, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation (XODiscoveryParentActivity.kt:110)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1928093127, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RootNavigation$lambda$11;
                    RootNavigation$lambda$11 = XODiscoveryParentActivityKt.RootNavigation$lambda$11(XODiscoveryRootArgs.LaunchMode.this, xODiscoveryParentViewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return RootNavigation$lambda$11;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RootNavigation$lambda$12;
                    RootNavigation$lambda$12 = XODiscoveryParentActivityKt.RootNavigation$lambda$12(XODiscoveryRootArgs.LaunchMode.this, xODiscoveryParentViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RootNavigation$lambda$12;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11(final XODiscoveryRootArgs.LaunchMode launchMode, final XODiscoveryParentViewModel xODiscoveryParentViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C111@4292L2505,111@4276L2521:XODiscoveryParentActivity.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1928093127, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous> (XODiscoveryParentActivity.kt:111)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(443770713, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RootNavigation$lambda$11$lambda$10;
                    RootNavigation$lambda$11$lambda$10 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10(XODiscoveryRootArgs.LaunchMode.this, xODiscoveryParentViewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return RootNavigation$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10(final XODiscoveryRootArgs.LaunchMode launchMode, final XODiscoveryParentViewModel xODiscoveryParentViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C112@4319L118,116@4473L45,117@4547L43,120@4653L97,124@4798L1993,119@4600L2191:XODiscoveryParentActivity.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(443770713, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:112)");
            }
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, composer, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 1261898726, "CC(remember):XODiscoveryParentActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                composer.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, composer, 0);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(2020977826, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RootNavigation$lambda$11$lambda$10$lambda$1;
                    RootNavigation$lambda$11$lambda$10$lambda$1 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$1(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RootNavigation$lambda$11$lambda$10$lambda$1;
                }
            }, composer, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-2116816021, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RootNavigation$lambda$11$lambda$10$lambda$9;
                    RootNavigation$lambda$11$lambda$10$lambda$9 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9(NavHostController.this, launchMode, xODiscoveryParentViewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return RootNavigation$lambda$11$lambda$10$lambda$9;
                }
            }, composer, 54), composer, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$1(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C121@4671L65:XODiscoveryParentActivity.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020977826, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:121)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 0, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9(final NavHostController navHostController, XODiscoveryRootArgs.LaunchMode launchMode, final XODiscoveryParentViewModel xODiscoveryParentViewModel, Composer composer, int i) {
        XODiscoveryRoute.Home search;
        ComposerKt.sourceInformation(composer, "C134@5276L1505,125@4812L1969:XODiscoveryParentActivity.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2116816021, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:125)");
            }
            if (launchMode instanceof XODiscoveryRootArgs.LaunchMode.OpenCollection) {
                XODiscoveryRootArgs.LaunchMode.OpenCollection openCollection = (XODiscoveryRootArgs.LaunchMode.OpenCollection) launchMode;
                search = new XODiscoveryRoute.AllAssets((AssetTypeEntity) null, openCollection.getId(), openCollection.getTitle(), 1, (DefaultConstructorMarker) null);
            } else {
                search = Intrinsics.areEqual(launchMode, XODiscoveryRootArgs.LaunchMode.OpenSearch.INSTANCE) ? new XODiscoveryRoute.Search(null) : XODiscoveryRoute.Home.INSTANCE;
            }
            Object obj = search;
            ComposerKt.sourceInformationMarkerStart(composer, 1554318924, "CC(remember):XODiscoveryParentActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(navHostController) | composer.changedInstance(xODiscoveryParentViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                        RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(NavHostController.this, xODiscoveryParentViewModel, (NavGraphBuilder) obj2);
                        return RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, obj, null, null, null, null, (Function1) rememberedValue, composer, 0, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(final NavHostController navHostController, final XODiscoveryParentViewModel xODiscoveryParentViewModel, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-368348205, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$2;
                RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$2 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$2(NavHostController.this, xODiscoveryParentViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$2;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.Home.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(1674255932, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$3;
                RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$3 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$3(NavHostController.this, xODiscoveryParentViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$3;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.CollectionGroup.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(869840667, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4;
                RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4(NavHostController.this, xODiscoveryParentViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.AllAssets.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        ComposableLambda composableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(65425402, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5;
                RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5(NavHostController.this, xODiscoveryParentViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(XODiscoveryRoute.Search.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance4);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, XODiscoveryRoute.AllAssetsFilters.ROUTE_PATH, XODiscoveryRoute.AllAssetsFilters.INSTANCE.getArguments(), (List) null, ComposableLambdaKt.composableLambdaInstance(259574454, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivityKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = XODiscoveryParentActivityKt.RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(NavHostController.this, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
            }
        }), 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$2(NavHostController navHostController, XODiscoveryParentViewModel xODiscoveryParentViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)139@5521L15,136@5350L208:XODiscoveryParentActivity.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-368348205, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:136)");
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
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(XODiscoveryHomePageViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        XODiscoveryHomePageKt.XODiscoveryHomePage(null, navHostController2, xODiscoveryParentViewModel, (XODiscoveryHomePageViewModel) resolveViewModel, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$3(NavHostController navHostController, XODiscoveryParentViewModel xODiscoveryParentViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)146@5833L15,143@5660L210:XODiscoveryParentActivity.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1674255932, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:143)");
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
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(XOCollectionGroupPageViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        XOCollectionGroupPageKt.XOCollectionGroupPage(navHostController2, xODiscoveryParentViewModel, (XOCollectionGroupPageViewModel) resolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4(NavHostController navHostController, XODiscoveryParentViewModel xODiscoveryParentViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)153@6133L15,150@5966L204:XODiscoveryParentActivity.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(869840667, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:150)");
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
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(XOAllAssetsPageViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        XOAllAssetsPageKt.XOAllAssetsPage(null, navHostController2, xODiscoveryParentViewModel, (XOAllAssetsPageViewModel) resolveViewModel, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5(NavHostController navHostController, XODiscoveryParentViewModel xODiscoveryParentViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)160@6427L15,157@6263L201:XODiscoveryParentActivity.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(65425402, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:157)");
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
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(XOSearchPageViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        XOSearchPageKt.XOSearchPage(null, navHostController2, xODiscoveryParentViewModel, (XOSearchPageViewModel) resolveViewModel, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootNavigation$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(NavHostController navHostController, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)166@6712L15,164@6624L125:XODiscoveryParentActivity.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(259574454, i, -1, "com.moneyfarm.sections.instrument.discovery.RootNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (XODiscoveryParentActivity.kt:164)");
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
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(XOAllAssetsFiltersSheetViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        XOAllAssetsFiltersSheetKt.XOAllAssetsFiltersSheet(bottomSheet, navHostController2, (XOAllAssetsFiltersSheetViewModel) resolveViewModel, composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
