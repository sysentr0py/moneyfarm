package com.moneyfarm.sections.pension.transferonly;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.TextKt;
import androidx.compose.material.navigation.BottomSheetNavigator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.window.DialogProperties;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.SavedStateHandle;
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
import androidx.navigation.compose.NavHostKt;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.pension.add.FindCheckTransferContract;
import com.moneyfarm.sections.pension.add.FindCheckTransferResult;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOConfirmationScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOEmptyScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOErrorScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOLoadingScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOPolicyScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOProviderScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOReviewDeleteTransferScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardUnsureBottomSheetKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOValidationDatePickerDialogKt;
import com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt;
import defpackage.isNotAttached;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KType;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: TransferOnlyActivity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001a²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "Lkotlin/Lazy;", "findCheckTransferLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/os/Bundle;", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Companion", "app_playStoreRelease", "currentBackStackEntry", "Landroidx/navigation/NavBackStackEntry;", "showBackArrow"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TransferOnlyActivity extends MfAbsPinActivity implements ITrackableScreen {
    private final boolean edgeToEdgeContent;
    private final ActivityResultLauncher<Bundle> findCheckTransferLauncher;
    private final boolean restoreSavedInstanceState;

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public TransferOnlyActivity() {
        final TransferOnlyActivity transferOnlyActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = transferOnlyActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), qualifier, objArr);
            }
        });
        this.findCheckTransferLauncher = registerForActivityResult(new FindCheckTransferContract(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                TransferOnlyActivity.findCheckTransferLauncher$lambda$0(TransferOnlyActivity.this, (FindCheckTransferResult) obj);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void findCheckTransferLauncher$lambda$0(TransferOnlyActivity transferOnlyActivity, FindCheckTransferResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result, FindCheckTransferResult.Success.INSTANCE)) {
            transferOnlyActivity.finish();
        } else if (!Intrinsics.areEqual(result, FindCheckTransferResult.Cancelled.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(488778471, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$74$lambda$73;
                onCreate$lambda$74$lambda$73 = TransferOnlyActivity.onCreate$lambda$74$lambda$73(TransferOnlyActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$74$lambda$73;
            }
        }));
        frameLayout.addView(composeView);
        getViewTracking().registerTracker(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73(final TransferOnlyActivity transferOnlyActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@4314L13568,89@4299L13583:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(488778471, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous> (TransferOnlyActivity.kt:89)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(961794403, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72;
                    onCreate$lambda$74$lambda$73$lambda$72 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72(TransferOnlyActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72(final TransferOnlyActivity transferOnlyActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@4356L13504,90@4340L13520:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(961794403, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:90)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1362491459, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71(TransferOnlyActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71(final TransferOnlyActivity transferOnlyActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@4409L7,92@4462L193,96@4711L45,97@4805L43,98@4920L30,99@5000L227,134@6928L137,138@7153L10681,133@6855L10979:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1362491459, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:91)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, composer, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -610721776, "CC(remember):TransferOnlyActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                composer.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, composer, 0);
            NavBackStackEntry onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$2 = onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$2(NavHostControllerKt.currentBackStackEntryAsState(rememberNavController, composer, 0));
            ComposerKt.sourceInformationMarkerStart(composer, -610712346, "CC(remember):TransferOnlyActivity.kt#9igjgp");
            boolean changed = composer.changed(onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$2);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$4$lambda$3;
                        onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$4$lambda$3 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$4$lambda$3(NavHostController.this);
                        return Boolean.valueOf(onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$4$lambda$3);
                    }
                });
                composer.updateRememberedValue(rememberedValue2);
            }
            final State state = (State) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(1139830362, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$10;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$10 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$10(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$10;
                }
            }, composer, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1594920207, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70(SmithersContext.this, state, rememberNavController, transferOnlyActivity, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70;
                }
            }, composer, 54), composer, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$4$lambda$3(NavHostController navHostController) {
        return navHostController.getPreviousBackStackEntry() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate(final NavHostController navHostController, TransferOnlyRoute transferOnlyRoute) {
        NavDestination destination;
        if (Intrinsics.areEqual(transferOnlyRoute, TransferOnlyRoute.Provider.INSTANCE)) {
            NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
            String route = (currentBackStackEntry == null || (destination = currentBackStackEntry.getDestination()) == null) ? null : destination.getRoute();
            if (Intrinsics.areEqual(route, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Empty.class).getQualifiedName()) || Intrinsics.areEqual(route, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Confirmation.class).getQualifiedName())) {
                navHostController.navigate((NavHostController) transferOnlyRoute, new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7;
                        onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7(NavHostController.this, (NavOptionsBuilder) obj);
                        return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7;
                    }
                });
                return;
            } else {
                NavController.navigate$default(navHostController, transferOnlyRoute, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                return;
            }
        }
        if ((transferOnlyRoute instanceof TransferOnlyRoute.Confirmation) || Intrinsics.areEqual(transferOnlyRoute, TransferOnlyRoute.Empty.INSTANCE) || Intrinsics.areEqual(transferOnlyRoute, TransferOnlyRoute.Review.INSTANCE)) {
            navHostController.navigate((NavHostController) transferOnlyRoute, new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9(NavHostController.this, (NavOptionsBuilder) obj);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9;
                }
            });
        } else {
            NavController.navigate$default(navHostController, transferOnlyRoute, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7(NavHostController navHostController, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(navHostController.getGraph().getId(), new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda45
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7$lambda$6;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7$lambda$6 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7$lambda$6((PopUpToBuilder) obj);
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7$lambda$6;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$7$lambda$6(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9(NavHostController navHostController, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(navHostController.getGraph().getId(), new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9$lambda$8;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9$lambda$8 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9$lambda$8((PopUpToBuilder) obj);
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9$lambda$8;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate$lambda$9$lambda$8(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$10(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C135@6966L65:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1139830362, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:135)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 0, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70(final SmithersContext smithersContext, final State state, final NavHostController navHostController, final TransferOnlyActivity transferOnlyActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@7244L1750,167@9029L8775,139@7187L10617:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1594920207, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:139)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(1657603538, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18(SmithersContext.this, state, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(2039898809, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69(NavHostController.this, transferOnlyActivity, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18(final SmithersContext smithersContext, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@7349L166,145@7578L784,157@8418L496,141@7286L1670:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1657603538, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:141)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1825604603, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$11;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$11 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$11(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$11;
                }
            }, composer, 54), null, null, false, ComposableLambdaKt.rememberComposableLambda(-1821610241, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13(State.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-1835895960, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17(SmithersContext.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17;
                }
            }, composer, 54), null, composer, 221190, 78);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$11(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C143@7399L70:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1825604603, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:143)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14837getPensionTransferTransferOnlyPageTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13(final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@7642L674,146@7628L688:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1821610241, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:146)");
            }
            NavBackButtonKt.NavBackButton(null, ComposableLambdaKt.rememberComposableLambda(-294213713, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13$lambda$12;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13$lambda$12 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13$lambda$12(State.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$13$lambda$12(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-294213713, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:147)");
            }
            if (onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$5(state)) {
                composer.startReplaceGroup(1107603849);
                ComposerKt.sourceInformation(composer, "148@7773L26");
                NavBackButtonKt.NavBackButtonDefaultIcon(null, composer, 0, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1107755036);
                ComposerKt.sourceInformation(composer, "151@7993L74,150@7917L295");
                IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(com.moneyfarm.designSystem.R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17(final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C158@8489L2,158@8493L375,158@8468L400:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1835895960, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:158)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 935543370, "CC(remember):TransferOnlyActivity.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda42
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
            IconButtonKt.IconButton((Function0) rememberedValue, null, false, null, ComposableLambdaKt.rememberComposableLambda(892324428, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17$lambda$16;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17$lambda$16 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17$lambda$16(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17$lambda$16;
                }
            }, composer, 54), composer, 24582, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$18$lambda$17$lambda$16(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C159@8547L271:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(892324428, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:159)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69(final NavHostController navHostController, final TransferOnlyActivity transferOnlyActivity, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)169@9107L7,170@9210L46,175@9488L8282,172@9294L8476:TransferOnlyActivity.kt#z6u38u");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2039898809, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:169)");
            }
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            Bundle extras = ((ComponentActivity) consume).getIntent().getExtras();
            ComposerKt.sourceInformationMarkerStart(composer, 1837674311, "CC(remember):TransferOnlyActivity.kt#9igjgp");
            boolean changed = composer.changed(extras);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = TransferOnlyRoute.Loading.INSTANCE;
                composer.updateRememberedValue(rememberedValue);
            }
            TransferOnlyRoute.Loading loading = (TransferOnlyRoute.Loading) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1837691443, "CC(remember):TransferOnlyActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(navHostController) | composer.changedInstance(transferOnlyActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67;
                        onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67(NavHostController.this, transferOnlyActivity, (NavGraphBuilder) obj);
                        return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, loading, (Modifier) null, (Alignment) null, (KClass<?>) null, (Map<KType, NavType<?>>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, (Function1<? super NavGraphBuilder, Unit>) rememberedValue2, composer, 0, 0, 2044);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67(final NavHostController navHostController, final TransferOnlyActivity transferOnlyActivity, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1782154136, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Loading.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(799233665, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$24;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$24 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$24(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$24;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Provider.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(-871363872, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$26;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$26 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$26(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$26;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Policy.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        ComposableLambda composableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(1753005887, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$28;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$28 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$28(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$28;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Value.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance4);
        ComposableLambda composableLambdaInstance5 = ComposableLambdaKt.composableLambdaInstance(82408350, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33(NavHostController.this, transferOnlyActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.SafeGuard.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance5);
        ComposableLambda composableLambdaInstance6 = ComposableLambdaKt.composableLambdaInstance(-1588189187, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$35;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$35 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$35(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$35;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Review.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance6);
        ComposableLambda composableLambdaInstance7 = ComposableLambdaKt.composableLambdaInstance(1036180572, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38(NavHostController.this, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Error.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance7);
        ComposableLambda composableLambdaInstance8 = ComposableLambdaKt.composableLambdaInstance(-634416965, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43(NavHostController.this, transferOnlyActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Empty.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance8);
        ComposableLambda composableLambdaInstance9 = ComposableLambdaKt.composableLambdaInstance(1989952794, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48(NavHostController.this, transferOnlyActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48;
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.Confirmation.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance9);
        ComposableLambda composableLambdaInstance10 = ComposableLambdaKt.composableLambdaInstance(1918388219, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54(TransferOnlyActivity.this, navHostController, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54;
            }
        });
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.ProviderSearch.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), composableLambdaInstance10);
        ComposableLambda composableLambdaInstance11 = ComposableLambdaKt.composableLambdaInstance(-1423798748, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57(NavHostController.this, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57;
            }
        });
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.ReviewDeleteTransfer.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), composableLambdaInstance11);
        ComposableLambda composableLambdaInstance12 = ComposableLambdaKt.composableLambdaInstance(1200571011, true, new Function4() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63(TransferOnlyActivity.this, navHostController, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63;
            }
        });
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.SafeguardUnsure.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), composableLambdaInstance12);
        ComposableLambda composableLambdaInstance13 = ComposableLambdaKt.composableLambdaInstance(467896533, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66;
                onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66(NavHostController.this, (NavBackStackEntry) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66;
            }
        });
        NavGraphBuilderKt.dialog(NavHost, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.ValidationDate.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null), composableLambdaInstance13);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22(final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)177@9643L199,177@9614L229:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1782154136, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:177)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1041823809, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22$lambda$21$lambda$20;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22$lambda$21$lambda$20 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22$lambda$21$lambda$20(NavHostController.this, (TransferOnlyRoute) obj);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22$lambda$21$lambda$20;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOLoadingScreenKt.TOLoadingScreen(null, (Function1) rememberedValue, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$22$lambda$21$lambda$20(NavHostController navHostController, TransferOnlyRoute route) {
        Intrinsics.checkNotNullParameter(route, "route");
        navHostController.popBackStack();
        onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate(navHostController, route);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$24(NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)183@10059L12,183@10029L43:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(799233665, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:183)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -735590899, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$2$1$1 rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$2$1$1(navHostController);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOProviderScreenKt.TOProviderScreen(null, (Function1) ((KFunction) rememberedValue), composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$26(NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)186@10266L12,186@10238L41:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-871363872, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:186)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 137944108, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$3$1$1 rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$3$1$1(navHostController);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOPolicyScreenKt.TOPolicyScreen(null, (Function1) ((KFunction) rememberedValue), composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$28(NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)189@10471L12,189@10444L40:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1753005887, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:189)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1011479723, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$4$1$1 rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$4$1$1(navHostController);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOValueScreenKt.TOValueScreen(null, (Function1) ((KFunction) rememberedValue), composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33(NavHostController navHostController, final TransferOnlyActivity transferOnlyActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)193@10733L12,194@10805L866,192@10653L1064:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(82408350, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:192)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1885017066, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$5$1$1 rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$5$1$1(navHostController);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Function1 function1 = (Function1) ((KFunction) rememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer, 1885020224, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferOnlyActivity);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33$lambda$32$lambda$31;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33$lambda$32$lambda$31 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33$lambda$32$lambda$31(TransferOnlyActivity.this, (TransferOnlyRoute.TO2FCTransfer) obj);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33$lambda$32$lambda$31;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOSafeguardScreenKt.TOSafeguardScreen(null, function1, (Function1) rememberedValue2, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$33$lambda$32$lambda$31(TransferOnlyActivity transferOnlyActivity, TransferOnlyRoute.TO2FCTransfer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityResultLauncher<Bundle> activityResultLauncher = transferOnlyActivity.findCheckTransferLauncher;
        Bundle bundle = new Bundle();
        bundle.putSerializable(AddPensionActivity.STEP_ID, AppRoute.RouteToFindCheckAndTransferJourney.Step.CurrentlyContributing);
        bundle.putString(TransferOnlyRoute.ARG_PROVIDER_NAME, it.getProviderName());
        bundle.putString(TransferOnlyRoute.ARG_POLICY_NUMBER, it.getPolicyNumber());
        bundle.putString(TransferOnlyRoute.ARG_TOTAL_VALUE, it.getTotalValue());
        activityResultLauncher.launch(bundle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$35(NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)207@11915L12,207@11883L45:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1588189187, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:207)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1536416119, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$6$1$1 rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$6$1$1(navHostController);
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOReviewScreenKt.TransferOnlyReview(null, (Function1) ((KFunction) rememberedValue), composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38(final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        String str;
        SavedStateHandle savedStateHandle;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)212@12273L124,212@12236L161:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1036180572, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:210)");
        }
        NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
        if (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || (str = (String) savedStateHandle.get("retry")) == null) {
            str = "";
        }
        String str2 = str;
        ComposerKt.sourceInformationMarkerStart(composer, -662875624, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38$lambda$37$lambda$36;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38$lambda$37$lambda$36 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38$lambda$37$lambda$36(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38$lambda$37$lambda$36;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOErrorScreenKt.TOErrorScreen(str2, null, (Function0) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$38$lambda$37$lambda$36(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43(final NavHostController navHostController, final TransferOnlyActivity transferOnlyActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)217@12593L134,219@12745L172,217@12562L356:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-634416965, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:217)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 210655265, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$40$lambda$39;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$40$lambda$39 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$40$lambda$39(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$40$lambda$39;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 210660167, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferOnlyActivity);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$42$lambda$41;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$42$lambda$41 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$42$lambda$41(TransferOnlyActivity.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$42$lambda$41;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOEmptyScreenKt.TOEmptyScreen(function0, (Function0) rememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$40$lambda$39(NavHostController navHostController) {
        onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate(navHostController, TransferOnlyRoute.Provider.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$43$lambda$42$lambda$41(TransferOnlyActivity transferOnlyActivity) {
        AppRouter.navigateTo$default(transferOnlyActivity.getAppRouter(), transferOnlyActivity, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48(final NavHostController navHostController, final TransferOnlyActivity transferOnlyActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        SavedStateHandle savedStateHandle;
        Integer num;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)227@13422L142,230@13630L180,225@13248L608:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1989952794, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:224)");
        }
        NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
        int intValue = (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || (num = (Integer) savedStateHandle.get("numberOfTransfers")) == null) ? 1 : num.intValue();
        ComposerKt.sourceInformationMarkerStart(composer, 1084200552, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$45$lambda$44;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$45$lambda$44 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$45$lambda$44(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$45$lambda$44;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1084207246, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferOnlyActivity);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$47$lambda$46;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$47$lambda$46 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$47$lambda$46(TransferOnlyActivity.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$47$lambda$46;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOConfirmationScreenKt.TOConfirmationScreen(intValue, function0, (Function0) rememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$45$lambda$44(NavHostController navHostController) {
        onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate(navHostController, TransferOnlyRoute.Provider.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$48$lambda$47$lambda$46(TransferOnlyActivity transferOnlyActivity) {
        AppRouter.navigateTo$default(transferOnlyActivity.getAppRouter(), transferOnlyActivity, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54(final TransferOnlyActivity transferOnlyActivity, final NavHostController navHostController, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)237@14117L572,245@14751L132,236@14031L898:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1918388219, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:236)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1030113271, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferOnlyActivity) | composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$51$lambda$50;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$51$lambda$50 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$51$lambda$50(TransferOnlyActivity.this, navHostController);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$51$lambda$50;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1030133119, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$53$lambda$52;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$53$lambda$52 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$53$lambda$52(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$53$lambda$52;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOSearchProviderScreenKt.TransferOnlyProviderSearch(null, function0, (Function0) rememberedValue2, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$51$lambda$50(TransferOnlyActivity transferOnlyActivity, NavHostController navHostController) {
        ActivityResultLauncher<Bundle> activityResultLauncher = transferOnlyActivity.findCheckTransferLauncher;
        Bundle bundle = new Bundle();
        bundle.putSerializable(AddPensionActivity.STEP_ID, AppRoute.RouteToFindCheckAndTransferJourney.Step.ManualProvider);
        activityResultLauncher.launch(bundle);
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$54$lambda$53$lambda$52(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57(final NavHostController navHostController, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        String str;
        SavedStateHandle savedStateHandle;
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)253@15310L124,253@15259L175:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1423798748, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:251)");
        }
        NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
        if (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || (str = (String) savedStateHandle.get("transferId")) == null) {
            str = "";
        }
        String str2 = str;
        ComposerKt.sourceInformationMarkerStart(composer, 1823978592, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57$lambda$56$lambda$55;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57$lambda$56$lambda$55 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57$lambda$56$lambda$55(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57$lambda$56$lambda$55;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen(str2, null, (Function0) rememberedValue, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$57$lambda$56$lambda$55(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$60$lambda$59(TransferOnlyActivity transferOnlyActivity, TransferOnlyRoute.TO2FCTransfer to2Fct) {
        Intrinsics.checkNotNullParameter(to2Fct, "to2Fct");
        ActivityResultLauncher<Bundle> activityResultLauncher = transferOnlyActivity.findCheckTransferLauncher;
        Bundle bundle = new Bundle();
        bundle.putSerializable(AddPensionActivity.STEP_ID, AppRoute.RouteToFindCheckAndTransferJourney.Step.CurrentlyContributing);
        bundle.putString(TransferOnlyRoute.ARG_PROVIDER_NAME, to2Fct.getProviderName());
        bundle.putString(TransferOnlyRoute.ARG_POLICY_NUMBER, to2Fct.getPolicyNumber());
        bundle.putString(TransferOnlyRoute.ARG_TOTAL_VALUE, to2Fct.getTotalValue());
        activityResultLauncher.launch(bundle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$62$lambda$61(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66(final NavHostController navHostController, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)282@17566L124,282@17537L153:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(467896533, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:282)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1322995343, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOValidationDatePickerDialogKt.TOValidationDatePickerDialog(null, (Function0) rememberedValue, composer, 0, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Pension;
    }

    /* compiled from: TransferOnlyActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) TransferOnlyActivity.class));
            }
        }
    }

    private static final NavBackStackEntry onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$2(State<NavBackStackEntry> state) {
        return state.getValue();
    }

    private static final boolean onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$5(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63(final TransferOnlyActivity transferOnlyActivity, final NavHostController navHostController, ColumnScope bottomSheet, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)266@16239L888,276@17189L132,260@15745L1622:TransferOnlyActivity.kt#z6u38u");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1200571011, i, -1, "com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferOnlyActivity.kt:258)");
        }
        TransferOnlyRoute.SafeguardUnsure safeguardUnsure = (TransferOnlyRoute.SafeguardUnsure) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(TransferOnlyRoute.SafeguardUnsure.class));
        TransferOnlyRoute.TO2FCTransfer tO2FCTransfer = new TransferOnlyRoute.TO2FCTransfer(safeguardUnsure.getProviderName(), safeguardUnsure.getPolicyNumber(), safeguardUnsure.getTotalValue());
        ComposerKt.sourceInformationMarkerStart(composer, -1597438565, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferOnlyActivity);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$60$lambda$59;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$60$lambda$59 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$60$lambda$59(TransferOnlyActivity.this, (TransferOnlyRoute.TO2FCTransfer) obj);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$60$lambda$59;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1597408921, "CC(remember):TransferOnlyActivity.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$62$lambda$61;
                    onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$62$lambda$61 = TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$62$lambda$61(NavHostController.this);
                    return onCreate$lambda$74$lambda$73$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$63$lambda$62$lambda$61;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TOSafeguardUnsureBottomSheetKt.TOSafeguardUnsureBottomSheet(tO2FCTransfer, function1, (Function0) rememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
