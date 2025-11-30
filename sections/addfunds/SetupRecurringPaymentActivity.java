package com.moneyfarm.sections.addfunds;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentRoute;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: SetupRecurringPaymentActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SetupRecurringPaymentActivity extends MfAbsPinActivity {
    public static final String ROUTE_KEY = "route";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SetupRecurringPaymentActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentActivity$Companion;", "", "<init>", "()V", "ROUTE_KEY", "", "getROUTE_KEY$annotations", "launch", "", "context", "Landroid/content/Context;", "route", "Lcom/moneyfarm/router/AppRoute$RouteToSetupRecurringPayment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getROUTE_KEY$annotations() {
        }

        private Companion() {
        }

        public final void launch(Context context, AppRoute.RouteToSetupRecurringPayment route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            context.startActivity(new Intent(context, (Class<?>) SetupRecurringPaymentActivity.class).putExtra("route", route));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-781563019, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$8;
                onCreate$lambda$8 = SetupRecurringPaymentActivity.onCreate$lambda$8(SetupRecurringPaymentActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$8;
            }
        }));
        ((FrameLayout) findViewById(R.id.mainContent)).addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8(final SetupRecurringPaymentActivity setupRecurringPaymentActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@1733L1462,47@1718L1477:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-781563019, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity.onCreate.<anonymous> (SetupRecurringPaymentActivity.kt:47)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1542598159, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$8$lambda$7;
                    onCreate$lambda$8$lambda$7 = SetupRecurringPaymentActivity.onCreate$lambda$8$lambda$7(SetupRecurringPaymentActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7(final SetupRecurringPaymentActivity setupRecurringPaymentActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@1767L1414,48@1751L1430:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1542598159, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity.onCreate.<anonymous>.<anonymous> (SetupRecurringPaymentActivity.kt:48)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(278329553, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$8$lambda$7$lambda$6;
                    onCreate$lambda$8$lambda$7$lambda$6 = SetupRecurringPaymentActivity.onCreate$lambda$8$lambda$7$lambda$6(SetupRecurringPaymentActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$8$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7$lambda$6(final SetupRecurringPaymentActivity setupRecurringPaymentActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@2608L555,49@1789L1374:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(278329553, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentActivity.kt:49)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableSingletons$SetupRecurringPaymentActivityKt.INSTANCE.m18187getLambda$1712194928$app_playStoreRelease(), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(692200969, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5;
                    onCreate$lambda$8$lambda$7$lambda$6$lambda$5 = SetupRecurringPaymentActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5(SetupRecurringPaymentActivity.this, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return onCreate$lambda$8$lambda$7$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5(final SetupRecurringPaymentActivity setupRecurringPaymentActivity, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)66@2665L23,67@2775L31,67@2761L45,69@2909L232,69@2832L309:SetupRecurringPaymentActivity.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(692200969, i2, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentActivity.kt:66)");
            }
            NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -514794296, "CC(remember):SetupRecurringPaymentActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(setupRecurringPaymentActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ParametersHolder onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$1$lambda$0;
                        onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$1$lambda$0 = SetupRecurringPaymentActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$1$lambda$0(SetupRecurringPaymentActivity.this);
                        return onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$1$lambda$0;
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
            ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(SetupRecurringPaymentViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            final SetupRecurringPaymentViewModel setupRecurringPaymentViewModel = (SetupRecurringPaymentViewModel) resolveViewModel;
            SetupRecurringPaymentRoute.Main main = SetupRecurringPaymentRoute.Main.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -514789807, "CC(remember):SetupRecurringPaymentActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(setupRecurringPaymentViewModel) | ((i2 & 14) == 4);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                        onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = SetupRecurringPaymentActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(PaddingValues.this, setupRecurringPaymentViewModel, (NavGraphBuilder) obj);
                        return onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(rememberNavController, main, null, null, null, null, (Function1) rememberedValue2, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$1$lambda$0(SetupRecurringPaymentActivity setupRecurringPaymentActivity) {
        return ParametersHolderKt.parametersOf(setupRecurringPaymentActivity.getIntent().getExtras());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(final PaddingValues paddingValues, final SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-341341071, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 = SetupRecurringPaymentActivity.onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(PaddingValues.this, setupRecurringPaymentViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(SetupRecurringPaymentRoute.Main.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(PaddingValues paddingValues, SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)71@3017L68:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-341341071, i, -1, "com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SetupRecurringPaymentActivity.kt:71)");
        }
        SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreen(paddingValues, setupRecurringPaymentViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
