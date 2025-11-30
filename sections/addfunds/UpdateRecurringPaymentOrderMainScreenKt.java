package com.moneyfarm.sections.addfunds;

import android.app.Activity;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import com.moneyfarm.MfAbsActivity;
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.SliceModifierKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.Flow;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: UpdateRecurringPaymentOrderMainScreen.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u000e\u001a-\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"UpdateRecurringPaymentOrderMainScreen", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainViewModel;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainViewModel;Landroidx/compose/runtime/Composer;I)V", "LoadingOverlay", "isLoading", "", "(ZLandroidx/compose/runtime/Composer;I)V", "SideEffectHandler", "(Landroidx/navigation/NavController;Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainViewModel;Landroidx/compose/runtime/Composer;I)V", "Content", "uiState", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState;", "onConfirm", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainScreenState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "UpdateRecurringPaymentOrderMainScreenContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "isBusy", "activity", "Lcom/moneyfarm/MfAbsActivity;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderMainScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$20(UpdateRecurringPaymentOrderMainScreenState updateRecurringPaymentOrderMainScreenState, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Content(updateRecurringPaymentOrderMainScreenState, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingOverlay$lambda$10(boolean z, int i, Composer composer, int i2) {
        LoadingOverlay(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SideEffectHandler$lambda$12(NavController navController, UpdateRecurringPaymentOrderMainViewModel updateRecurringPaymentOrderMainViewModel, int i, Composer composer, int i2) {
        SideEffectHandler(navController, updateRecurringPaymentOrderMainViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentOrderMainScreen$lambda$3(PaddingValues paddingValues, NavController navController, UpdateRecurringPaymentOrderMainViewModel updateRecurringPaymentOrderMainViewModel, int i, Composer composer, int i2) {
        UpdateRecurringPaymentOrderMainScreen(paddingValues, navController, updateRecurringPaymentOrderMainViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentOrderMainScreenContentPreview$lambda$21(int i, Composer composer, int i2) {
        UpdateRecurringPaymentOrderMainScreenContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UpdateRecurringPaymentOrderMainScreen(final PaddingValues contentPadding, final NavController navController, final UpdateRecurringPaymentOrderMainViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-1882561837);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentOrderMainScreen)N(contentPadding,navController,viewModel)36@1725L29,37@1776L22,37@1759L85,39@1885L29,41@1920L22,42@1947L43:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(contentPadding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(navController) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1882561837, i2, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreen (UpdateRecurringPaymentOrderMainScreen.kt:35)");
            }
            UpdateRecurringPaymentOrderMainScreenState UpdateRecurringPaymentOrderMainScreen$lambda$0 = UpdateRecurringPaymentOrderMainScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -960685335, "CC(remember):UpdateRecurringPaymentOrderMainScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            UpdateRecurringPaymentOrderMainScreenKt$UpdateRecurringPaymentOrderMainScreen$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new UpdateRecurringPaymentOrderMainScreenKt$UpdateRecurringPaymentOrderMainScreen$1$1(viewModel);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Content(UpdateRecurringPaymentOrderMainScreen$lambda$0, (Function0) ((KFunction) rememberedValue), PaddingKt.padding(Modifier.INSTANCE, contentPadding), startRestartGroup, 0, 0);
            startRestartGroup = startRestartGroup;
            LoadingOverlay(UpdateRecurringPaymentOrderMainScreen$lambda$2(FlowExtKt.collectAsStateWithLifecycle(viewModel.isBusyFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7)), startRestartGroup, 0);
            SideEffectHandler(navController, viewModel, startRestartGroup, (i2 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentOrderMainScreen$lambda$3;
                    UpdateRecurringPaymentOrderMainScreen$lambda$3 = UpdateRecurringPaymentOrderMainScreenKt.UpdateRecurringPaymentOrderMainScreen$lambda$3(PaddingValues.this, navController, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentOrderMainScreen$lambda$3;
                }
            });
        }
    }

    public static final void LoadingOverlay(final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-2033137893);
        ComposerKt.sourceInformation(startRestartGroup, "C(LoadingOverlay)N(isLoading)47@2102L7,47@2067L60,49@2161L96,49@2133L124,55@2323L2,55@2300L25:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2033137893, i2, -1, "com.moneyfarm.sections.addfunds.LoadingOverlay (UpdateRecurringPaymentOrderMainScreen.kt:46)");
            }
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume, "null cannot be cast to non-null type com.moneyfarm.MfAbsActivity");
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState((MfAbsActivity) consume, startRestartGroup, 0);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 364609947, "CC(remember):UpdateRecurringPaymentOrderMainScreen.kt#9igjgp");
            int i3 = i2 & 14;
            boolean changed = startRestartGroup.changed(rememberUpdatedState) | (i3 == 4);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DisposableEffectResult LoadingOverlay$lambda$7$lambda$6;
                        LoadingOverlay$lambda$7$lambda$6 = UpdateRecurringPaymentOrderMainScreenKt.LoadingOverlay$lambda$7$lambda$6(z, rememberUpdatedState, (DisposableEffectScope) obj);
                        return LoadingOverlay$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.DisposableEffect(valueOf, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue, startRestartGroup, i3);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 364615037, "CC(remember):UpdateRecurringPaymentOrderMainScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(z, (Function0) rememberedValue2, startRestartGroup, i3 | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LoadingOverlay$lambda$10;
                    LoadingOverlay$lambda$10 = UpdateRecurringPaymentOrderMainScreenKt.LoadingOverlay$lambda$10(z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LoadingOverlay$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult LoadingOverlay$lambda$7$lambda$6(boolean z, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        LoadingOverlay$lambda$4(state).setLoading(z);
        return new DisposableEffectResult() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$LoadingOverlay$lambda$7$lambda$6$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MfAbsActivity LoadingOverlay$lambda$4;
                LoadingOverlay$lambda$4 = UpdateRecurringPaymentOrderMainScreenKt.LoadingOverlay$lambda$4(State.this);
                LoadingOverlay$lambda$4.setLoading(false);
            }
        };
    }

    private static final void SideEffectHandler(final NavController navController, final UpdateRecurringPaymentOrderMainViewModel updateRecurringPaymentOrderMainViewModel, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(372111213);
        ComposerKt.sourceInformation(startRestartGroup, "C(SideEffectHandler)N(navController,viewModel)60@2504L476,60@2460L520:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(updateRecurringPaymentOrderMainViewModel) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(372111213, i2, -1, "com.moneyfarm.sections.addfunds.SideEffectHandler (UpdateRecurringPaymentOrderMainScreen.kt:59)");
            }
            Flow<UpdateRecurringPaymentOrderMainSideEffect> sideEffectFlow = updateRecurringPaymentOrderMainViewModel.getSideEffectFlow();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1116596201, "CC(remember):UpdateRecurringPaymentOrderMainScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(navController) | startRestartGroup.changedInstance(updateRecurringPaymentOrderMainViewModel);
            UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1(navController, updateRecurringPaymentOrderMainViewModel, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectHandlerKt.handleFlowEffects(sideEffectFlow, (Function2) rememberedValue, startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SideEffectHandler$lambda$12;
                    SideEffectHandler$lambda$12 = UpdateRecurringPaymentOrderMainScreenKt.SideEffectHandler$lambda$12(NavController.this, updateRecurringPaymentOrderMainViewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SideEffectHandler$lambda$12;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Content(final UpdateRecurringPaymentOrderMainScreenState uiState, final Function0<Unit> onConfirm, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Composer startRestartGroup = composer.startRestartGroup(235023955);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(uiState,onConfirm,modifier)78@3163L7,80@3176L2885:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(uiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onConfirm) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(235023955, i3, -1, "com.moneyfarm.sections.addfunds.Content (UpdateRecurringPaymentOrderMainScreen.kt:77)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.m1221padding3ABfNKs(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1851508087, "C86@3403L2487,84@3338L2552,143@5900L155:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1464296436, "CC(remember):UpdateRecurringPaymentOrderMainScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changedInstance(uiState);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Content$lambda$19$lambda$18$lambda$17;
                            Content$lambda$19$lambda$18$lambda$17 = UpdateRecurringPaymentOrderMainScreenKt.Content$lambda$19$lambda$18$lambda$17(UpdateRecurringPaymentOrderMainScreenState.this, smithersContext, (LazyListScope) obj);
                            return Content$lambda$19$lambda$18$lambda$17;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyColumn(weight$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
                startRestartGroup = startRestartGroup;
                int i5 = ((i3 << 21) & 234881024) | 48;
                Modifier modifier4 = companion;
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(uiState.m18253getCtaLabelKeyJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, onConfirm, startRestartGroup, i5, 252);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$20;
                        Content$lambda$20 = UpdateRecurringPaymentOrderMainScreenKt.Content$lambda$20(UpdateRecurringPaymentOrderMainScreenState.this, onConfirm, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$20;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$19$lambda$18$lambda$17(final UpdateRecurringPaymentOrderMainScreenState updateRecurringPaymentOrderMainScreenState, final SmithersContext smithersContext, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1873624152, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Content$lambda$19$lambda$18$lambda$17$lambda$13;
                Content$lambda$19$lambda$18$lambda$17$lambda$13 = UpdateRecurringPaymentOrderMainScreenKt.Content$lambda$19$lambda$18$lambda$17$lambda$13(SmithersContext.this, updateRecurringPaymentOrderMainScreenState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Content$lambda$19$lambda$18$lambda$17$lambda$13;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1846563729, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Content$lambda$19$lambda$18$lambda$17$lambda$14;
                Content$lambda$19$lambda$18$lambda$17$lambda$14 = UpdateRecurringPaymentOrderMainScreenKt.Content$lambda$19$lambda$18$lambda$17$lambda$14(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Content$lambda$19$lambda$18$lambda$17$lambda$14;
            }
        }), 3, null);
        final List<UpdateRecurringPaymentOrderMainScreenState.SummaryEntry> entries = updateRecurringPaymentOrderMainScreenState.getEntries();
        LazyColumn.items(entries.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$Content$lambda$19$lambda$18$lambda$17$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                entries.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$Content$lambda$19$lambda$18$lambda$17$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                float m8848constructorimpl;
                String m18273unboximpl;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                UpdateRecurringPaymentOrderMainScreenState.SummaryEntry summaryEntry = (UpdateRecurringPaymentOrderMainScreenState.SummaryEntry) entries.get(i);
                composer.startReplaceGroup(833612129);
                ComposerKt.sourceInformation(composer, "CN(index,summaryEntry)*117@4652L49,114@4539L1327:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
                boolean z = i == CollectionsKt.getLastIndex(updateRecurringPaymentOrderMainScreenState.getEntries());
                Modifier m12157sliceBackground83Szm6w = SliceModifierKt.m12157sliceBackground83Szm6w(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, z, 0.0f, 0L, 0L, null, composer, 54, 60);
                float m12343getMD9Ej5fM = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                float m12344getSD9Ej5fM = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                float m12343getMD9Ej5fM2 = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                if (z) {
                    m8848constructorimpl = Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM();
                } else {
                    m8848constructorimpl = Dp.m8848constructorimpl(0);
                }
                Modifier m1224paddingqDBjuR0 = PaddingKt.m1224paddingqDBjuR0(m12157sliceBackground83Szm6w, m12343getMD9Ej5fM, m12344getSD9Ej5fM, m12343getMD9Ej5fM2, m8848constructorimpl);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1224paddingqDBjuR0);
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
                ComposerKt.sourceInformationMarkerStart(composer, 1031040463, "C128@5233L6,129@5305L10,126@5120L223,136@5735L6,137@5809L10,131@5364L484:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(summaryEntry.m18258getLabelKeyJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
                UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value value = summaryEntry.getValue();
                if (value instanceof UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.I18n) {
                    m18273unboximpl = smithersContext.mo10998smithersCeaDx_A(((UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.I18n) value).m18266unboximpl(), new MfSParam[0]);
                } else {
                    if (!(value instanceof UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m18273unboximpl = ((UpdateRecurringPaymentOrderMainScreenState.SummaryEntry.Value.Raw) value).m18273unboximpl();
                }
                TextKt.m2626Text4IGK_g(m18273unboximpl, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel1(), composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$19$lambda$18$lambda$17$lambda$13(SmithersContext smithersContext, UpdateRecurringPaymentOrderMainScreenState updateRecurringPaymentOrderMainScreenState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C91@3616L6,92@3686L10,88@3440L277:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1873624152, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderMainScreen.kt:88)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(updateRecurringPaymentOrderMainScreenState.m18254getTitleKeyJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$19$lambda$18$lambda$17$lambda$14(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C100@3965L47,106@4274L6,107@4344L10,96@3767L608:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1846563729, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateRecurringPaymentOrderMainScreen.kt:96)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15632getPortfolioDirectDebitSetupSummaryTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SliceModifierKt.m12157sliceBackground83Szm6w(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, false, 0.0f, 0L, 0L, null, composer, 438, 60), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void UpdateRecurringPaymentOrderMainScreenContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1608980087);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentOrderMainScreenContentPreview)154@6174L1124:UpdateRecurringPaymentOrderMainScreen.kt#kpo5p4");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1608980087, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenContentPreview (UpdateRecurringPaymentOrderMainScreen.kt:154)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UpdateRecurringPaymentOrderMainScreenKt.INSTANCE.m18212getLambda$1946775173$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentOrderMainScreenContentPreview$lambda$21;
                    UpdateRecurringPaymentOrderMainScreenContentPreview$lambda$21 = UpdateRecurringPaymentOrderMainScreenKt.UpdateRecurringPaymentOrderMainScreenContentPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentOrderMainScreenContentPreview$lambda$21;
                }
            });
        }
    }

    private static final UpdateRecurringPaymentOrderMainScreenState UpdateRecurringPaymentOrderMainScreen$lambda$0(State<UpdateRecurringPaymentOrderMainScreenState> state) {
        return state.getValue();
    }

    private static final boolean UpdateRecurringPaymentOrderMainScreen$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MfAbsActivity LoadingOverlay$lambda$4(State<? extends MfAbsActivity> state) {
        return state.getValue();
    }
}
