package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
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
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterRoute;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.GenericFilterCtaKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.ctas.MarketCapCtaKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.details.CouponFrequencyClassDetailKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.details.EtfIssuerClassDetailKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.details.FilterAssetClassDetailKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.FilterInfoMessage;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AdvancedFiltersContent.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"AdvanceFilterContent", "", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "onClosed", "Lkotlin/Function0;", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AdvancedFiltersContentKt {

    /* compiled from: AdvancedFiltersContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModalBottomSheetValue.values().length];
            try {
                iArr[ModalBottomSheetValue.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModalBottomSheetValue.Expanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModalBottomSheetValue.HalfExpanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$44(AssetTypeEntity assetTypeEntity, Function0 function0, int i, Composer composer, int i2) {
        AdvanceFilterContent(assetTypeEntity, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AdvanceFilterContent(final AssetTypeEntity assetTypeEntity, final Function0<Unit> onClosed, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        Composer startRestartGroup = composer.startRestartGroup(1298896199);
        ComposerKt.sourceInformation(startRestartGroup, "C(AdvanceFilterContent)N(assetType,onClosed)41@2273L23,42@2322L24,44@2394L15,46@2444L29,50@2649L311,47@2518L448,61@2991L94,65@3141L84,65@3091L134,71@3257L48,71@3231L74,82@3482L25,82@3448L59,88@3595L1584,121@5186L2672,86@3513L4345:AdvancedFiltersContent.kt#kbvmi9");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(assetTypeEntity == null ? -1 : assetTypeEntity.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClosed) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1298896199, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent (AdvancedFiltersContent.kt:40)");
            }
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.startReplaceableGroup(-1614864554);
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
            Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(-924953623);
            ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AdvancedFiltersViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            final AdvancedFiltersViewModel advancedFiltersViewModel = (AdvancedFiltersViewModel) resolveViewModel;
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(advancedFiltersViewModel.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1596219618, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(advancedFiltersViewModel);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean AdvanceFilterContent$lambda$2$lambda$1;
                        AdvanceFilterContent$lambda$2$lambda$1 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$2$lambda$1(AdvancedFiltersViewModel.this, (ModalBottomSheetValue) obj);
                        return Boolean.valueOf(AdvanceFilterContent$lambda$2$lambda$1);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(modalBottomSheetValue, null, (Function1) rememberedValue2, true, startRestartGroup, 3078, 2);
            AdvancedFilterViewState AdvanceFilterContent$lambda$0 = AdvanceFilterContent$lambda$0(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1596208891, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
            boolean changed = startRestartGroup.changed(AdvanceFilterContent$lambda$0);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                AdvancedFilterViewState AdvanceFilterContent$lambda$02 = AdvanceFilterContent$lambda$0(collectAsStateWithLifecycle);
                AdvancedFilterViewState.FiltersReady filtersReady = AdvanceFilterContent$lambda$02 instanceof AdvancedFilterViewState.FiltersReady ? (AdvancedFilterViewState.FiltersReady) AdvanceFilterContent$lambda$02 : null;
                rememberedValue3 = filtersReady != null ? filtersReady.getRequestedCta() : null;
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final AdvancedFilterGroup advancedFilterGroup = (AdvancedFilterGroup) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Boolean valueOf = Boolean.valueOf((advancedFilterGroup != null ? advancedFilterGroup.getInfoMessage() : null) != null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1596204101, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(rememberModalBottomSheetState);
            AdvancedFiltersContentKt$AdvanceFilterContent$1$1 rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new AdvancedFiltersContentKt$AdvanceFilterContent$1$1(rememberModalBottomSheetState, null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1596200425, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
            int i4 = i3 & 14;
            boolean changedInstance3 = startRestartGroup.changedInstance(advancedFiltersViewModel) | (i4 == 4);
            AdvancedFiltersContentKt$AdvanceFilterContent$2$1 rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new AdvancedFiltersContentKt$AdvanceFilterContent$2$1(advancedFiltersViewModel, assetTypeEntity, null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(assetTypeEntity, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, startRestartGroup, i4);
            boolean isVisible = rememberModalBottomSheetState.isVisible();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1596193248, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
            boolean changedInstance4 = startRestartGroup.changedInstance(coroutineScope) | startRestartGroup.changedInstance(advancedFiltersViewModel) | startRestartGroup.changedInstance(rememberModalBottomSheetState);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AdvanceFilterContent$lambda$7$lambda$6;
                        AdvanceFilterContent$lambda$7$lambda$6 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$7$lambda$6(CoroutineScope.this, advancedFiltersViewModel, rememberModalBottomSheetState);
                        return AdvanceFilterContent$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(isVisible, (Function0) rememberedValue6, startRestartGroup, 0, 0);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-871748656, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AdvanceFilterContent$lambda$18;
                    AdvanceFilterContent$lambda$18 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$18(AdvancedFilterGroup.this, rememberModalBottomSheetState, coroutineScope, advancedFiltersViewModel, (Composer) obj, ((Integer) obj2).intValue());
                    return AdvanceFilterContent$lambda$18;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1039162407, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AdvanceFilterContent$lambda$43;
                    AdvanceFilterContent$lambda$43 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43(NavHostController.this, advancedFiltersViewModel, onClosed, (Composer) obj, ((Integer) obj2).intValue());
                    return AdvanceFilterContent$lambda$43;
                }
            }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AdvanceFilterContent$lambda$44;
                    AdvanceFilterContent$lambda$44 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$44(AssetTypeEntity.this, onClosed, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AdvanceFilterContent$lambda$44;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AdvanceFilterContent$lambda$2$lambda$1(AdvancedFiltersViewModel advancedFiltersViewModel, ModalBottomSheetValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i == 1) {
            advancedFiltersViewModel.onOpenCta(null);
        } else if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AdvanceFilterContent$onClose(CoroutineScope coroutineScope, AdvancedFiltersViewModel advancedFiltersViewModel, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AdvancedFiltersContentKt$AdvanceFilterContent$onClose$1(advancedFiltersViewModel, modalBottomSheetState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$7$lambda$6(CoroutineScope coroutineScope, AdvancedFiltersViewModel advancedFiltersViewModel, ModalBottomSheetState modalBottomSheetState) {
        AdvanceFilterContent$onClose(coroutineScope, advancedFiltersViewModel, modalBottomSheetState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$18(AdvancedFilterGroup advancedFilterGroup, final ModalBottomSheetState modalBottomSheetState, final CoroutineScope coroutineScope, final AdvancedFiltersViewModel advancedFiltersViewModel, Composer composer, int i) {
        Unit unit;
        ComposerKt.sourceInformation(composer, "C:AdvancedFiltersContent.kt#kbvmi9");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-871748656, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous> (AdvancedFiltersContent.kt:89)");
            }
            if (advancedFilterGroup == null) {
                composer.startReplaceGroup(1403100929);
                composer.endReplaceGroup();
                unit = null;
            } else {
                composer.startReplaceGroup(1403100930);
                ComposerKt.sourceInformation(composer, "");
                if (advancedFilterGroup instanceof AdvancedFilterGroup.MarketCap) {
                    composer.startReplaceGroup(-229245980);
                    ComposerKt.sourceInformation(composer, "");
                    FilterInfoMessage infoMessage = advancedFilterGroup.getInfoMessage();
                    if (infoMessage == null) {
                        composer.startReplaceGroup(-229245981);
                        composer.endReplaceGroup();
                        unit = null;
                    } else {
                        composer.startReplaceGroup(-229245980);
                        ComposerKt.sourceInformation(composer, "*92@3833L13,92@3791L56");
                        ComposerKt.sourceInformationMarkerStart(composer, -1655590296, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
                        boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(advancedFiltersViewModel) | composer.changedInstance(modalBottomSheetState);
                        Object rememberedValue = composer.rememberedValue();
                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit AdvanceFilterContent$lambda$18$lambda$15$lambda$10$lambda$9$lambda$8;
                                    AdvanceFilterContent$lambda$18$lambda$15$lambda$10$lambda$9$lambda$8 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$18$lambda$15$lambda$10$lambda$9$lambda$8(CoroutineScope.this, advancedFiltersViewModel, modalBottomSheetState);
                                    return AdvanceFilterContent$lambda$18$lambda$15$lambda$10$lambda$9$lambda$8;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        MarketCapCtaKt.MarketCapCta(null, infoMessage, (Function0) rememberedValue, composer, 0, 1);
                        composer.endReplaceGroup();
                        unit = Unit.INSTANCE;
                    }
                    composer.endReplaceGroup();
                } else if ((advancedFilterGroup instanceof AdvancedFilterGroup.PeRatio) || (advancedFilterGroup instanceof AdvancedFilterGroup.Beta) || (advancedFilterGroup instanceof AdvancedFilterGroup.EtfTypes) || (advancedFilterGroup instanceof AdvancedFilterGroup.Fees) || (advancedFilterGroup instanceof AdvancedFilterGroup.Ter) || (advancedFilterGroup instanceof AdvancedFilterGroup.AnnualInterest) || (advancedFilterGroup instanceof AdvancedFilterGroup.YeldMaturity) || (advancedFilterGroup instanceof AdvancedFilterGroup.CouponType) || (advancedFilterGroup instanceof AdvancedFilterGroup.DividendYeld)) {
                    composer.startReplaceGroup(-228626786);
                    ComposerKt.sourceInformation(composer, "");
                    FilterInfoMessage infoMessage2 = advancedFilterGroup.getInfoMessage();
                    if (infoMessage2 == null) {
                        composer.startReplaceGroup(-228626787);
                        composer.endReplaceGroup();
                        unit = null;
                    } else {
                        composer.startReplaceGroup(-228626786);
                        ComposerKt.sourceInformation(composer, "*105@4500L13,103@4402L137");
                        ComposerKt.sourceInformationMarkerStart(composer, 40083377, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
                        boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(advancedFiltersViewModel) | composer.changedInstance(modalBottomSheetState);
                        Object rememberedValue2 = composer.rememberedValue();
                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit AdvanceFilterContent$lambda$18$lambda$15$lambda$13$lambda$12$lambda$11;
                                    AdvanceFilterContent$lambda$18$lambda$15$lambda$13$lambda$12$lambda$11 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$18$lambda$15$lambda$13$lambda$12$lambda$11(CoroutineScope.this, advancedFiltersViewModel, modalBottomSheetState);
                                    return AdvanceFilterContent$lambda$18$lambda$15$lambda$13$lambda$12$lambda$11;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        GenericFilterCtaKt.GenericFilterCta(null, infoMessage2, (Function0) rememberedValue2, composer, 0, 1);
                        composer.endReplaceGroup();
                        unit = Unit.INSTANCE;
                    }
                    composer.endReplaceGroup();
                } else {
                    if (!(advancedFilterGroup instanceof AdvancedFilterGroup.BondIssuer) && !(advancedFilterGroup instanceof AdvancedFilterGroup.BondMaturity) && !(advancedFilterGroup instanceof AdvancedFilterGroup.BondType) && !(advancedFilterGroup instanceof AdvancedFilterGroup.CouponFrequency) && !(advancedFilterGroup instanceof AdvancedFilterGroup.Issuer) && !(advancedFilterGroup instanceof AdvancedFilterGroup.AssetClass) && !(advancedFilterGroup instanceof AdvancedFilterGroup.Region) && !(advancedFilterGroup instanceof AdvancedFilterGroup.Sector)) {
                        composer.startReplaceGroup(1793718568);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1793760121);
                    ComposerKt.sourceInformation(composer, "115@5034L13,115@4997L50");
                    Boolean valueOf = Boolean.valueOf(modalBottomSheetState.isVisible());
                    ComposerKt.sourceInformationMarkerStart(composer, 1793761268, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
                    boolean changedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(advancedFiltersViewModel) | composer.changedInstance(modalBottomSheetState);
                    AdvancedFiltersContentKt$AdvanceFilterContent$4$1$3$1 rememberedValue3 = composer.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new AdvancedFiltersContentKt$AdvanceFilterContent$4$1$3$1(coroutineScope, advancedFiltersViewModel, modalBottomSheetState, null);
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
                    composer.endReplaceGroup();
                    unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            }
            if (unit == null) {
                composer.startReplaceGroup(1404506780);
                ComposerKt.sourceInformation(composer, "*118@5142L13,118@5105L50");
                Boolean valueOf2 = Boolean.valueOf(modalBottomSheetState.isVisible());
                ComposerKt.sourceInformationMarkerStart(composer, 1703280837, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
                boolean changedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(advancedFiltersViewModel) | composer.changedInstance(modalBottomSheetState);
                AdvancedFiltersContentKt$AdvanceFilterContent$4$2$1$1 rememberedValue4 = composer.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new AdvancedFiltersContentKt$AdvanceFilterContent$4$2$1$1(coroutineScope, advancedFiltersViewModel, modalBottomSheetState, null);
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-231833688);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$18$lambda$15$lambda$10$lambda$9$lambda$8(CoroutineScope coroutineScope, AdvancedFiltersViewModel advancedFiltersViewModel, ModalBottomSheetState modalBottomSheetState) {
        AdvanceFilterContent$onClose(coroutineScope, advancedFiltersViewModel, modalBottomSheetState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$18$lambda$15$lambda$13$lambda$12$lambda$11(CoroutineScope coroutineScope, AdvancedFiltersViewModel advancedFiltersViewModel, ModalBottomSheetState modalBottomSheetState) {
        AdvanceFilterContent$onClose(coroutineScope, advancedFiltersViewModel, modalBottomSheetState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43(final NavHostController navHostController, final AdvancedFiltersViewModel advancedFiltersViewModel, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@5196L2656:AdvancedFiltersContent.kt#kbvmi9");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1039162407, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous> (AdvancedFiltersContent.kt:122)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -217392525, "C132@5593L6,123@5217L504,139@5869L1973,136@5734L2108:AdvancedFiltersContent.kt#kbvmi9");
            BoxKt.Box(BackgroundKt.m645backgroundbw27NRU(SizeKt.m1275sizeVpY3zN4(PaddingKt.m1225paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 5, null), Dp.m8848constructorimpl(48), Dp.m8848constructorimpl(4)), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU(), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(2))), composer, 0);
            FilterRoute.MainFiltersPage mainFiltersPage = FilterRoute.MainFiltersPage.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1946655100, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(advancedFiltersViewModel) | composer.changedInstance(navHostController) | composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40;
                        AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40(AdvancedFiltersViewModel.this, navHostController, function0, (NavGraphBuilder) obj);
                        return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, mainFiltersPage, null, null, null, null, (Function1) rememberedValue, composer, 48, 60);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40(final AdvancedFiltersViewModel advancedFiltersViewModel, final NavHostController navHostController, final Function0 function0, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1027526217, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27;
                AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27(AdvancedFiltersViewModel.this, navHostController, function0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(FilterRoute.MainFiltersPage.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-293731616, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30;
                AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30(AdvancedFiltersViewModel.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(FilterRoute.AssetClassFiltersDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        ComposableLambda composableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(2129373951, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33;
                AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33(AdvancedFiltersViewModel.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(FilterRoute.EtfIssuerDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance3);
        ComposableLambda composableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(257512222, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36;
                AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36(AdvancedFiltersViewModel.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(FilterRoute.BondIssuerDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance4);
        ComposableLambda composableLambdaInstance5 = ComposableLambdaKt.composableLambdaInstance(-1614349507, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
                AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(AdvancedFiltersViewModel.this, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(FilterRoute.CouponFrequencyDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27(AdvancedFiltersViewModel advancedFiltersViewModel, final NavHostController navHostController, Function0 function0, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)144@6113L115,153@6603L113,150@6438L108,147@6279L107,141@5949L789:AdvancedFiltersContent.kt#kbvmi9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1027526217, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdvancedFiltersContent.kt:141)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 389789610, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$20$lambda$19;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$20$lambda$19 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$20$lambda$19(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$20$lambda$19;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        Function0 function02 = (Function0) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 389805288, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(navHostController);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$22$lambda$21;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$22$lambda$21 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$22$lambda$21(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$22$lambda$21;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        Function0 function03 = (Function0) rememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 389800003, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(navHostController);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$24$lambda$23;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$24$lambda$23 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$24$lambda$23(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$24$lambda$23;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function0 function04 = (Function0) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 389794914, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance4 = composer.changedInstance(navHostController);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25;
                }
            };
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        FilterListScreenKt.FilterListScreen(advancedFiltersViewModel, function02, function03, function04, (Function0) rememberedValue4, function0, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$20$lambda$19(NavHostController navHostController) {
        NavController.navigate$default(navHostController, FilterRoute.AssetClassFiltersDetail.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25(NavHostController navHostController) {
        NavController.navigate$default(navHostController, FilterRoute.EtfIssuerDetail.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$24$lambda$23(NavHostController navHostController) {
        NavController.navigate$default(navHostController, FilterRoute.BondIssuerDetail.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$27$lambda$22$lambda$21(NavHostController navHostController) {
        NavController.navigate$default(navHostController, FilterRoute.CouponFrequencyDetail.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30(AdvancedFiltersViewModel advancedFiltersViewModel, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)162@6956L32,160@6844L166:AdvancedFiltersContent.kt#kbvmi9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-293731616, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdvancedFiltersContent.kt:160)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1191762880, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$28;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$28 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$28(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$28;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        FilterAssetClassDetailKt.FilterAssetClassDetail(advancedFiltersViewModel, (Function0) rememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$30$lambda$29$lambda$28(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33(AdvancedFiltersViewModel advancedFiltersViewModel, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)169@7218L32,167@7108L164:AdvancedFiltersContent.kt#kbvmi9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2129373951, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdvancedFiltersContent.kt:167)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1923938271, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EtfIssuerClassDetailKt.EtfIssuerClassDetail(advancedFiltersViewModel, (Function0) rememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36(AdvancedFiltersViewModel advancedFiltersViewModel, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)176@7482L32,174@7371L165:AdvancedFiltersContent.kt#kbvmi9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(257512222, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdvancedFiltersContent.kt:174)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1638853538, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36$lambda$35$lambda$34;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36$lambda$35$lambda$34 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36$lambda$35$lambda$34(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36$lambda$35$lambda$34;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        BondIssuerClassDetailKt.BondIssuerClassDetail(advancedFiltersViewModel, (Function0) rememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36$lambda$35$lambda$34(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39(AdvancedFiltersViewModel advancedFiltersViewModel, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)183@7756L32,181@7640L170:AdvancedFiltersContent.kt#kbvmi9");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1614349507, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvanceFilterContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdvancedFiltersContent.kt:181)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -906677923, "CC(remember):AdvancedFiltersContent.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersContentKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37;
                    AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37 = AdvancedFiltersContentKt.AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37(NavHostController.this);
                    return AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CouponFrequencyClassDetailKt.CouponFrequencyClassDetail(advancedFiltersViewModel, (Function0) rememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdvanceFilterContent$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    private static final AdvancedFilterViewState AdvanceFilterContent$lambda$0(State<? extends AdvancedFilterViewState> state) {
        return state.getValue();
    }
}
