package com.moneyfarm.sections.transferisa.composables;

import android.app.Activity;
import android.os.Build;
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
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.TextKt;
import androidx.compose.material.navigation.BottomSheetNavigator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.NavOptionsBuilderKt;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.composeext.permissions.PermissionsRequesterKt;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.transferisa.TransferIsaRoute;
import com.moneyfarm.sections.transferisa.TransferIsaViewModel;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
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
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: TransferIsaScreen.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0019X\u008a\u0084\u0002"}, d2 = {"TransferIsaScreen", "", "viewModel", "Lcom/moneyfarm/sections/transferisa/TransferIsaViewModel;", "setLoading", "Lkotlin/Function1;", "", "(Lcom/moneyfarm/sections/transferisa/TransferIsaViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "hasBackStack", "state", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState;", "loading", "error", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectProviderUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaProviderPickerUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaReferenceUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTotalValueUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaYtdContributionUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaRecapUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignedDocumentUiState;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaConfirmationUiState;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$128(TransferIsaViewModel transferIsaViewModel, Function1 function1, int i, Composer composer, int i2) {
        TransferIsaScreen(transferIsaViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TransferIsaScreen(final TransferIsaViewModel viewModel, final Function1<? super Boolean, Unit> setLoading, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(setLoading, "setLoading");
        Composer startRestartGroup = composer.startRestartGroup(84369968);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaScreen)N(viewModel,setLoading)53@2519L121,57@2661L23,58@2716L45,59@2786L43,60@2854L34,61@2939L92,66@3086L275,76@3401L16409,65@3037L16773,442@19837L75,442@19816L96:TransferIsaScreen.kt#m1fsll");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(setLoading) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(84369968, i2, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen (TransferIsaScreen.kt:52)");
            }
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            startRestartGroup.startReplaceableGroup(-1168520582);
            Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(855682618);
            boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            final AppRouter appRouter = (AppRouter) rememberedValue;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -524829155, "CC(remember):TransferIsaScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new BottomSheetNavigator(rememberModalBottomSheetState);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -524824750, "CC(remember):TransferIsaScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -524821972, "CC(remember):TransferIsaScreen.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new NavController.OnDestinationChangedListener() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda34
                    @Override // androidx.navigation.NavController.OnDestinationChangedListener
                    public final void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle) {
                        TransferIsaScreenKt.TransferIsaScreen$lambda$5$lambda$4(MutableState.this, navController, navDestination, bundle);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            rememberNavController.addOnDestinationChangedListener((NavController.OnDestinationChangedListener) rememberedValue4);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-280089927, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaScreen$lambda$6;
                    TransferIsaScreen$lambda$6 = TransferIsaScreenKt.TransferIsaScreen$lambda$6(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaScreen$lambda$6;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-2115054398, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaScreen$lambda$126;
                    TransferIsaScreen$lambda$126 = TransferIsaScreenKt.TransferIsaScreen$lambda$126(TransferIsaViewModel.this, mutableState, rememberNavController, setLoading, rememberModalBottomSheetState, appRouter, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaScreen$lambda$126;
                }
            }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            startRestartGroup = startRestartGroup;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -524281253, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            TransferIsaScreenKt$TransferIsaScreen$4$1 rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new TransferIsaScreenKt$TransferIsaScreen$4$1(viewModel, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaScreen$lambda$128;
                    TransferIsaScreen$lambda$128 = TransferIsaScreenKt.TransferIsaScreen$lambda$128(TransferIsaViewModel.this, setLoading, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaScreen$lambda$128;
                }
            });
        }
    }

    private static final boolean TransferIsaScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TransferIsaScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TransferIsaScreen$lambda$5$lambda$4(MutableState mutableState, NavController controller, NavDestination navDestination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(navDestination, "<unused var>");
        TransferIsaScreen$lambda$3(mutableState, controller.getPreviousBackStackEntry() != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$6(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@3100L251:TransferIsaScreen.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-280089927, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous> (TransferIsaScreen.kt:67)");
            }
            BottomSheetContentKt.BottomSheetContent(null, PaddingKt.m1218PaddingValuesa9UjIt4$default(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 10, null), null, null, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 0, 29);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126(final TransferIsaViewModel transferIsaViewModel, final MutableState mutableState, final NavHostController navHostController, final Function1 function1, final ModalBottomSheetState modalBottomSheetState, final AppRouter appRouter, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3444L473,94@3928L15876,77@3411L16393:TransferIsaScreen.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2115054398, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous> (TransferIsaScreen.kt:77)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(793350209, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaScreen$lambda$126$lambda$9;
                    TransferIsaScreen$lambda$126$lambda$9 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$9(TransferIsaViewModel.this, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaScreen$lambda$126$lambda$9;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(280436730, true, new Function3() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TransferIsaScreen$lambda$126$lambda$125;
                    TransferIsaScreen$lambda$126$lambda$125 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125(NavHostController.this, transferIsaViewModel, function1, modalBottomSheetState, appRouter, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TransferIsaScreen$lambda$126$lambda$125;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$9(final TransferIsaViewModel transferIsaViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3501L130,85@3670L215,79@3462L441:TransferIsaScreen.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(793350209, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous> (TransferIsaScreen.kt:79)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1771639944, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaScreen$lambda$126$lambda$9$lambda$7;
                    TransferIsaScreen$lambda$126$lambda$9$lambda$7 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$9$lambda$7(TransferIsaViewModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaScreen$lambda$126$lambda$9$lambda$7;
                }
            }, composer, 54), null, null, false, ComposableLambdaKt.rememberComposableLambda(-674559500, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaScreen$lambda$126$lambda$9$lambda$8;
                    TransferIsaScreen$lambda$126$lambda$9$lambda$8 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$9$lambda$8(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaScreen$lambda$126$lambda$9$lambda$8;
                }
            }, composer, 54), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$9$lambda$7(TransferIsaViewModel transferIsaViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3527L82:TransferIsaScreen.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1771639944, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:81)");
            }
            TextKt.m2626Text4IGK_g(transferIsaViewModel.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$9$lambda$8(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:TransferIsaScreen.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-674559500, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:86)");
            }
            if (TransferIsaScreen$lambda$2(mutableState)) {
                composer.startReplaceGroup(349959335);
                ComposerKt.sourceInformation(composer, "87@3744L15");
                NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(350035750);
                ComposerKt.sourceInformation(composer, "89@3821L16");
                NavBackButtonKt.NavCloseButton(null, null, composer, 0, 3);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125(final NavHostController navHostController, final TransferIsaViewModel transferIsaViewModel, final Function1 function1, final ModalBottomSheetState modalBottomSheetState, final AppRouter appRouter, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)98@4093L15701,95@3953L15841:TransferIsaScreen.kt#m1fsll");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(280436730, i2, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous> (TransferIsaScreen.kt:95)");
            }
            TransferIsaRoute.SelectPortfolio selectPortfolio = TransferIsaRoute.SelectPortfolio.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1083221137, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(transferIsaViewModel) | composer.changed(function1) | ((i2 & 14) == 4) | composer.changedInstance(navHostController) | composer.changedInstance(modalBottomSheetState) | composer.changedInstance(appRouter);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function12 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123(TransferIsaViewModel.this, function1, padding, navHostController, modalBottomSheetState, appRouter, (NavGraphBuilder) obj);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123;
                    }
                };
                composer.updateRememberedValue(function12);
                rememberedValue = function12;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, selectPortfolio, null, null, null, null, (Function1) rememberedValue, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123(final TransferIsaViewModel transferIsaViewModel, final Function1 function1, final PaddingValues paddingValues, final NavHostController navHostController, final ModalBottomSheetState modalBottomSheetState, final AppRouter appRouter, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1218973794, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25(TransferIsaViewModel.this, function1, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.SelectPortfolio.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-1611165493, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.SelectProvider.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, TransferIsaRoute.ProviderPicker.ROUTE, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(1287772485, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39(TransferIsaViewModel.this, paddingValues, modalBottomSheetState, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39;
            }
        }), 6, (Object) null);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(-1198259286, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.Reference.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        ComposableLambda composableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(-785353079, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.TotalValue.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance4);
        ComposableLambda composableLambdaInstance5 = ComposableLambdaKt.composableLambdaInstance(-372446872, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.TransferType.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance5);
        ComposableLambda composableLambdaInstance6 = ComposableLambdaKt.composableLambdaInstance(40459335, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.YtdContribution.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance6);
        ComposableLambda composableLambdaInstance7 = ComposableLambdaKt.composableLambdaInstance(453365542, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.PreviousYearContribution.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance7);
        ComposableLambda composableLambdaInstance8 = ComposableLambdaKt.composableLambdaInstance(866271749, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79(TransferIsaViewModel.this, paddingValues, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.Recap.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance8);
        ComposableLambda composableLambdaInstance9 = ComposableLambdaKt.composableLambdaInstance(1279177956, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99(TransferIsaViewModel.this, function1, navHostController, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.Signature.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance9);
        ComposableLambda composableLambdaInstance10 = ComposableLambdaKt.composableLambdaInstance(1692084163, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117(TransferIsaViewModel.this, function1, navHostController, paddingValues, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.SignedDocument.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance10);
        ComposableLambda composableLambdaInstance11 = ComposableLambdaKt.composableLambdaInstance(919772341, true, new Function4() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122(TransferIsaViewModel.this, paddingValues, appRouter, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(TransferIsaRoute.Confirmation.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25(final TransferIsaViewModel transferIsaViewModel, Function1 function1, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)100@4207L7,101@4299L16,102@4351L127,105@4512L149,109@4707L67,109@4683L91,113@4818L288,113@4796L310,134@5788L75,134@5767L96:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1218973794, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:100)");
        }
        ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localActivity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ComponentActivity componentActivity = (ComponentActivity) consume;
        final State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getSelectPortfolioFlow(), null, composer, 0, 1);
        ComposerKt.sourceInformationMarkerStart(composer, -1092249407, "CC(remember):TransferIsaScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$12$lambda$11;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$12$lambda$11 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$12$lambda$11(State.this);
                    return Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$12$lambda$11);
                }
            });
            composer.updateRememberedValue(rememberedValue);
        }
        State state = (State) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1092244233, "CC(remember):TransferIsaScreen.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$15$lambda$14;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$15$lambda$14 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$15$lambda$14(State.this);
                    return Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$15$lambda$14);
                }
            });
            composer.updateRememberedValue(rememberedValue2);
        }
        State state2 = (State) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Boolean valueOf = Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$13(state));
        ComposerKt.sourceInformationMarkerStart(composer, -1092238075, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changed = composer.changed(function1);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$1$1$1(function1, state, null);
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
        Boolean valueOf2 = Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$16(state2));
        ComposerKt.sourceInformationMarkerStart(composer, -1092234302, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(componentActivity);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$1$2$1(componentActivity, state2, null);
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
        LiveDataResult<TransferIsaSelectPortfolioUiState> TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10(collectAsState);
        LiveDataResult.Success success = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10 instanceof LiveDataResult.Success ? (LiveDataResult.Success) TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10 : null;
        TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState = success != null ? (TransferIsaSelectPortfolioUiState) success.getData() : null;
        if (transferIsaSelectPortfolioUiState == null) {
            composer.startReplaceGroup(500833088);
        } else {
            composer.startReplaceGroup(500833089);
            ComposerKt.sourceInformation(composer, "*125@5384L151,128@5578L119,122@5200L523");
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
            ComposerKt.sourceInformationMarkerStart(composer, -1848765983, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(transferIsaViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$20$lambda$19;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$20$lambda$19 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$20$lambda$19(TransferIsaViewModel.this, (String) obj, (String) obj2);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$20$lambda$19;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function2 function2 = (Function2) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1848759807, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(navHostController);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$22$lambda$21;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$22$lambda$21 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$22$lambda$21(NavHostController.this);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$22$lambda$21;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio(transferIsaSelectPortfolioUiState, function2, (Function0) rememberedValue6, padding, composer, 0, 0);
        }
        composer.endReplaceGroup();
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -1092203475, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance4 = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue7 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$1$4$1(transferIsaViewModel, null);
            composer.updateRememberedValue(rememberedValue7);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$12$lambda$11(State state) {
        LiveDataResult<TransferIsaSelectPortfolioUiState> TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10(state);
        LiveDataResult.Loading loading = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10 instanceof LiveDataResult.Loading ? (LiveDataResult.Loading) TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10 : null;
        return loading != null && loading.getLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$15$lambda$14(State state) {
        return (TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10(state) instanceof LiveDataResult.ErrorException) || (TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10(state) instanceof LiveDataResult.Failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$20$lambda$19(TransferIsaViewModel transferIsaViewModel, String portfolioId, String portfolioName) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        transferIsaViewModel.onPortfolioSelected(portfolioId, portfolioName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$23$lambda$22$lambda$21(NavHostController navHostController) {
        NavController.navigate$default(navHostController, TransferIsaRoute.SelectProvider.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)140@6007L16,145@6215L117,148@6367L169,152@6575L106,142@6045L658:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1611165493, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:140)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getSelectProviderFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaSelectProviderUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$26 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$26(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, -2141803392, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$28$lambda$27;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$28$lambda$27 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$28$lambda$27(NavHostController.this);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$28$lambda$27;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -2141798476, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$30$lambda$29;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$30$lambda$29 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$30$lambda$29(TransferIsaViewModel.this, navHostController);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$30$lambda$29;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function02 = (Function0) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -2141791883, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$32$lambda$31;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$32$lambda$31 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$32$lambda$31(NavHostController.this);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$32$lambda$31;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaSelectProviderKt.TransferIsaSelectProvider(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$26, function0, function02, (Function0) rememberedValue3, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$28$lambda$27(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, TransferIsaRoute.ProviderPicker.ROUTE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$30$lambda$29(TransferIsaViewModel transferIsaViewModel, NavHostController navHostController) {
        transferIsaViewModel.onProviderSelected(null);
        NavController.navigate$default(navHostController, TransferIsaRoute.Reference.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$32$lambda$31(NavHostController navHostController) {
        NavController.navigate$default(navHostController, TransferIsaRoute.Reference.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final ModalBottomSheetState modalBottomSheetState, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)159@6854L16,160@6912L24,165@7127L99,168@7273L220,162@6958L557:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1287772485, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:159)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getProviderPickerFlow(), null, composer, 0, 1);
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
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaProviderPickerUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$34 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$34(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, 598787720, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$36$lambda$35;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$36$lambda$35 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$36$lambda$35(TransferIsaViewModel.this, (String) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$36$lambda$35;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function1 function1 = (Function1) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 598792513, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$38$lambda$37;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$38$lambda$37 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$38$lambda$37(TransferIsaViewModel.this, coroutineScope, modalBottomSheetState, (ProviderEntity) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$38$lambda$37;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaProviderPickerKt.TransferIsaProviderPicker(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$34, function1, (Function1) rememberedValue3, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$36$lambda$35(TransferIsaViewModel transferIsaViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferIsaViewModel.onProvidersPickerQueryChanged(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$38$lambda$37(TransferIsaViewModel transferIsaViewModel, CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState, ProviderEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferIsaViewModel.onProviderSelected(it);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$3$2$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)178@7649L16,183@7853L86,186@7978L109,180@7687L422:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1198259286, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:178)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getReferenceFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaReferenceUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$40 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$40(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, -475930016, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$42$lambda$41;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$42$lambda$41 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$42$lambda$41(TransferIsaViewModel.this, (String) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$42$lambda$41;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -475925993, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$44$lambda$43;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$44$lambda$43 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$44$lambda$43(NavHostController.this);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$44$lambda$43;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaReferenceKt.TransferIsaReference(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$40, function1, (Function0) rememberedValue2, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$42$lambda$41(TransferIsaViewModel transferIsaViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferIsaViewModel.onReferenceValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$44$lambda$43(NavHostController navHostController) {
        NavController.navigate$default(navHostController, TransferIsaRoute.TransferType.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)193@8245L16,198@8446L82,201@8571L84,204@8694L112,195@8283L545:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-785353079, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:193)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getTotalValueFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaTotalValueUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$46 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$46(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, 1189943611, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$48$lambda$47;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$48$lambda$47 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$48$lambda$47(TransferIsaViewModel.this, (BigDecimal) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$48$lambda$47;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1189947613, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$50$lambda$49;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$50$lambda$49 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$50$lambda$49(TransferIsaViewModel.this, ((Boolean) obj).booleanValue());
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$50$lambda$49;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function1 function12 = (Function1) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1189951577, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$52$lambda$51;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$52$lambda$51 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$52$lambda$51(NavHostController.this);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$52$lambda$51;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaTotalValueKt.TransferIsaTotalValue(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$46, function1, function12, (Function0) rememberedValue3, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$48$lambda$47(TransferIsaViewModel transferIsaViewModel, BigDecimal bigDecimal) {
        transferIsaViewModel.onTotalValue(bigDecimal);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$50$lambda$49(TransferIsaViewModel transferIsaViewModel, boolean z) {
        transferIsaViewModel.onTransferFull(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$52$lambda$51(NavHostController navHostController) {
        NavController.navigate$default(navHostController, TransferIsaRoute.YtdContribution.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)211@8968L16,216@9173L84,219@9296L107,213@9006L419:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-372446872, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:211)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getTransferTypeFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaTransferTypeUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$54 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$54(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, -1439149796, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$56$lambda$55;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$56$lambda$55 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$56$lambda$55(TransferIsaViewModel.this, (TransferIsaSourceEntity.AccountDetails.Type) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$56$lambda$55;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1439145837, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$58$lambda$57;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$58$lambda$57 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$58$lambda$57(NavHostController.this);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$58$lambda$57;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaTransferTypeKt.TransferIsaTransferType(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$54, function1, (Function0) rememberedValue2, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$56$lambda$55(TransferIsaViewModel transferIsaViewModel, TransferIsaSourceEntity.AccountDetails.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferIsaViewModel.onTransferType(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$58$lambda$57(NavHostController navHostController) {
        NavController.navigate$default(navHostController, TransferIsaRoute.TotalValue.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)226@9571L16,231@9785L87,234@9911L437,228@9609L761:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(40459335, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:226)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getYtdContributionFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaYtdContributionUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$60 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$60(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, 226724286, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$62$lambda$61;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$62$lambda$61 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$62$lambda$61(TransferIsaViewModel.this, (BigDecimal) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$62$lambda$61;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 226728668, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$64$lambda$63;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$64$lambda$63 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$64$lambda$63(TransferIsaViewModel.this, navHostController);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$64$lambda$63;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaYtdContributionKt.TransferIsaYtdContribution(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$60, function1, (Function0) rememberedValue2, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$62$lambda$61(TransferIsaViewModel transferIsaViewModel, BigDecimal bigDecimal) {
        transferIsaViewModel.onYtdContribution(bigDecimal);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$64$lambda$63(TransferIsaViewModel transferIsaViewModel, NavHostController navHostController) {
        if (transferIsaViewModel.isFullTransferSelected()) {
            transferIsaViewModel.onTrackEvent(new TrackableEvent.TransferIsaFormCompleted());
            NavController.navigate$default(navHostController, TransferIsaRoute.Recap.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        } else {
            NavController.navigate$default(navHostController, TransferIsaRoute.PreviousYearContribution.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)246@10534L16,251@10752L100,254@10901L96,257@11036L196,248@10572L682:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(453365542, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:246)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getPreviousYearContributionFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaPreviousYearContributionUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$66 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$66(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, 1892598410, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$68$lambda$67;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$68$lambda$67 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$68$lambda$67(TransferIsaViewModel.this, (TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$68$lambda$67;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function1 function1 = (Function1) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1892603174, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$70$lambda$69;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$70$lambda$69 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$70$lambda$69(TransferIsaViewModel.this, (BigDecimal) obj);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$70$lambda$69;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function1 function12 = (Function1) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1892607594, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda42
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$72$lambda$71;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$72$lambda$71 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$72$lambda$71(TransferIsaViewModel.this, navHostController);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$72$lambda$71;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaPreviousYearContributionKt.TransferIsaPreviousYearContribution(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$66, function1, function12, (Function0) rememberedValue3, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$68$lambda$67(TransferIsaViewModel transferIsaViewModel, TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferIsaViewModel.onPreviousYearContributionType(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$70$lambda$69(TransferIsaViewModel transferIsaViewModel, BigDecimal bigDecimal) {
        transferIsaViewModel.onPreviousYearContribution(bigDecimal);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$72$lambda$71(TransferIsaViewModel transferIsaViewModel, NavHostController navHostController) {
        transferIsaViewModel.onTrackEvent(new TrackableEvent.TransferIsaFormCompleted());
        NavController.navigate$default(navHostController, TransferIsaRoute.Recap.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79(final TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)265@11380L16,270@11570L135,273@11744L201,267@11418L549:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(866271749, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:265)");
        }
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getRecapFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaRecapUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$74 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$74(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, -736496660, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$76$lambda$75;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$76$lambda$75 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$76$lambda$75(NavHostController.this);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$76$lambda$75;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function0 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -736491026, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$78$lambda$77;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$78$lambda$77 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$78$lambda$77(TransferIsaViewModel.this, navHostController);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$78$lambda$77;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaRecapKt.TransferIsaRecap(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$74, function0, (Function0) rememberedValue2, padding, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$76$lambda$75(NavHostController navHostController) {
        NavController.popBackStack$default((NavController) navHostController, (Object) TransferIsaRoute.SelectPortfolio.INSTANCE, false, false, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$78$lambda$77(TransferIsaViewModel transferIsaViewModel, NavHostController navHostController) {
        transferIsaViewModel.onTrackEvent(new TrackableEvent.TransferIsaRecapCompleted());
        NavController.navigate$default(navHostController, TransferIsaRoute.Signature.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99(final TransferIsaViewModel transferIsaViewModel, Function1 function1, NavHostController navHostController, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)281@12093L7,282@12179L16,283@12231L52,284@12317L50,286@12413L67,286@12389L91,290@12524L449,290@12502L471,329@14427L768,329@14406L789,345@15238L74,345@15217L95:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1279177956, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:281)");
        }
        ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localActivity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ComponentActivity componentActivity = (ComponentActivity) consume;
        final State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getSignatureFlow(), null, composer, 0, 1);
        ComposerKt.sourceInformationMarkerStart(composer, 929375160, "CC(remember):TransferIsaScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$82$lambda$81;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$82$lambda$81 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$82$lambda$81(State.this);
                    return Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$82$lambda$81);
                }
            });
            composer.updateRememberedValue(rememberedValue);
        }
        State state = (State) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 929377910, "CC(remember):TransferIsaScreen.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$85$lambda$84;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$85$lambda$84 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$85$lambda$84(State.this);
                    return Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$85$lambda$84);
                }
            });
            composer.updateRememberedValue(rememberedValue2);
        }
        State state2 = (State) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Boolean valueOf = Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$83(state));
        ComposerKt.sourceInformationMarkerStart(composer, 929380999, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changed = composer.changed(function1);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$10$1$1(function1, state, null);
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
        Boolean valueOf2 = Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$86(state2));
        ComposerKt.sourceInformationMarkerStart(composer, 929384933, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(componentActivity) | composer.changedInstance(transferIsaViewModel);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$10$2$1(componentActivity, state2, transferIsaViewModel, null);
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
        TransferIsaSignatureUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80(collectAsState);
        final TransferIsaSignatureUiState transferIsaSignatureUiState = !Intrinsics.areEqual(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80.getInternalState(), TransferIsaSignatureUiState.InternalState.Idle.INSTANCE) ? TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80 : null;
        if (transferIsaSignatureUiState == null) {
            composer.startReplaceGroup(-1253260091);
        } else {
            composer.startReplaceGroup(-1253260090);
            ComposerKt.sourceInformation(composer, "*305@13275L82,308@13408L154,311@13605L731,302@13110L1252");
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
            ComposerKt.sourceInformationMarkerStart(composer, -785130870, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(transferIsaViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$91$lambda$90;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$91$lambda$90 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$91$lambda$90(TransferIsaViewModel.this);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$91$lambda$90;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function0 function0 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -785126542, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(transferIsaViewModel);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$93$lambda$92;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$93$lambda$92 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$93$lambda$92(TransferIsaViewModel.this, (String) obj, ((Boolean) obj2).booleanValue());
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$93$lambda$92;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function2 function2 = (Function2) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -785119661, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(transferIsaSignatureUiState) | composer.changedInstance(transferIsaViewModel);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$95$lambda$94;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$95$lambda$94 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$95$lambda$94(TransferIsaSignatureUiState.this, transferIsaViewModel);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$95$lambda$94;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TransferIsaSignatureKt.TransferIsaSignature(transferIsaSignatureUiState, function0, function2, (Function0) rememberedValue7, padding, composer, 0, 0);
        }
        composer.endReplaceGroup();
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 929446148, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance5 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(navHostController);
        Object rememberedValue8 = composer.rememberedValue();
        if (changedInstance5 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$10$5$1(transferIsaViewModel, navHostController, null);
            composer.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer, 6);
        Unit unit2 = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 929471406, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance6 = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue9 = composer.rememberedValue();
        if (changedInstance6 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
            rememberedValue9 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$10$6$1(transferIsaViewModel, null);
            composer.updateRememberedValue(rememberedValue9);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue9, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$82$lambda$81(State state) {
        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80(state).getNetworkLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$85$lambda$84(State state) {
        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80(state).getNetworkError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$91$lambda$90(TransferIsaViewModel transferIsaViewModel) {
        transferIsaViewModel.onSign();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$93$lambda$92(TransferIsaViewModel transferIsaViewModel, String signature, boolean z) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        transferIsaViewModel.onSignatureChanged(signature, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$96$lambda$95$lambda$94(TransferIsaSignatureUiState transferIsaSignatureUiState, TransferIsaViewModel transferIsaViewModel) {
        TransferIsaSignatureUiState.InternalState internalState = transferIsaSignatureUiState.getInternalState();
        if (!(internalState instanceof TransferIsaSignatureUiState.InternalState.Idle) && !(internalState instanceof TransferIsaSignatureUiState.InternalState.NoSignature)) {
            if (internalState instanceof TransferIsaSignatureUiState.InternalState.AddSignature) {
                transferIsaViewModel.onPostSignature();
            } else {
                if (!(internalState instanceof TransferIsaSignatureUiState.InternalState.AlreadySigned)) {
                    throw new NoWhenBranchMatchedException();
                }
                transferIsaViewModel.onPostTransfer();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117(final TransferIsaViewModel transferIsaViewModel, Function1 function1, final NavHostController navHostController, PaddingValues paddingValues, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        final ComponentActivity componentActivity;
        Composer composer2;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)351@15443L7,352@15534L16,353@15586L127,356@15747L149,360@15942L67,360@15918L91,364@16053L861,364@16031L883,416@18870L81,416@18849L102:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1692084163, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:351)");
        }
        ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localActivity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        ComponentActivity componentActivity2 = (ComponentActivity) consume;
        final State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getSignedDocumentFlow(), null, composer, 0, 1);
        ComposerKt.sourceInformationMarkerStart(composer, -1699718206, "CC(remember):TransferIsaScreen.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$102$lambda$101;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$102$lambda$101 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$102$lambda$101(State.this);
                    return Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$102$lambda$101);
                }
            });
            composer.updateRememberedValue(rememberedValue);
        }
        State state = (State) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1699713032, "CC(remember):TransferIsaScreen.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$105$lambda$104;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$105$lambda$104 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$105$lambda$104(State.this);
                    return Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$105$lambda$104);
                }
            });
            composer.updateRememberedValue(rememberedValue2);
        }
        State state2 = (State) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Boolean valueOf = Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$103(state));
        ComposerKt.sourceInformationMarkerStart(composer, -1699706874, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changed = composer.changed(function1);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$1$1(function1, state, null);
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
        Boolean valueOf2 = Boolean.valueOf(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$106(state2));
        ComposerKt.sourceInformationMarkerStart(composer, -1699702528, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(componentActivity2) | composer.changedInstance(navHostController) | composer.changedInstance(transferIsaViewModel);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            componentActivity = componentActivity2;
            rememberedValue4 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$2$1(componentActivity2, state2, navHostController, transferIsaViewModel, null);
            composer.updateRememberedValue(rememberedValue4);
        } else {
            componentActivity = componentActivity2;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
        LiveDataResult<TransferIsaSignedDocumentUiState> TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100(collectAsState);
        LiveDataResult.Success success = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100 instanceof LiveDataResult.Success ? (LiveDataResult.Success) TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100 : null;
        TransferIsaSignedDocumentUiState transferIsaSignedDocumentUiState = success != null ? (TransferIsaSignedDocumentUiState) success.getData() : null;
        if (transferIsaSignedDocumentUiState == null) {
            composer.startReplaceGroup(-1150222587);
            composer.endReplaceGroup();
            composer2 = composer;
        } else {
            composer.startReplaceGroup(-1150222586);
            ComposerKt.sourceInformation(composer, "*383@17035L30,384@17111L24,389@17335L901,404@18279L500,386@17161L1644");
            final PermissionsRequester rememberPermissionsRequester = PermissionsRequesterKt.rememberPermissionsRequester(composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(rememberedValue5);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
            ComposerKt.sourceInformationMarkerStart(composer, 597830589, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(componentActivity) | composer.changedInstance(coroutineScope) | composer.changedInstance(rememberPermissionsRequester);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$110$lambda$109;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$110$lambda$109 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$110$lambda$109(TransferIsaViewModel.this, componentActivity, coroutineScope, rememberPermissionsRequester);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$110$lambda$109;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function0 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 597860396, "CC(remember):TransferIsaScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(transferIsaViewModel) | composer.changedInstance(navHostController);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113;
                        TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113(TransferIsaViewModel.this, navHostController);
                        return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function02 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer2 = composer;
            TransferIsaSignedDocumentKt.TransferIsaSignedDocument(transferIsaSignedDocumentUiState, function0, function02, padding, composer2, 0, 0);
            composer2.endReplaceGroup();
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, -1699613164, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance4 = composer2.changedInstance(transferIsaViewModel) | composer2.changedInstance(componentActivity);
        Object rememberedValue8 = composer2.rememberedValue();
        if (changedInstance4 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$4$1(transferIsaViewModel, componentActivity, null);
            composer2.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, composer2, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$102$lambda$101(State state) {
        LiveDataResult<TransferIsaSignedDocumentUiState> TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100(state);
        LiveDataResult.Loading loading = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100 instanceof LiveDataResult.Loading ? (LiveDataResult.Loading) TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100 : null;
        return loading != null && loading.getLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$105$lambda$104(State state) {
        return (TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100(state) instanceof LiveDataResult.ErrorException) || (TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100(state) instanceof LiveDataResult.Failure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$110$lambda$109(TransferIsaViewModel transferIsaViewModel, ComponentActivity componentActivity, CoroutineScope coroutineScope, PermissionsRequester permissionsRequester) {
        if (Build.VERSION.SDK_INT < 29) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$11$3$1$1$1(permissionsRequester, transferIsaViewModel, componentActivity, null), 3, null);
        } else {
            transferIsaViewModel.onDownloadDocument(componentActivity);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113(TransferIsaViewModel transferIsaViewModel, NavHostController navHostController) {
        transferIsaViewModel.onTrackEvent(new TrackableEvent.TransferIsaDocumentCompleted());
        NavController.navigate$default(navHostController, TransferIsaRoute.Confirmation.INSTANCE, NavOptionsBuilderKt.navOptions(new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112((NavOptionsBuilder) obj);
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112;
            }
        }), (Navigator.Extras) null, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112(NavOptionsBuilder navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.popUpTo((NavOptionsBuilder) TransferIsaRoute.SignedDocument.INSTANCE, new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112$lambda$111;
                TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112$lambda$111 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112$lambda$111((PopUpToBuilder) obj);
                return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112$lambda$111;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$115$lambda$114$lambda$113$lambda$112$lambda$111(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122(TransferIsaViewModel transferIsaViewModel, PaddingValues paddingValues, final AppRouter appRouter, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)422@19080L7,423@19170L16,428@19371L217,425@19208L402,434@19653L109,434@19632L130:TransferIsaScreen.kt#m1fsll");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(919772341, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaScreen.kt:422)");
        }
        ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localActivity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final ComponentActivity componentActivity = consume instanceof ComponentActivity ? (ComponentActivity) consume : null;
        State collectAsState = SnapshotStateKt.collectAsState(transferIsaViewModel.getConfirmationFlow(), null, composer, 0, 1);
        Modifier padding = PaddingKt.padding(Modifier.INSTANCE, paddingValues);
        TransferIsaConfirmationUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$118 = TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$118(collectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, -862032114, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$120$lambda$119;
                    TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$120$lambda$119 = TransferIsaScreenKt.TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$120$lambda$119(AppRouter.this, componentActivity);
                    return TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$120$lambda$119;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TransferIsaConfirmationKt.TransferIsaConfirmation(TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$118, (Function0) rememberedValue, padding, composer, 0, 0);
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -862023198, "CC(remember):TransferIsaScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(transferIsaViewModel);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = (Function2) new TransferIsaScreenKt$TransferIsaScreen$3$2$1$1$12$2$1(transferIsaViewModel, null);
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$120$lambda$119(AppRouter appRouter, ComponentActivity componentActivity) {
        AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToFundingDetailsSection(FundingDetailsActivity.Section.IsaTransfers), false, 4, null);
        if (componentActivity != null) {
            componentActivity.finish();
        }
        return Unit.INSTANCE;
    }

    private static final LiveDataResult<TransferIsaSelectPortfolioUiState> TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$10(State<? extends LiveDataResult<TransferIsaSelectPortfolioUiState>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$13(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$25$lambda$16(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final TransferIsaSelectProviderUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$33$lambda$26(State<TransferIsaSelectProviderUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaProviderPickerUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$39$lambda$34(State<TransferIsaProviderPickerUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaReferenceUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$45$lambda$40(State<TransferIsaReferenceUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaTotalValueUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$53$lambda$46(State<TransferIsaTotalValueUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaTransferTypeUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$59$lambda$54(State<TransferIsaTransferTypeUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaYtdContributionUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$65$lambda$60(State<TransferIsaYtdContributionUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaPreviousYearContributionUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$73$lambda$66(State<TransferIsaPreviousYearContributionUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaRecapUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$79$lambda$74(State<TransferIsaRecapUiState> state) {
        return state.getValue();
    }

    private static final TransferIsaSignatureUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$80(State<TransferIsaSignatureUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$83(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$99$lambda$86(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final LiveDataResult<TransferIsaSignedDocumentUiState> TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$100(State<? extends LiveDataResult<TransferIsaSignedDocumentUiState>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$103(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$117$lambda$106(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final TransferIsaConfirmationUiState TransferIsaScreen$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$118(State<TransferIsaConfirmationUiState> state) {
        return state.getValue();
    }
}
