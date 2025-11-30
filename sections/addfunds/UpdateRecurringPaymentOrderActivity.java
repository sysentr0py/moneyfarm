package com.moneyfarm.sections.addfunds;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.FrameLayout;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: UpdateRecurringPaymentOrderActivity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "restoreSavedInstanceState", "getRestoreSavedInstanceState", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease", "title", ""}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderActivity extends MfAbsPinActivity {
    public static final String ROUTE_KEY = "route";
    private final boolean edgeToEdgeContent = true;
    private final boolean restoreSavedInstanceState = true;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: UpdateRecurringPaymentOrderActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderActivity$Companion;", "", "<init>", "()V", "ROUTE_KEY", "", "getROUTE_KEY$annotations", "launch", "", "context", "Landroid/content/Context;", "route", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getROUTE_KEY$annotations() {
        }

        private Companion() {
        }

        public final void launch(Context context, AppRoute.RouteToUpdateRecurringPaymentOrder route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            context.startActivity(new Intent(context, (Class<?>) UpdateRecurringPaymentOrderActivity.class).putExtra("route", route));
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        final UpdateRecurringPaymentOrderRoute.Main main;
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder;
        super.onCreate(savedInstanceState);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        Bundle extras = getIntent().getExtras();
        if (extras != null && (routeToUpdateRecurringPaymentOrder = (AppRoute.RouteToUpdateRecurringPaymentOrder) ((Parcelable) BundleCompat.getParcelable(extras, "route", AppRoute.RouteToUpdateRecurringPaymentOrder.class))) != null) {
            UpdateRecurringPaymentOrderRoute.UpdateAmount updateAmount = routeToUpdateRecurringPaymentOrder.getUpdateAmount() != null ? new UpdateRecurringPaymentOrderRoute.UpdateAmount(routeToUpdateRecurringPaymentOrder.getUpdateAmount().getRecurringPlanAmount().doubleValue(), routeToUpdateRecurringPaymentOrder.getUpdateAmount().getPaymentAmount().doubleValue(), routeToUpdateRecurringPaymentOrder.getNewAmount().doubleValue()) : null;
            if (updateAmount != null) {
                main = updateAmount;
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1472032139, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onCreate$lambda$22;
                        onCreate$lambda$22 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22(UpdateRecurringPaymentOrderRoute.this, this, (Composer) obj, ((Integer) obj2).intValue());
                        return onCreate$lambda$22;
                    }
                }));
                ((FrameLayout) findViewById(R.id.mainContent)).addView(composeView);
            }
        }
        main = UpdateRecurringPaymentOrderRoute.Main.INSTANCE;
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1472032139, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$22;
                onCreate$lambda$22 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22(UpdateRecurringPaymentOrderRoute.this, this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$22;
            }
        }));
        ((FrameLayout) findViewById(R.id.mainContent)).addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22(final UpdateRecurringPaymentOrderRoute updateRecurringPaymentOrderRoute, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@2636L3061,67@2621L3076:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1472032139, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:67)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1153155343, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$22$lambda$21;
                    onCreate$lambda$22$lambda$21 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21(UpdateRecurringPaymentOrderRoute.this, updateRecurringPaymentOrderActivity, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$22$lambda$21;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21(final UpdateRecurringPaymentOrderRoute updateRecurringPaymentOrderRoute, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@2670L3013,68@2654L3029:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1153155343, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:68)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-940960303, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$22$lambda$21$lambda$20;
                    onCreate$lambda$22$lambda$21$lambda$20 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20(UpdateRecurringPaymentOrderRoute.this, updateRecurringPaymentOrderActivity, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$22$lambda$21$lambda$20;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20(final UpdateRecurringPaymentOrderRoute updateRecurringPaymentOrderRoute, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@2715L7,70@2763L23,71@2837L22,71@2820L39,73@2925L358,83@3306L2359,72@2880L2785:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-940960303, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:69)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Object[] objArr = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composer, 1975253639, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        MutableState onCreate$lambda$22$lambda$21$lambda$20$lambda$2$lambda$1;
                        onCreate$lambda$22$lambda$21$lambda$20$lambda$2$lambda$1 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$2$lambda$1();
                        return onCreate$lambda$22$lambda$21$lambda$20$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, composer, 48);
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1752338160, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$6;
                    onCreate$lambda$22$lambda$21$lambda$20$lambda$6 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$6(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$22$lambda$21$lambda$20$lambda$6;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1826828041, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19;
                    onCreate$lambda$22$lambda$21$lambda$20$lambda$19 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19(NavHostController.this, updateRecurringPaymentOrderRoute, mutableState, smithersContext, updateRecurringPaymentOrderActivity, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return onCreate$lambda$22$lambda$21$lambda$20$lambda$19;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState onCreate$lambda$22$lambda$21$lambda$20$lambda$2$lambda$1() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        return mutableStateOf$default;
    }

    private static final String onCreate$lambda$22$lambda$21$lambda$20$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$6(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3006L83,74@2955L302:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1752338160, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:74)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1512482297, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5;
                    onCreate$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5;
                }
            }, composer, 54), null, null, false, ComposableSingletons$UpdateRecurringPaymentOrderActivityKt.INSTANCE.m18207getLambda$36956285$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$6$lambda$5(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@3044L11:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1512482297, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:76)");
            }
            TextKt.m2626Text4IGK_g(onCreate$lambda$22$lambda$21$lambda$20$lambda$3(mutableState), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19(final NavHostController navHostController, UpdateRecurringPaymentOrderRoute updateRecurringPaymentOrderRoute, final MutableState mutableState, final SmithersContext smithersContext, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)84@3402L2241,84@3343L2300:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1826828041, i2, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:84)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1059871350, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(smithersContext) | ((i2 & 14) == 4) | composer.changedInstance(navHostController) | composer.changedInstance(updateRecurringPaymentOrderActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17;
                        onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(MutableState.this, smithersContext, padding, navHostController, updateRecurringPaymentOrderActivity, (NavGraphBuilder) obj);
                        return onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17;
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, updateRecurringPaymentOrderRoute, null, null, null, null, (Function1) rememberedValue, composer, 0, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17(final MutableState mutableState, final SmithersContext smithersContext, final PaddingValues paddingValues, final NavHostController navHostController, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-644204175, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10;
                onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10(MutableState.this, smithersContext, paddingValues, navHostController, updateRecurringPaymentOrderActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.Main.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(1771705370, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12;
                onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12(MutableState.this, smithersContext, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.Result.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(117767865, true, new Function4() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(MutableState.this, smithersContext, paddingValues, updateRecurringPaymentOrderActivity, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.UpdateAmount.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10(MutableState mutableState, SmithersContext smithersContext, PaddingValues paddingValues, NavHostController navHostController, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)86@3537L144,86@3516L165,92@3944L31,92@3930L45,89@3714L295:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-644204175, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:86)");
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -604919647, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
        boolean changed = composer.changed(mutableState) | composer.changedInstance(smithersContext);
        UpdateRecurringPaymentOrderActivity$onCreate$1$1$1$2$1$1$1$1$1 rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new UpdateRecurringPaymentOrderActivity$onCreate$1$1$1$2$1$1$1$1$1(smithersContext, mutableState, null);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
        NavHostController navHostController2 = navHostController;
        ComposerKt.sourceInformationMarkerStart(composer, -604906736, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(updateRecurringPaymentOrderActivity);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ParametersHolder onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10$lambda$9$lambda$8;
                    onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10$lambda$9$lambda$8 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10$lambda$9$lambda$8(UpdateRecurringPaymentOrderActivity.this);
                    return onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10$lambda$9$lambda$8;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function0 = (Function0) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceableGroup(-1614864554);
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
        composer.startReplaceableGroup(-924953623);
        ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderMainViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, function0);
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        UpdateRecurringPaymentOrderMainScreenKt.UpdateRecurringPaymentOrderMainScreen(paddingValues, navHostController2, (UpdateRecurringPaymentOrderMainViewModel) resolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$10$lambda$9$lambda$8(UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity) {
        return ParametersHolderKt.parametersOf(updateRecurringPaymentOrderActivity.getIntent().getExtras());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$12(MutableState mutableState, SmithersContext smithersContext, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)96@4175L144,96@4154L165,99@4352L193:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1771705370, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:96)");
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 1801813258, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
        boolean changed = composer.changed(mutableState) | composer.changedInstance(smithersContext);
        UpdateRecurringPaymentOrderActivity$onCreate$1$1$1$2$1$1$2$1$1 rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new UpdateRecurringPaymentOrderActivity$onCreate$1$1$1$2$1$1$2$1$1(smithersContext, mutableState, null);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
        UpdateRecurringPaymentOrderResultScreenKt.UpdateRecurringPaymentOrderResultScreen(paddingValues, (UpdateRecurringPaymentOrderRoute.Result) NavBackStackEntryKt.toRoute(it, Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.Result.class)), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(MutableState mutableState, SmithersContext smithersContext, PaddingValues paddingValues, final UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)105@4717L138,105@4696L159,112@5094L459,109@4889L698:UpdateRecurringPaymentOrderActivity.kt#kpo5p4");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(117767865, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderActivity.kt:105)");
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 1505770467, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
        boolean changed = composer.changed(mutableState) | composer.changedInstance(smithersContext);
        UpdateRecurringPaymentOrderActivity$onCreate$1$1$1$2$1$1$3$1$1 rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new UpdateRecurringPaymentOrderActivity$onCreate$1$1$1$2$1$1$3$1$1(smithersContext, mutableState, null);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
        UpdateRecurringPaymentOrderRoute.UpdateAmount updateAmount = (UpdateRecurringPaymentOrderRoute.UpdateAmount) NavBackStackEntryKt.toRoute(it, Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.UpdateAmount.class));
        ComposerKt.sourceInformationMarkerStart(composer, 1505782852, "CC(remember):UpdateRecurringPaymentOrderActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(updateRecurringPaymentOrderActivity) | composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                    onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14 = UpdateRecurringPaymentOrderActivity.onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(UpdateRecurringPaymentOrderActivity.this, navHostController, (BigDecimal) obj);
                    return onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        UpdateRecurringPaymentAmountScreenKt.UpdateRecurringPaymentAmountScreen(updateAmount, paddingValues, (Function1) rememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$22$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(UpdateRecurringPaymentOrderActivity updateRecurringPaymentOrderActivity, NavHostController navHostController, BigDecimal it) {
        AppRoute.RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder;
        Intrinsics.checkNotNullParameter(it, "it");
        Bundle extras = updateRecurringPaymentOrderActivity.getIntent().getExtras();
        updateRecurringPaymentOrderActivity.getIntent().putExtra("route", (extras == null || (routeToUpdateRecurringPaymentOrder = (AppRoute.RouteToUpdateRecurringPaymentOrder) ((Parcelable) BundleCompat.getParcelable(extras, "route", AppRoute.RouteToUpdateRecurringPaymentOrder.class))) == null) ? null : AppRoute.RouteToUpdateRecurringPaymentOrder.copy$default(routeToUpdateRecurringPaymentOrder, null, null, it, 0, null, null, 59, null));
        NavController.navigate$default(navHostController, UpdateRecurringPaymentOrderRoute.Main.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }
}
