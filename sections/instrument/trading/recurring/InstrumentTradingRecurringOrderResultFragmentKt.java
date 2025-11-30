package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.ResultScreenContentKt;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.model.RecurringOrderResultUIModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRecurringOrderResultFragment.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aE\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a/\u0010\u0011\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0017\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0015\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0018"}, d2 = {"labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;", "getLabelKey", "(Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success$MainAction;)Ljava/lang/String;", "InstrumentTradingRecurringOrderResultSuccessContent", "", "uiModel", "Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success;", "onAddInstrument", "Lkotlin/Function0;", "onMainAction", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Lcom/moneyfarm/sections/instrument/trading/model/RecurringOrderResultUIModel$Success;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "InstrumentTradingRecurringOrderResultErrorContent", "onRetry", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "InstrumentTradingRecurringOrderResultErrorContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "InstrumentTradingRecurringOrderResultSuccessContentPreview", "InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingRecurringOrderResultFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$7(Function0 function0, Modifier modifier, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        InstrumentTradingRecurringOrderResultErrorContent(function0, modifier, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultErrorContentPreview$lambda$8(int i, Composer composer, int i2) {
        InstrumentTradingRecurringOrderResultErrorContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$3(RecurringOrderResultUIModel.Success success, Function0 function0, Function0 function02, Modifier modifier, PaddingValues paddingValues, int i, int i2, Composer composer, int i3) {
        InstrumentTradingRecurringOrderResultSuccessContent(success, function0, function02, modifier, paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultSuccessContentPreview$lambda$9(int i, Composer composer, int i2) {
        InstrumentTradingRecurringOrderResultSuccessContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview$lambda$10(int i, Composer composer, int i2) {
        InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final String getLabelKey(RecurringOrderResultUIModel.Success.MainAction mainAction) {
        if (Intrinsics.areEqual(mainAction, RecurringOrderResultUIModel.Success.MainAction.GoToPortfolio.INSTANCE)) {
            return MfSSmithersKey.INSTANCE.m14006getInstrumentOrderGoToPortfolioButtonJxLJQgU();
        }
        if (mainAction instanceof RecurringOrderResultUIModel.Success.MainAction.SetupRecurringPayment) {
            return MfSSmithersKey.INSTANCE.m15414x8c7635d4();
        }
        if (!(mainAction instanceof RecurringOrderResultUIModel.Success.MainAction.InsufficientRecurringPaymentAmount)) {
            throw new NoWhenBranchMatchedException();
        }
        return MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InstrumentTradingRecurringOrderResultSuccessContent(final RecurringOrderResultUIModel.Success uiModel, final Function0<Unit> onAddInstrument, final Function0<Unit> onMainAction, Modifier modifier, PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        PaddingValues paddingValues2;
        final Modifier modifier3;
        final PaddingValues paddingValues3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(onAddInstrument, "onAddInstrument");
        Intrinsics.checkNotNullParameter(onMainAction, "onMainAction");
        Composer startRestartGroup = composer.startRestartGroup(-1258548517);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingRecurringOrderResultSuccessContent)N(uiModel,onAddInstrument,onMainAction,modifier,contentPadding)160@8173L7,164@8266L298,170@8585L1618,202@10223L598,162@8186L2694:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(uiModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onAddInstrument) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onMainAction) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                paddingValues2 = paddingValues;
                i3 |= startRestartGroup.changed(paddingValues2) ? 16384 : 8192;
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    paddingValues3 = paddingValues2;
                } else {
                    Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    PaddingValues m1216PaddingValuesYgX7TsA$default = i4 != 0 ? PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null) : paddingValues2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1258548517, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultSuccessContent (InstrumentTradingRecurringOrderResultFragment.kt:159)");
                    }
                    ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localSmithers);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final SmithersContext smithersContext = (SmithersContext) consume;
                    ResultScreenContentKt.ResultScreenContent(ComposableSingletons$InstrumentTradingRecurringOrderResultFragmentKt.INSTANCE.getLambda$1518169152$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(-979347681, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$0;
                            InstrumentTradingRecurringOrderResultSuccessContent$lambda$0 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultSuccessContent$lambda$0(RecurringOrderResultUIModel.Success.this, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                            return InstrumentTradingRecurringOrderResultSuccessContent$lambda$0;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(818102782, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$1;
                            InstrumentTradingRecurringOrderResultSuccessContent$lambda$1 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultSuccessContent$lambda$1(RecurringOrderResultUIModel.Success.this, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                            return InstrumentTradingRecurringOrderResultSuccessContent$lambda$1;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1991308467, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$2;
                            InstrumentTradingRecurringOrderResultSuccessContent$lambda$2 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultSuccessContent$lambda$2(RecurringOrderResultUIModel.Success.this, smithersContext, onAddInstrument, onMainAction, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return InstrumentTradingRecurringOrderResultSuccessContent$lambda$2;
                        }
                    }, startRestartGroup, 54), PaddingKt.padding(companion, m1216PaddingValuesYgX7TsA$default), startRestartGroup, 3510, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    paddingValues3 = m1216PaddingValuesYgX7TsA$default;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$3;
                            InstrumentTradingRecurringOrderResultSuccessContent$lambda$3 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultSuccessContent$lambda$3(RecurringOrderResultUIModel.Success.this, onAddInstrument, onMainAction, modifier3, paddingValues3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return InstrumentTradingRecurringOrderResultSuccessContent$lambda$3;
                        }
                    });
                    return;
                }
                return;
            }
            paddingValues2 = paddingValues;
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        paddingValues2 = paddingValues;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$0(RecurringOrderResultUIModel.Success success, SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-979347681, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultSuccessContent.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:165)");
            }
            if (success.isUpdateOrder()) {
                composer.startReplaceGroup(-555281540);
                ComposerKt.sourceInformation(composer, "166@8328L93");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15419xd7d39fce(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-555277763);
                ComposerKt.sourceInformation(composer, "167@8446L94");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15411x506bb2f1(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$1(RecurringOrderResultUIModel.Success success, SmithersContext smithersContext, Composer composer, int i) {
        String mo10998smithersCeaDx_A;
        ComposerKt.sourceInformation(composer, "C171@8599L1594:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(818102782, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultSuccessContent.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:171)");
            }
            if (success.isUpdateOrder()) {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15420x45787006(), new MfSParam(MfSParam.Key.Name.INSTANCE, success.getInstrumentName()), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, success.getOrderTotalCost(), false, false, (String) null, false, 30, (Object) null)));
            } else if (success.isFirstOrderInPortfolio()) {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15416xffa8b029(), new MfSParam(MfSParam.Key.Name.INSTANCE, success.getInstrumentName()), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, success.getOrderTotalCost(), false, false, (String) null, false, 30, (Object) null)));
            } else {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15415xe4972c8c(), new MfSParam(MfSParam.Key.Name.INSTANCE, success.getInstrumentName()), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, success.getOrderTotalCost(), false, false, (String) null, false, 30, (Object) null)), new MfSParam(MfSParam.Key.Total.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, success.getRecurringPlanTotalCost(), false, null, 6, null)));
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(mo10998smithersCeaDx_A, null, null, 0, R.color.TextParagraphRegular, 0, TextAlign.INSTANCE.m8704getCentere0LSkKk(), composer, 0, 46);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultSuccessContent$lambda$2(RecurringOrderResultUIModel.Success success, SmithersContext smithersContext, Function0 function0, Function0 function02, ColumnScope ResultScreenContent, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer2, "C211@10626L185:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1991308467, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultSuccessContent.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:203)");
            }
            if (success.isUpdateOrder()) {
                composer2.startReplaceGroup(-992390251);
            } else {
                composer2.startReplaceGroup(-982195591);
                ComposerKt.sourceInformation(composer2, "204@10283L316");
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15412xd77dbab7(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer2, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
                composer2 = composer2;
            }
            composer2.endReplaceGroup();
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(getLabelKey(success.getMainCtaAction()), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, function02, composer2, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InstrumentTradingRecurringOrderResultErrorContent(final Function0<Unit> onRetry, Modifier modifier, PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Composer startRestartGroup = composer.startRestartGroup(1886118579);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingRecurringOrderResultErrorContent)N(onRetry,modifier,contentPadding)224@11099L7,228@11185L98,229@11304L279,236@11603L260,226@11112L810:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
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
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(paddingValues) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i5 != 0) {
                paddingValues = PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1886118579, i3, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultErrorContent (InstrumentTradingRecurringOrderResultFragment.kt:223)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ResultScreenContentKt.ResultScreenContent(ComposableSingletons$InstrumentTradingRecurringOrderResultFragmentKt.INSTANCE.m19758getLambda$1046863720$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(1912729847, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$4;
                    InstrumentTradingRecurringOrderResultErrorContent$lambda$4 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultErrorContent$lambda$4(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingRecurringOrderResultErrorContent$lambda$4;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(577356118, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$5;
                    InstrumentTradingRecurringOrderResultErrorContent$lambda$5 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultErrorContent$lambda$5(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingRecurringOrderResultErrorContent$lambda$5;
                }
            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1373239259, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$6;
                    InstrumentTradingRecurringOrderResultErrorContent$lambda$6 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultErrorContent$lambda$6(SmithersContext.this, onRetry, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentTradingRecurringOrderResultErrorContent$lambda$6;
                }
            }, startRestartGroup, 54), PaddingKt.padding(modifier, paddingValues), startRestartGroup, 3510, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        final PaddingValues paddingValues2 = paddingValues;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$7;
                    InstrumentTradingRecurringOrderResultErrorContent$lambda$7 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultErrorContent$lambda$7(Function0.this, modifier2, paddingValues2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingRecurringOrderResultErrorContent$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$4(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C228@11187L94:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1912729847, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultErrorContent.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:228)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15417xb1a0fc57(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$5(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C230@11318L255:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(577356118, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultErrorContent.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:230)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15418xf2c9338f(), new MfSParam[0]), null, null, 0, R.color.TextParagraphRegular, 0, TextAlign.INSTANCE.m8704getCentere0LSkKk(), composer, 0, 46);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingRecurringOrderResultErrorContent$lambda$6(SmithersContext smithersContext, Function0 function0, ColumnScope ResultScreenContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C237@11617L236:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1373239259, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultErrorContent.<anonymous> (InstrumentTradingRecurringOrderResultFragment.kt:237)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13914getGenericCtaTryAgainJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InstrumentTradingRecurringOrderResultErrorContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1971144169);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingRecurringOrderResultErrorContentPreview)251@12040L140:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1971144169, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultErrorContentPreview (InstrumentTradingRecurringOrderResultFragment.kt:251)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingRecurringOrderResultFragmentKt.INSTANCE.m19760getLambda$1811042413$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingRecurringOrderResultErrorContentPreview$lambda$8;
                    InstrumentTradingRecurringOrderResultErrorContentPreview$lambda$8 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultErrorContentPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingRecurringOrderResultErrorContentPreview$lambda$8;
                }
            });
        }
    }

    public static final void InstrumentTradingRecurringOrderResultSuccessContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1143073746);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingRecurringOrderResultSuccessContentPreview)262@12298L671:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1143073746, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultSuccessContentPreview (InstrumentTradingRecurringOrderResultFragment.kt:262)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingRecurringOrderResultFragmentKt.INSTANCE.getLambda$382038606$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingRecurringOrderResultSuccessContentPreview$lambda$9;
                    InstrumentTradingRecurringOrderResultSuccessContentPreview$lambda$9 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingRecurringOrderResultSuccessContentPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingRecurringOrderResultSuccessContentPreview$lambda$9;
                }
            });
        }
    }

    public static final void InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1208505481);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview)284@13093L670:InstrumentTradingRecurringOrderResultFragment.kt#76cu58");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1208505481, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview (InstrumentTradingRecurringOrderResultFragment.kt:284)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingRecurringOrderResultFragmentKt.INSTANCE.getLambda$1995705861$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringOrderResultFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview$lambda$10;
                    InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview$lambda$10 = InstrumentTradingRecurringOrderResultFragmentKt.InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingUpdateRecurringOrderResultSuccessContentPreview$lambda$10;
                }
            });
        }
    }
}
