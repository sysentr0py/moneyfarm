package com.moneyfarm.sections.recurringOrder;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.navigation.NavController;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RecurringOrderNextPurchaseEstimateSheet.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\u001a!\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0016²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\nX\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"RecurringOrderNextPurchaseEstimateSheet", "", "Landroidx/compose/foundation/layout/ColumnScope;", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateViewModel;", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/navigation/NavController;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateViewModel;Landroidx/compose/runtime/Composer;I)V", "RecurringOrderNextPurchaseEstimateSheetContent", "onDismiss", "Lkotlin/Function0;", "state", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState;", "(Landroidx/compose/foundation/layout/ColumnScope;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState;Landroidx/compose/runtime/Composer;I)V", "BreakdownItem", "Landroidx/compose/foundation/lazy/LazyItemScope;", "item", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState$BreakdownItem;", "(Landroidx/compose/foundation/lazy/LazyItemScope;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderNextPurchaseEstimateSheetState$BreakdownItem;Landroidx/compose/runtime/Composer;I)V", "RecurringOrderNextPurchaseEstimateSheetContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "RecurringOrderNextPurchaseEstimateSheetContentErrorPreview", "app_playStoreRelease", "uiState", "currentOnDismiss", "isStateNull", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderNextPurchaseEstimateSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownItem$lambda$20(LazyItemScope lazyItemScope, RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem breakdownItem, int i, Composer composer, int i2) {
        BreakdownItem(lazyItemScope, breakdownItem, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheet$lambda$2(ColumnScope columnScope, NavController navController, RecurringOrderNextPurchaseEstimateViewModel recurringOrderNextPurchaseEstimateViewModel, int i, Composer composer, int i2) {
        RecurringOrderNextPurchaseEstimateSheet(columnScope, navController, recurringOrderNextPurchaseEstimateViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$16(ColumnScope columnScope, Function0 function0, RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState, int i, Composer composer, int i2) {
        RecurringOrderNextPurchaseEstimateSheetContent(columnScope, function0, recurringOrderNextPurchaseEstimateSheetState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecurringOrderNextPurchaseEstimateSheetContent$lambda$5$lambda$4(RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState) {
        return recurringOrderNextPurchaseEstimateSheetState == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContentErrorPreview$lambda$22(int i, Composer composer, int i2) {
        RecurringOrderNextPurchaseEstimateSheetContentErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContentPreview$lambda$21(int i, Composer composer, int i2) {
        RecurringOrderNextPurchaseEstimateSheetContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RecurringOrderNextPurchaseEstimateSheet(final ColumnScope columnScope, final NavController navController, final RecurringOrderNextPurchaseEstimateViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(1333156474);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderNextPurchaseEstimateSheet)N(navController,viewModel)47@2329L29,50@2432L25,49@2364L124:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(columnScope) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(1333156474, i2, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheet (RecurringOrderNextPurchaseEstimateSheet.kt:46)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1263127219, "CC(remember):RecurringOrderNextPurchaseEstimateSheet.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(navController);
            RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheet$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheet$1$1(navController);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RecurringOrderNextPurchaseEstimateSheetContent(columnScope, (Function0) rememberedValue, RecurringOrderNextPurchaseEstimateSheet$lambda$0(collectAsStateWithLifecycle), startRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderNextPurchaseEstimateSheet$lambda$2;
                    RecurringOrderNextPurchaseEstimateSheet$lambda$2 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheet$lambda$2(ColumnScope.this, navController, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderNextPurchaseEstimateSheet$lambda$2;
                }
            });
        }
    }

    public static final void RecurringOrderNextPurchaseEstimateSheetContent(final ColumnScope columnScope, final Function0<Unit> onDismiss, final RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(1100969754);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderNextPurchaseEstimateSheetContent)N(onDismiss,state)58@2693L31,59@2752L7,60@2783L45,62@2862L51,62@2834L79,67@2992L10,68@3060L6,69@3092L1647,66@2919L1820,110@4745L227:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(columnScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(recurringOrderNextPurchaseEstimateSheetState) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1100969754, i2, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContent (RecurringOrderNextPurchaseEstimateSheet.kt:57)");
            }
            State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onDismiss, startRestartGroup, (i2 >> 3) & 14);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1469988135, "CC(remember):RecurringOrderNextPurchaseEstimateSheet.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean RecurringOrderNextPurchaseEstimateSheetContent$lambda$5$lambda$4;
                        RecurringOrderNextPurchaseEstimateSheetContent$lambda$5$lambda$4 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$5$lambda$4(RecurringOrderNextPurchaseEstimateSheetState.this);
                        return Boolean.valueOf(RecurringOrderNextPurchaseEstimateSheetContent$lambda$5$lambda$4);
                    }
                });
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            State state = (State) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Boolean valueOf = Boolean.valueOf(RecurringOrderNextPurchaseEstimateSheetContent$lambda$6(state));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1469990669, "CC(remember):RecurringOrderNextPurchaseEstimateSheet.kt#9igjgp");
            boolean changed = startRestartGroup.changed(rememberUpdatedState);
            RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$1$1(state, rememberUpdatedState, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1()), ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU()))}, ComposableLambdaKt.rememberComposableLambda(67209818, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15;
                    RecurringOrderNextPurchaseEstimateSheetContent$lambda$15 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$15(ColumnScope.this, smithersContext, recurringOrderNextPurchaseEstimateSheetState, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderNextPurchaseEstimateSheetContent$lambda$15;
                }
            }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null), 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, onDismiss, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | ((i2 << 21) & 234881024), 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$16;
                    RecurringOrderNextPurchaseEstimateSheetContent$lambda$16 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$16(ColumnScope.this, onDismiss, recurringOrderNextPurchaseEstimateSheetState, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderNextPurchaseEstimateSheetContent$lambda$16;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15(ColumnScope columnScope, final SmithersContext smithersContext, final RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3159L1574,70@3102L1631:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(67209818, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContent.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:70)");
            }
            Modifier weight = columnScope.weight(Modifier.INSTANCE, 1.0f, false);
            ComposerKt.sourceInformationMarkerStart(composer, 164129376, "CC(remember):RecurringOrderNextPurchaseEstimateSheet.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(smithersContext) | composer.changedInstance(recurringOrderNextPurchaseEstimateSheetState);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13;
                        RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13(RecurringOrderNextPurchaseEstimateSheetState.this, smithersContext, (LazyListScope) obj);
                        return RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(weight, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13(RecurringOrderNextPurchaseEstimateSheetState recurringOrderNextPurchaseEstimateSheetState, final SmithersContext smithersContext, LazyListScope LazyColumn) {
        final List<RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem> emptyList;
        final NextRecurringPurchaseEstimateEntity.VolatilityReserve estimatedVolatilityReserve;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(305518117, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$8;
                RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$8 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$8(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$8;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1668677426, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$9;
                RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$9 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$9(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$9;
            }
        }), 3, null);
        if (recurringOrderNextPurchaseEstimateSheetState == null || (emptyList = recurringOrderNextPurchaseEstimateSheetState.getItems()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        final RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 recurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem breakdownItem) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem) obj);
            }
        };
        LazyColumn.items(emptyList.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(emptyList.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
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
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem breakdownItem = (RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem) emptyList.get(i);
                composer.startReplaceGroup(190847227);
                ComposerKt.sourceInformation(composer, "CN(it)*88@3935L17:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
                RecurringOrderNextPurchaseEstimateSheetKt.BreakdownItem(lazyItemScope, breakdownItem, composer, i3 & 14);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (recurringOrderNextPurchaseEstimateSheetState != null && (estimatedVolatilityReserve = recurringOrderNextPurchaseEstimateSheetState.getEstimatedVolatilityReserve()) != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(661801971, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11;
                    RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(SmithersContext.this, estimatedVolatilityReserve, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$8(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C74@3355L10,75@3413L6,72@3196L260:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305518117, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:72)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14038getInstrumentOrderRecurringOrderNextEstimationModalTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$9(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C82@3746L10,83@3807L6,79@3506L348:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1668677426, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:79)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14037x559a83ab(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderNextPurchaseEstimateSheetContent$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(SmithersContext smithersContext, NextRecurringPurchaseEstimateEntity.VolatilityReserve volatilityReserve, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C102@4579L10,103@4646L6,93@4064L627:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(661801971, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:93)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14034xdee6716e(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, volatilityReserve.getPercentage(), false, 2, null))), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BreakdownItem(final LazyItemScope lazyItemScope, final RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem breakdownItem, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(891420031);
        ComposerKt.sourceInformation(startRestartGroup, "C(BreakdownItem)N(item)131@5416L495:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changed(breakdownItem) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(891420031, i2, -1, "com.moneyfarm.sections.recurringOrder.BreakdownItem (RecurringOrderNextPurchaseEstimateSheet.kt:119)");
            }
            if (!breakdownItem.getDividerVisibility()) {
                startRestartGroup.startReplaceGroup(506415171);
            } else {
                startRestartGroup.startReplaceGroup(511511881);
                ComposerKt.sourceInformation(startRestartGroup, "125@5276L12,127@5375L12,121@5138L266");
                BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth()), 0.0f, 1, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getBrush(), null, 0.0f, 6, null), startRestartGroup, 0);
            }
            startRestartGroup.endReplaceGroup();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 502283126, "C136@5687L40,136@5631L96,139@5792L113,139@5736L169:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
            TradingBreakdownSliceKt.TradingBreakdownSliceTextStyleProvider(breakdownItem.getTitleStyle(), ComposableLambdaKt.rememberComposableLambda(1189603754, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BreakdownItem$lambda$19$lambda$17;
                    BreakdownItem$lambda$19$lambda$17 = RecurringOrderNextPurchaseEstimateSheetKt.BreakdownItem$lambda$19$lambda$17(RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return BreakdownItem$lambda$19$lambda$17;
                }
            }, startRestartGroup, 54), startRestartGroup, 48);
            TradingBreakdownSliceKt.TradingBreakdownSliceTextStyleProvider(breakdownItem.getValueStyle(), ComposableLambdaKt.rememberComposableLambda(-780714989, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BreakdownItem$lambda$19$lambda$18;
                    BreakdownItem$lambda$19$lambda$18 = RecurringOrderNextPurchaseEstimateSheetKt.BreakdownItem$lambda$19$lambda$18(RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem.this, rowScopeInstance, (Composer) obj, ((Integer) obj2).intValue());
                    return BreakdownItem$lambda$19$lambda$18;
                }
            }, startRestartGroup, 54), startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BreakdownItem$lambda$20;
                    BreakdownItem$lambda$20 = RecurringOrderNextPurchaseEstimateSheetKt.BreakdownItem$lambda$20(LazyItemScope.this, breakdownItem, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BreakdownItem$lambda$20;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownItem$lambda$19$lambda$17(RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem breakdownItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C137@5701L16:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1189603754, i, -1, "com.moneyfarm.sections.recurringOrder.BreakdownItem.<anonymous>.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:137)");
            }
            TextKt.m2626Text4IGK_g(breakdownItem.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownItem$lambda$19$lambda$18(RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem breakdownItem, RowScope rowScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@5806L89:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-780714989, i, -1, "com.moneyfarm.sections.recurringOrder.BreakdownItem.<anonymous>.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:140)");
            }
            TextKt.m2626Text4IGK_g(breakdownItem.getValue(), rowScope.weight(Modifier.INSTANCE, 1.0f, false), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8705getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 130556);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringOrderNextPurchaseEstimateSheetContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1070426363);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderNextPurchaseEstimateSheetContentPreview)148@6017L1215:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1070426363, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContentPreview (RecurringOrderNextPurchaseEstimateSheet.kt:148)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.INSTANCE.getLambda$445771519$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderNextPurchaseEstimateSheetContentPreview$lambda$21;
                    RecurringOrderNextPurchaseEstimateSheetContentPreview$lambda$21 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContentPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderNextPurchaseEstimateSheetContentPreview$lambda$21;
                }
            });
        }
    }

    public static final void RecurringOrderNextPurchaseEstimateSheetContentErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(422447837);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderNextPurchaseEstimateSheetContentErrorPreview)179@7341L1023:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(422447837, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetContentErrorPreview (RecurringOrderNextPurchaseEstimateSheet.kt:179)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.INSTANCE.getLambda$153134937$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderNextPurchaseEstimateSheetContentErrorPreview$lambda$22;
                    RecurringOrderNextPurchaseEstimateSheetContentErrorPreview$lambda$22 = RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContentErrorPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderNextPurchaseEstimateSheetContentErrorPreview$lambda$22;
                }
            });
        }
    }

    private static final RecurringOrderNextPurchaseEstimateSheetState RecurringOrderNextPurchaseEstimateSheet$lambda$0(State<RecurringOrderNextPurchaseEstimateSheetState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> RecurringOrderNextPurchaseEstimateSheetContent$lambda$3(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecurringOrderNextPurchaseEstimateSheetContent$lambda$6(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
