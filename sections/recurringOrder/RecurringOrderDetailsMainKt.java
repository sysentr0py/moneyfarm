package com.moneyfarm.sections.recurringOrder;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import com.moneyfarm.composeext.effect.EffectHandlerKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.common.TradingBreakdownItemUIModel;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.moneyfarm.sections.recurringOrder.RecurringOrderBreakdownItemUIModelCustomAction;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsScreenState;
import com.moneyfarm.utils.InstantExtKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.lang3.StringUtils;

/* compiled from: RecurringOrderDetailsMain.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a%\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u0010\u001aC\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00152\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u0018\u001a\u001f\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u001a2\b\b\u0002\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d¨\u0006 ²\u0006\u0012\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\"X\u008a\u0084\u0002"}, d2 = {"RecurringOrderDetailsMain", "", "navController", "Landroidx/navigation/NavController;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "viewModel", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsViewModel;", "(Landroidx/navigation/NavController;Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsViewModel;Landroidx/compose/runtime/Composer;I)V", "RecurringOrderDetailsMainError", "onRetry", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RecurringOrderDetailsMainLoading", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RecurringOrderDetailsMainContent", "state", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState;", "onNavigate", "Lkotlin/Function1;", "", "onEdit", "(Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Header", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;", "(Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsScreenState$Header;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RecurringOrderDetailsMainErrorPreview", "(Landroidx/compose/runtime/Composer;I)V", "RecurringOrderDetailsMainLoadingPreview", "RecurringOrderDetailsMainContentPreview", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsMainKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$31(RecurringOrderDetailsScreenState.Header header, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Header(header, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMain$lambda$4(NavController navController, PaddingValues paddingValues, RecurringOrderDetailsViewModel recurringOrderDetailsViewModel, int i, Composer composer, int i2) {
        RecurringOrderDetailsMain(navController, paddingValues, recurringOrderDetailsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$26(RecurringOrderDetailsScreenState recurringOrderDetailsScreenState, Function1 function1, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringOrderDetailsMainContent(recurringOrderDetailsScreenState, function1, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContentPreview$lambda$34(int i, Composer composer, int i2) {
        RecurringOrderDetailsMainContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainError$lambda$5(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringOrderDetailsMainError(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainErrorPreview$lambda$32(int i, Composer composer, int i2) {
        RecurringOrderDetailsMainErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainLoading$lambda$11(Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringOrderDetailsMainLoading(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainLoadingPreview$lambda$33(int i, Composer composer, int i2) {
        RecurringOrderDetailsMainLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RecurringOrderDetailsMain(final NavController navController, final PaddingValues contentPadding, final RecurringOrderDetailsViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-861296205);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMain)N(navController,contentPadding,viewModel)54@2809L29,56@2922L7,57@2975L703,57@2934L744:RecurringOrderDetailsMain.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(contentPadding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-861296205, i2, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMain (RecurringOrderDetailsMain.kt:53)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, contentPadding);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context = (Context) consume;
            Flow<RecurringOrderDetailsEffect> sideEffects = viewModel.getSideEffects();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1223047186, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(context);
            RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$1$1(context, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectHandlerKt.handleFlowEffects(sideEffects, (Function2) rememberedValue, startRestartGroup, 0);
            LiveDataResult<RecurringOrderDetailsScreenState> RecurringOrderDetailsMain$lambda$0 = RecurringOrderDetailsMain$lambda$0(collectAsStateWithLifecycle);
            if ((RecurringOrderDetailsMain$lambda$0 instanceof LiveDataResult.ErrorException) || (RecurringOrderDetailsMain$lambda$0 instanceof LiveDataResult.Failure)) {
                startRestartGroup.startReplaceGroup(1223072966);
                ComposerKt.sourceInformation(startRestartGroup, "76@3841L20,76@3800L83");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1223074215, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(viewModel);
                RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$2$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$2$1(viewModel);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                RecurringOrderDetailsMainError((Function0) ((KFunction) rememberedValue2), padding, startRestartGroup, 0, 0);
                startRestartGroup.endReplaceGroup();
            } else if ((RecurringOrderDetailsMain$lambda$0 instanceof LiveDataResult.Loading) || RecurringOrderDetailsMain$lambda$0 == null) {
                startRestartGroup.startReplaceGroup(1223077032);
                ComposerKt.sourceInformation(startRestartGroup, "78@3928L53");
                RecurringOrderDetailsMainLoading(padding, startRestartGroup, 0, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(RecurringOrderDetailsMain$lambda$0 instanceof LiveDataResult.Success)) {
                    startRestartGroup.startReplaceGroup(1223069672);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(1223080082);
                ComposerKt.sourceInformation(startRestartGroup, "81@4107L23,79@4019L191");
                LiveDataResult.Success success = (LiveDataResult.Success) RecurringOrderDetailsMain$lambda$0;
                RecurringOrderDetailsScreenState recurringOrderDetailsScreenState = (RecurringOrderDetailsScreenState) success.getData();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1223082730, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
                boolean changedInstance3 = startRestartGroup.changedInstance(navController);
                RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$3$1 rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new RecurringOrderDetailsMainKt$RecurringOrderDetailsMain$3$1(navController);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                RecurringOrderDetailsMainContent(recurringOrderDetailsScreenState, (Function1) rememberedValue3, ((RecurringOrderDetailsScreenState) success.getData()).getOnEdit(), padding, startRestartGroup, 0, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsMain$lambda$4;
                    RecurringOrderDetailsMain$lambda$4 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMain$lambda$4(NavController.this, contentPadding, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsMain$lambda$4;
                }
            });
        }
    }

    public static final void RecurringOrderDetailsMainError(final Function0<Unit> onRetry, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer composer2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Composer startRestartGroup = composer.startRestartGroup(-1752391055);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMainError)N(onRetry,modifier)91@4367L7,93@4380L393:RecurringOrderDetailsMain.kt#hafpbo");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(onRetry) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            modifier2 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1752391055, i3, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainError (RecurringOrderDetailsMain.kt:90)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            composer2 = startRestartGroup;
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), onRetry, 1, null), SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, null), 0, composer2, EmptyStateData.Error.$stable, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsMainError$lambda$5;
                    RecurringOrderDetailsMainError$lambda$5 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainError$lambda$5(Function0.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsMainError$lambda$5;
                }
            });
        }
    }

    public static final void RecurringOrderDetailsMainLoading(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(-1299908071);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMainLoading)N(modifier)106@4875L487,127@5515L89,122@5368L236:RecurringOrderDetailsMain.kt#hafpbo");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1299908071, i3, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainLoading (RecurringOrderDetailsMain.kt:105)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 623830528, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                TradingBreakdownItemUIModel tradingBreakdownItemUIModel = new TradingBreakdownItemUIModel(StringsKt.repeat(StringUtils.SPACE, 30), StringsKt.repeat(StringUtils.SPACE, 12), null, false, null, null, true, 60, null);
                TradingBreakdownItemUIModel tradingBreakdownItemUIModel2 = new TradingBreakdownItemUIModel(StringsKt.repeat(StringUtils.SPACE, 30), StringsKt.repeat(StringUtils.SPACE, 12), null, true, null, null, true, 52, null);
                ArrayList arrayList = new ArrayList(7);
                for (int i5 = 0; i5 < 7; i5++) {
                    arrayList.add(tradingBreakdownItemUIModel);
                }
                rememberedValue = CollectionsKt.plus((Collection<? extends TradingBreakdownItemUIModel>) CollectionsKt.plus((Collection<? extends TradingBreakdownItemUIModel>) arrayList, tradingBreakdownItemUIModel2), tradingBreakdownItemUIModel2);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final List list = (List) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.m1221padding3ABfNKs(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 623850610, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(list);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RecurringOrderDetailsMainLoading$lambda$10$lambda$9;
                        RecurringOrderDetailsMainLoading$lambda$10$lambda$9 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainLoading$lambda$10$lambda$9(list, (LazyListScope) obj);
                        return RecurringOrderDetailsMainLoading$lambda$10$lambda$9;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            modifier3 = companion;
            LazyDslKt.LazyColumn(fillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue2, startRestartGroup, 12582912, 382);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsMainLoading$lambda$11;
                    RecurringOrderDetailsMainLoading$lambda$11 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainLoading$lambda$11(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsMainLoading$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainLoading$lambda$10$lambda$9(List list, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$RecurringOrderDetailsMainKt.INSTANCE.m20796getLambda$1773147164$app_playStoreRelease(), 3, null);
        TradingPageCommonUI.INSTANCE.orderBreakdownItems(LazyColumn, list, new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit RecurringOrderDetailsMainLoading$lambda$10$lambda$9$lambda$8;
                RecurringOrderDetailsMainLoading$lambda$10$lambda$9$lambda$8 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainLoading$lambda$10$lambda$9$lambda$8((RecurringOrderBreakdownItemUIModelCustomAction) obj);
                return RecurringOrderDetailsMainLoading$lambda$10$lambda$9$lambda$8;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainLoading$lambda$10$lambda$9$lambda$8(RecurringOrderBreakdownItemUIModelCustomAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringOrderDetailsMainContent(final RecurringOrderDetailsScreenState state, Function1<? super String, Unit> function1, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        int i4;
        String str;
        final Function1<? super String, Unit> onNavigate = function1;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Composer startRestartGroup = composer.startRestartGroup(146400141);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMainContent)N(state,onNavigate,onEdit,modifier)136@5830L7,138@5843L2259:RecurringOrderDetailsMain.kt#hafpbo");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onNavigate) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(146400141, i3, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainContent (RecurringOrderDetailsMain.kt:135)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1518560736, "C142@6053L1197,139@5920L1330,175@7259L837:RecurringOrderDetailsMain.kt#hafpbo");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1018820432, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
                int i6 = i3 & 14;
                boolean changedInstance = (i6 == 4) | startRestartGroup.changedInstance(smithersContext);
                int i7 = i3 & b.p;
                boolean z = changedInstance | (i7 == 32);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18;
                            RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18(RecurringOrderDetailsScreenState.this, smithersContext, onNavigate, (LazyListScope) obj);
                            return RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier modifier4 = companion;
                LazyDslKt.LazyColumn(weight$default, null, m1218PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, TypedValues.PositionType.TYPE_PERCENT_X);
                startRestartGroup = startRestartGroup;
                Modifier m1223paddingVpY3zN4$default2 = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1603795731, "C190@7953L119,186@7715L371:RecurringOrderDetailsMain.kt#hafpbo");
                if (function0 == null) {
                    i4 = 0;
                    str = "CC(remember):RecurringOrderDetailsMain.kt#9igjgp";
                    startRestartGroup.startReplaceGroup(1596502825);
                } else {
                    startRestartGroup.startReplaceGroup(1603803046);
                    ComposerKt.sourceInformation(startRestartGroup, "181@7614L56,177@7365L323");
                    String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14031getInstrumentOrderRecurringOrderCtaEditJxLJQgU(), new MfSParam[0]);
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2129953809, "CC(remember):RecurringOrderDetailsMain.kt#9igjgp");
                    boolean z2 = (i3 & 896) == 256;
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$21$lambda$20;
                                RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$21$lambda$20 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$21$lambda$20(Function0.this);
                                return RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$21$lambda$20;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    str = "CC(remember):RecurringOrderDetailsMain.kt#9igjgp";
                    i4 = 0;
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, secondary, null, null, null, false, false, (Function0) rememberedValue2, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
                }
                startRestartGroup.endReplaceGroup();
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14030getInstrumentOrderRecurringOrderCtaCancelJxLJQgU(), new MfSParam[i4]);
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ButtonSimpleStyle.LinkNegative linkNegative = ButtonSimpleStyle.LinkNegative.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2129964720, str);
                int i8 = i7 == 32 ? 1 : i4;
                if (i6 == 4) {
                    i4 = 1;
                }
                int i9 = i8 | i4;
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (i9 != 0 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    onNavigate = function1;
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$23$lambda$22;
                            RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$23$lambda$22 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$23$lambda$22(Function1.this, state);
                            return RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$23$lambda$22;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                } else {
                    onNavigate = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, fillMaxWidth$default2, linkNegative, null, null, null, false, false, (Function0) rememberedValue3, startRestartGroup, (ButtonSimpleStyle.LinkNegative.$stable << 6) | 48, 248);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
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
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringOrderDetailsMainContent$lambda$26;
                        RecurringOrderDetailsMainContent$lambda$26 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$26(RecurringOrderDetailsScreenState.this, onNavigate, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringOrderDetailsMainContent$lambda$26;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18(final RecurringOrderDetailsScreenState recurringOrderDetailsScreenState, final SmithersContext smithersContext, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final RecurringOrderDetailsScreenState.ProblemAlert alert = recurringOrderDetailsScreenState.getAlert();
        if (alert != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1271769756, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$13$lambda$12;
                    RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$13$lambda$12 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$13$lambda$12(SmithersContext.this, alert, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$13$lambda$12;
                }
            }), 3, null);
        }
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1592482840, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$14;
                RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$14 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$14(RecurringOrderDetailsScreenState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$14;
            }
        }), 3, null);
        TradingPageCommonUI.INSTANCE.orderBreakdownItems(LazyColumn, recurringOrderDetailsScreenState.getItems(), new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$15;
                RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$15 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$15(Function1.this, (RecurringOrderBreakdownItemUIModelCustomAction) obj);
                return RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$15;
            }
        });
        final String footerMarkdown = recurringOrderDetailsScreenState.getFooterMarkdown();
        if (footerMarkdown != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-2123047825, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$17$lambda$16;
                    RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$17$lambda$16 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$17$lambda$16(footerMarkdown, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$17$lambda$16;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$13$lambda$12(SmithersContext smithersContext, RecurringOrderDetailsScreenState.ProblemAlert problemAlert, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C145@6129L277:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1271769756, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsMain.kt:145)");
            }
            AlertKt.Alert(smithersContext.mo10998smithersCeaDx_A(problemAlert.m20830getTitleKeyJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(problemAlert.m20829getMessageKeyJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), AlertStyle.Error.INSTANCE, null, false, composer, AlertStyle.Error.$stable << 9, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$14(RecurringOrderDetailsScreenState recurringOrderDetailsScreenState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C154@6474L20:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1592482840, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsMain.kt:154)");
            }
            Header(recurringOrderDetailsScreenState.getHeader(), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$15(Function1 function1, RecurringOrderBreakdownItemUIModelCustomAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it, RecurringOrderBreakdownItemUIModelCustomAction.ShowNextPurchaseEstimate.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        function1.invoke(RecurringOrderDetailsRoute.NextPurchaseEstimate.INSTANCE.buildRoute());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$19$lambda$18$lambda$17$lambda$16(String str, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C164@6891L317:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2123047825, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringOrderDetailsMain.kt:164)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), null, R.style.Body2, R.color.TextLabelLight, 0, 0, composer, 0, 100);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$21$lambda$20(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsMainContent$lambda$25$lambda$24$lambda$23$lambda$22(Function1 function1, RecurringOrderDetailsScreenState recurringOrderDetailsScreenState) {
        function1.invoke(RecurringOrderDetailsRoute.CancelPrompt.m20816buildRouteimpl(RecurringOrderDetailsRoute.CancelPrompt.m20817constructorimpl(recurringOrderDetailsScreenState.getOrderId())));
        return Unit.INSTANCE;
    }

    private static final void Header(final RecurringOrderDetailsScreenState.Header header, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(108150575);
        ComposerKt.sourceInformation(startRestartGroup, "C(Header)N(state,modifier)200@8245L7,203@8291L162,209@8470L30,210@8524L290,202@8258L591:RecurringOrderDetailsMain.kt#hafpbo");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(header) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(108150575, i3, -1, "com.moneyfarm.sections.recurringOrder.Header (RecurringOrderDetailsMain.kt:199)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Modifier modifier2 = modifier;
            InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(-327011801, true, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Header$lambda$27;
                    Header$lambda$27 = RecurringOrderDetailsMainKt.Header$lambda$27(RecurringOrderDetailsScreenState.Header.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Header$lambda$27;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1184782767, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Header$lambda$28;
                    Header$lambda$28 = RecurringOrderDetailsMainKt.Header$lambda$28(RecurringOrderDetailsScreenState.Header.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Header$lambda$28;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1457219054, true, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Header$lambda$30;
                    Header$lambda$30 = RecurringOrderDetailsMainKt.Header$lambda$30(RecurringOrderDetailsScreenState.Header.this, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return Header$lambda$30;
                }
            }, startRestartGroup, 54), modifier2, startRestartGroup, ((i3 << 6) & 7168) | 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Header$lambda$31;
                    Header$lambda$31 = RecurringOrderDetailsMainKt.Header$lambda$31(RecurringOrderDetailsScreenState.Header.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Header$lambda$31;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$27(RecurringOrderDetailsScreenState.Header header, BoxScope InstrumentHeader, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InstrumentHeader, "$this$InstrumentHeader");
        ComposerKt.sourceInformation(composer, "C204@8305L138:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-327011801, i, -1, "com.moneyfarm.sections.recurringOrder.Header.<anonymous> (RecurringOrderDetailsMain.kt:204)");
            }
            InstrumentHeaderKt.InstrumentHeaderLogo(header.getLogoUrl(), header.getLogoPlaceholderRes(), null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$28(RecurringOrderDetailsScreenState.Header header, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C209@8472L26:RecurringOrderDetailsMain.kt#hafpbo");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1184782767, i, -1, "com.moneyfarm.sections.recurringOrder.Header.<anonymous> (RecurringOrderDetailsMain.kt:209)");
            }
            TextKt.m2626Text4IGK_g(header.getInstrumentName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$30(RecurringOrderDetailsScreenState.Header header, SmithersContext smithersContext, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C211@8538L266:RecurringOrderDetailsMain.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1457219054, i, -1, "com.moneyfarm.sections.recurringOrder.Header.<anonymous> (RecurringOrderDetailsMain.kt:211)");
            }
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            Instant creationDate = header.getCreationDate();
            String formatDateMedium = mfStringUtils.formatDateMedium(creationDate != null ? InstantExtKt.toDateWithDefaultTimeZone(creationDate) : null);
            if (formatDateMedium == null || (str = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14029getInstrumentOrderRecurringOrderCreatedOnJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, formatDateMedium))) == null) {
                str = "";
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RecurringOrderDetailsMainErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(139349068);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMainErrorPreview)224@8948L131:RecurringOrderDetailsMain.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(139349068, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainErrorPreview (RecurringOrderDetailsMain.kt:224)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderDetailsMainKt.INSTANCE.m20797getLambda$562138800$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsMainErrorPreview$lambda$32;
                    RecurringOrderDetailsMainErrorPreview$lambda$32 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainErrorPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsMainErrorPreview$lambda$32;
                }
            });
        }
    }

    public static final void RecurringOrderDetailsMainLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1057027944);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMainLoadingPreview)235@9178L121:RecurringOrderDetailsMain.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1057027944, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainLoadingPreview (RecurringOrderDetailsMain.kt:235)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderDetailsMainKt.INSTANCE.m20800getLambda$877003620$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsMainLoadingPreview$lambda$33;
                    RecurringOrderDetailsMainLoadingPreview$lambda$33 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainLoadingPreview$lambda$33(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsMainLoadingPreview$lambda$33;
                }
            });
        }
    }

    public static final void RecurringOrderDetailsMainContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1635234821);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsMainContentPreview)246@9398L2226:RecurringOrderDetailsMain.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1635234821, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainContentPreview (RecurringOrderDetailsMain.kt:246)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderDetailsMainKt.INSTANCE.m20795getLambda$1455210497$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsMainKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsMainContentPreview$lambda$34;
                    RecurringOrderDetailsMainContentPreview$lambda$34 = RecurringOrderDetailsMainKt.RecurringOrderDetailsMainContentPreview$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsMainContentPreview$lambda$34;
                }
            });
        }
    }

    private static final LiveDataResult<RecurringOrderDetailsScreenState> RecurringOrderDetailsMain$lambda$0(State<? extends LiveDataResult<RecurringOrderDetailsScreenState>> state) {
        return state.getValue();
    }
}
