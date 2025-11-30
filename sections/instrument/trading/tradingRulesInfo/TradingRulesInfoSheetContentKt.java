package com.moneyfarm.sections.instrument.trading.tradingRulesInfo;

import android.content.Context;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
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
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.TradingBreakdownSheetKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.common.TradingInfoModalUIModel;
import com.moneyfarm.sections.instrument.trading.common.TradingPageCommonUI;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.model.VolatilityReserveUIModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Device;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingRulesInfoSheetContent.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0017\"\u001b\u0010\u0000\u001a\u00020\u00018Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001b\u0010\u0006\u001a\u00020\u00018Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005¨\u0006\u0019"}, d2 = {"PreviewTradingRulesUIModelDetailedShareInvesting", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "getPreviewTradingRulesUIModelDetailedShareInvesting$annotations", "()V", "getPreviewTradingRulesUIModelDetailedShareInvesting", "()Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "PreviewTradingRulesUIModelDetailedAdviceAndExecution", "getPreviewTradingRulesUIModelDetailedAdviceAndExecution$annotations", "getPreviewTradingRulesUIModelDetailedAdviceAndExecution", "TradingRulesInfoSheetContent", "", Device.JsonKeys.MODEL, "instrumentName", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "onAddFundsClick", "Lkotlin/Function0;", "onDismiss", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;Ljava/lang/String;Lcom/moneyfarm/domain/entities/PlatformEntity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ShareInvestingContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "AdviceAndExecutionContentPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingRulesInfoSheetContentKt {

    /* compiled from: TradingRulesInfoSheetContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdviceAndExecutionContentPreview$lambda$41(int i, Composer composer, int i2) {
        AdviceAndExecutionContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareInvestingContentPreview$lambda$40(int i, Composer composer, int i2) {
        ShareInvestingContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$39(TradingRulesUIModel.Detailed detailed, String str, PlatformEntity platformEntity, Function0 function0, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TradingRulesInfoSheetContent(detailed, str, platformEntity, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getPreviewTradingRulesUIModelDetailedAdviceAndExecution$annotations() {
    }

    public static /* synthetic */ void getPreviewTradingRulesUIModelDetailedShareInvesting$annotations() {
    }

    public static final TradingRulesUIModel.Detailed getPreviewTradingRulesUIModelDetailedShareInvesting() {
        BigDecimal valueOf = BigDecimal.valueOf(2000);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        BigDecimal valueOf2 = BigDecimal.valueOf(1000);
        Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
        BigDecimal valueOf3 = BigDecimal.valueOf(2);
        Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
        BigDecimal valueOf4 = BigDecimal.valueOf(20);
        Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
        VolatilityReserveUIModel volatilityReserveUIModel = new VolatilityReserveUIModel(valueOf3, valueOf4);
        List listOf = CollectionsKt.listOf((Object[]) new TradingRulesUIModel.Detailed.FeeEntry[]{new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m17326getTaxAccruedInterestJxLJQgU(), new BigDecimal(String.valueOf(8.99d)), true, TradingInfoModalUIModel.AccruedInterest.INSTANCE, null), new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m17352getTaxUkStampOfDutyJxLJQgU(), new BigDecimal(String.valueOf(1.05d)), true, TradingInfoModalUIModel.UKStampOfDuty.INSTANCE, null), new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m13997getInstrumentOrderFeesJxLJQgU(), new BigDecimal(String.valueOf(3.95d)), false, null, null)});
        BigDecimal valueOf5 = BigDecimal.valueOf(975);
        Intrinsics.checkNotNullExpressionValue(valueOf5, "valueOf(...)");
        return new TradingRulesUIModel.Detailed(valueOf, valueOf2, volatilityReserveUIModel, listOf, valueOf5, null);
    }

    public static final TradingRulesUIModel.Detailed getPreviewTradingRulesUIModelDetailedAdviceAndExecution() {
        BigDecimal valueOf = BigDecimal.valueOf(2000);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        BigDecimal valueOf2 = BigDecimal.valueOf(1000);
        Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
        List listOf = CollectionsKt.listOf(new TradingRulesUIModel.Detailed.FeeEntry(MfSSmithersKey.INSTANCE.m13167getCertificateBuyPageReviewAdvisoryFeeJxLJQgU(), new BigDecimal(String.valueOf(4.2d)), true, TradingInfoModalUIModel.AdvisoryFee.INSTANCE, null));
        BigDecimal valueOf3 = BigDecimal.valueOf(975);
        Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
        BigDecimal valueOf4 = BigDecimal.valueOf(TypedValues.CycleType.TYPE_EASING);
        Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
        return new TradingRulesUIModel.Detailed(valueOf, valueOf2, null, listOf, valueOf3, valueOf4);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TradingRulesInfoSheetContent(final TradingRulesUIModel.Detailed model, final String instrumentName, final PlatformEntity platformEntity, final Function0<Unit> onAddFundsClick, final Function0<Unit> onDismiss, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        ComposableLambda rememberComposableLambda;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
        Intrinsics.checkNotNullParameter(onAddFundsClick, "onAddFundsClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(1286145629);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingRulesInfoSheetContent)N(model,instrumentName,platform,onAddFundsClick,onDismiss,modifier)91@3356L7,92@3395L7,95@3453L164,100@3647L297,124@4576L5914,245@10510L279,94@3408L7387:TradingRulesInfoSheetContent.kt#2zv6bh");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(instrumentName) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(platformEntity == null ? -1 : platformEntity.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onAddFundsClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 131072 : 65536;
            if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1286145629, i3, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent (TradingRulesInfoSheetContent.kt:90)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume2;
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1029225585, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TradingRulesInfoSheetContent$lambda$0;
                        TradingRulesInfoSheetContent$lambda$0 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$0(TradingRulesUIModel.Detailed.this, (Composer) obj, ((Integer) obj2).intValue());
                        return TradingRulesInfoSheetContent$lambda$0;
                    }
                }, startRestartGroup, 54);
                ComposableLambda rememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1474762896, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TradingRulesInfoSheetContent$lambda$1;
                        TradingRulesInfoSheetContent$lambda$1 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$1(SmithersContext.this, instrumentName, (Composer) obj, ((Integer) obj2).intValue());
                        return TradingRulesInfoSheetContent$lambda$1;
                    }
                }, startRestartGroup, 54);
                if (platformEntity == null) {
                    startRestartGroup.startReplaceGroup(162146397);
                    startRestartGroup.endReplaceGroup();
                    rememberComposableLambda = null;
                } else {
                    startRestartGroup.startReplaceGroup(162146398);
                    ComposerKt.sourceInformation(startRestartGroup, "*112@4055L491");
                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1099048835, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TradingRulesInfoSheetContent$lambda$3$lambda$2;
                            TradingRulesInfoSheetContent$lambda$3$lambda$2 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$3$lambda$2(PlatformEntity.this, (Composer) obj, ((Integer) obj2).intValue());
                            return TradingRulesInfoSheetContent$lambda$3$lambda$2;
                        }
                    }, startRestartGroup, 54);
                    startRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -964578153, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changedInstance(model) | startRestartGroup.changedInstance(context);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit TradingRulesInfoSheetContent$lambda$35$lambda$34;
                            TradingRulesInfoSheetContent$lambda$35$lambda$34 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34(TradingRulesUIModel.Detailed.this, smithersContext, context, (LazyListScope) obj);
                            return TradingRulesInfoSheetContent$lambda$35$lambda$34;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposableLambda rememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-1858699645, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit TradingRulesInfoSheetContent$lambda$38;
                        TradingRulesInfoSheetContent$lambda$38 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$38(SmithersContext.this, onDismiss, onAddFundsClick, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return TradingRulesInfoSheetContent$lambda$38;
                    }
                }, startRestartGroup, 54);
                int i5 = i3 >> 6;
                TradingBreakdownSheetKt.TradingBreakdownSheet(rememberComposableLambda2, rememberComposableLambda3, onDismiss, companion, rememberComposableLambda, (Function1) rememberedValue, rememberComposableLambda4, startRestartGroup, (i5 & 7168) | (i5 & 896) | 1572918, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TradingRulesInfoSheetContent$lambda$39;
                        TradingRulesInfoSheetContent$lambda$39 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$39(TradingRulesUIModel.Detailed.this, instrumentName, platformEntity, onAddFundsClick, onDismiss, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return TradingRulesInfoSheetContent$lambda$39;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$0(TradingRulesUIModel.Detailed detailed, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@3467L140:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1029225585, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous> (TradingRulesInfoSheetContent.kt:96)");
            }
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            BigDecimal maximumAllowedInvestmentAmount = detailed.getMaximumAllowedInvestmentAmount();
            if (maximumAllowedInvestmentAmount == null) {
                maximumAllowedInvestmentAmount = detailed.getAvailableForTradingCash();
            }
            TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(mfStringUtils, maximumAllowedInvestmentAmount, false, null, 6, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$1(SmithersContext smithersContext, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C101@3661L273:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1474762896, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous> (TradingRulesInfoSheetContent.kt:101)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15490getPortfolioAssetsInstrumentTradingRulesSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, str)), null, null, 0, R.color.TextLabelLight, 0, 0, composer, 0, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$3$lambda$2(PlatformEntity platformEntity, Composer composer, int i) {
        HugeIcons icon;
        ComposerKt.sourceInformation(composer, "C119@4387L6,120@4476L6,113@4073L459:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1099048835, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:113)");
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[platformEntity.ordinal()];
            if (i2 == 1) {
                icon = HugeIcons.INSTANCE.getIcon("euro-square");
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon = HugeIcons.INSTANCE.getIcon("pound-square");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(icon, null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 212);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34(final TradingRulesUIModel.Detailed detailed, final SmithersContext smithersContext, final Context context, LazyListScope TradingBreakdownSheet) {
        Intrinsics.checkNotNullParameter(TradingBreakdownSheet, "$this$TradingBreakdownSheet");
        LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(-468790121, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6;
                TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6(SmithersContext.this, detailed, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6;
            }
        }), 3, null);
        if (detailed.getUnsettledCash().compareTo(BigDecimal.ZERO) != 0) {
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(1299912796, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11(context, smithersContext, detailed, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11;
                }
            }), 3, null);
        }
        final VolatilityReserveUIModel volatilityReserve = detailed.getVolatilityReserve();
        if (volatilityReserve != null) {
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(-1592961366, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16(context, smithersContext, volatilityReserve, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16;
                }
            }), 3, null);
        }
        List<TradingRulesUIModel.Detailed.FeeEntry> fees = detailed.getFees();
        if (fees != null) {
            for (final TradingRulesUIModel.Detailed.FeeEntry feeEntry : fees) {
                LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(-745786474, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23;
                        TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23(TradingRulesUIModel.Detailed.FeeEntry.this, smithersContext, context, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23;
                    }
                }), 3, null);
            }
        }
        LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableSingletons$TradingRulesInfoSheetContentKt.INSTANCE.m19809getLambda$1680162560$app_playStoreRelease(), 3, null);
        LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(-341670305, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27;
                TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27(TradingRulesUIModel.Detailed.this, smithersContext, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27;
            }
        }), 3, null);
        final BigDecimal maximumAllowedInvestmentAmount = detailed.getMaximumAllowedInvestmentAmount();
        if (maximumAllowedInvestmentAmount != null) {
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableSingletons$TradingRulesInfoSheetContentKt.INSTANCE.getLambda$661142111$app_playStoreRelease(), 3, null);
            LazyListScope.item$default(TradingBreakdownSheet, null, null, ComposableLambdaKt.composableLambdaInstance(1271347286, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32(context, smithersContext, maximumAllowedInvestmentAmount, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6(final SmithersContext smithersContext, final TradingRulesUIModel.Detailed detailed, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C127@4664L93,128@4787L62,126@4613L288:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-468790121, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:126)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSlice(ComposableLambdaKt.rememberComposableLambda(-1999990160, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$4;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$4 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$4(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$4;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(886766385, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$5;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$5 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$5(TradingRulesUIModel.Detailed.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$5;
                }
            }, composer, 54), null, null, true, false, null, null, composer, 24630, 236);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$4(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@4666L89:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999990160, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:127)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15483xe5e2c1d4(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$6$lambda$5(TradingRulesUIModel.Detailed detailed, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@4789L58:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(886766385, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:128)");
            }
            TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, detailed.getTotalAvailableCash(), false, null, 6, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11(final Context context, final SmithersContext smithersContext, final TradingRulesUIModel.Detailed detailed, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C135@5085L93,136@5212L57,137@5305L490,134@5030L787:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1299912796, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:134)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1840637195, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$7;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$7 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$7;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1822210442, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$8;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$8 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$8(TradingRulesUIModel.Detailed.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$8;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -619276186, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$10$lambda$9;
                        TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$10$lambda$9 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$10$lambda$9(context, smithersContext);
                        return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, (Function0) rememberedValue, false, false, null, null, composer, 54, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C135@5087L89:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1840637195, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:135)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15493x44505dbd(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$8(TradingRulesUIModel.Detailed detailed, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@5214L53:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1822210442, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:136)");
            }
            TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, detailed.getUnsettledCash(), false, null, 6, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$11$lambda$10$lambda$9(Context context, SmithersContext smithersContext) {
        TradingPageCommonUI.showListEntryInfoSheet$default(TradingPageCommonUI.INSTANCE, context, smithersContext, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15492xc2f27c2f(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15491x17f2f113(), new MfSParam[0]), null, 16, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16(final Context context, final SmithersContext smithersContext, final VolatilityReserveUIModel volatilityReserveUIModel, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C152@5992L404,160@6430L395,168@6861L320,151@5937L1266:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1592961366, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:151)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(885934769, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$12;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$12 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$12(SmithersContext.this, volatilityReserveUIModel, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$12;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-359973168, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$13;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$13 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$13(SmithersContext.this, volatilityReserveUIModel, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$13;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1827484758, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext) | composer.changedInstance(volatilityReserveUIModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$15$lambda$14;
                        TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$15$lambda$14 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$15$lambda$14(context, smithersContext, volatilityReserveUIModel);
                        return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, (Function0) rememberedValue, false, false, null, null, composer, 54, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$12(SmithersContext smithersContext, VolatilityReserveUIModel volatilityReserveUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C153@6022L348:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(885934769, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:153)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15497xc1a67179(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, volatilityReserveUIModel.getAdjustmentPercentage(), false, 2, null))), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$13(SmithersContext smithersContext, VolatilityReserveUIModel volatilityReserveUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C161@6460L339:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-359973168, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:161)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15498x508eb792(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, volatilityReserveUIModel.getEstimatedAmount(), false, null, 6, null))), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$17$lambda$16$lambda$15$lambda$14(Context context, SmithersContext smithersContext, VolatilityReserveUIModel volatilityReserveUIModel) {
        TradingPageCommonUI.INSTANCE.showListEntryInfoSheet(context, smithersContext, new TradingInfoModalUIModel.VolatilityReserve(volatilityReserveUIModel.getAdjustmentPercentage()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23(final TradingRulesUIModel.Detailed.FeeEntry feeEntry, final SmithersContext smithersContext, final Context context, LazyItemScope item, Composer composer, int i) {
        Function0 function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C181@7368L34,182@7436L637,180@7313L1320:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745786474, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:180)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-100256675, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$18;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$18 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$18(SmithersContext.this, feeEntry, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$18;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-396299460, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$19;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$19 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$19(TradingRulesUIModel.Detailed.FeeEntry.this, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$19;
                }
            }, composer, 54);
            final TradingInfoModalUIModel tradingInfo = feeEntry.getTradingInfo();
            if (tradingInfo == null) {
                composer.startReplaceGroup(141817669);
                composer.endReplaceGroup();
                function0 = null;
            } else {
                composer.startReplaceGroup(141817670);
                ComposerKt.sourceInformation(composer, "*196@8159L426");
                ComposerKt.sourceInformationMarkerStart(composer, -285953137, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext) | composer.changed(tradingInfo);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20;
                            TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(context, smithersContext, tradingInfo);
                            return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, function0, false, false, null, null, composer, 54, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$18(SmithersContext smithersContext, TradingRulesUIModel.Detailed.FeeEntry feeEntry, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C181@7370L30:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-100256675, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:181)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(feeEntry.m19722getLabelKeyJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$19(TradingRulesUIModel.Detailed.FeeEntry feeEntry, SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C184@7554L493:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-396299460, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:183)");
            }
            String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, feeEntry.getAmount(), false, null, 6, null);
            if (feeEntry.isEstimate()) {
                formatAmount$default = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15482getPortfolioAssetsInstrumentTradingRulesAnyFeeValueJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, formatAmount$default));
            }
            TextKt.m2626Text4IGK_g(formatAmount$default, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(Context context, SmithersContext smithersContext, TradingInfoModalUIModel tradingInfoModalUIModel) {
        TradingPageCommonUI.INSTANCE.showListEntryInfoSheet(context, smithersContext, tradingInfoModalUIModel.getTitle(), tradingInfoModalUIModel.getDescription(), tradingInfoModalUIModel.getButtonTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27(final TradingRulesUIModel.Detailed detailed, final SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C215@8833L89,216@8952L67,214@8782L488:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-341670305, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:214)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSlice(ComposableLambdaKt.rememberComposableLambda(1348874744, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$25;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$25 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$25(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$25;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(973041273, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$26;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$26 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$26(TradingRulesUIModel.Detailed.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$26;
                }
            }, composer, 54), null, null, false, detailed.getMaximumAllowedInvestmentAmount() == null, new TradingBreakdownSliceTextStyle(true, null, 2, null), new TradingBreakdownSliceTextStyle(true, null, 2, null), composer, 14155830, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$25(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C215@8835L85:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1348874744, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:215)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15484getPortfolioAssetsInstrumentTradingRulesAvailableTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$27$lambda$26(TradingRulesUIModel.Detailed detailed, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C216@8954L63:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(973041273, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:216)");
            }
            TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, detailed.getAvailableForTradingCash(), false, null, 6, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32(final Context context, final SmithersContext smithersContext, final BigDecimal bigDecimal, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C228@9531L92,229@9657L40,230@9733L488,227@9476L972:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1271347286, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:227)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1916877085, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$28;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$28 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$28(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$28;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1620834300, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$29;
                    TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$29 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$29(bigDecimal, (Composer) obj, ((Integer) obj2).intValue());
                    return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$29;
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1994039198, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(smithersContext);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                        TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(context, smithersContext);
                        return TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingBreakdownSliceKt.TradingBreakdownSlice(rememberComposableLambda, rememberComposableLambda2, null, (Function0) rememberedValue, false, true, new TradingBreakdownSliceTextStyle(true, null, 2, null), new TradingBreakdownSliceTextStyle(true, null, 2, null), composer, 14352438, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$28(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C228@9533L88:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1916877085, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:228)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15489xdff4b7f8(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$29(BigDecimal bigDecimal, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C229@9659L36:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1620834300, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TradingRulesInfoSheetContent.kt:229)");
            }
            TextKt.m2626Text4IGK_g(MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(Context context, SmithersContext smithersContext) {
        TradingPageCommonUI.showListEntryInfoSheet$default(TradingPageCommonUI.INSTANCE, context, smithersContext, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15488xe41940ea(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15487x2e23fd8e(), new MfSParam[0]), null, 16, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$38(SmithersContext smithersContext, final Function0 function0, final Function0 function02, RowScope TradingBreakdownSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TradingBreakdownSheet, "$this$TradingBreakdownSheet");
        ComposerKt.sourceInformation(composer, "C249@10702L77,246@10524L255:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1858699645, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContent.<anonymous> (TradingRulesInfoSheetContent.kt:246)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15486getPortfolioAssetsInstrumentTradingRulesCtaTitleJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 496042512, "CC(remember):TradingRulesInfoSheetContent.kt#9igjgp");
            boolean changed = composer.changed(function0) | composer.changed(function02);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TradingRulesInfoSheetContent$lambda$38$lambda$37$lambda$36;
                        TradingRulesInfoSheetContent$lambda$38$lambda$37$lambda$36 = TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent$lambda$38$lambda$37$lambda$36(Function0.this, function02);
                        return TradingRulesInfoSheetContent$lambda$38$lambda$37$lambda$36;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingRulesInfoSheetContent$lambda$38$lambda$37$lambda$36(Function0 function0, Function0 function02) {
        function0.invoke();
        function02.invoke();
        return Unit.INSTANCE;
    }

    public static final void ShareInvestingContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1178505466);
        ComposerKt.sourceInformation(startRestartGroup, "C(ShareInvestingContentPreview)260@10912L313:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178505466, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.ShareInvestingContentPreview (TradingRulesInfoSheetContent.kt:260)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TradingRulesInfoSheetContentKt.INSTANCE.m19810getLambda$446217354$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ShareInvestingContentPreview$lambda$40;
                    ShareInvestingContentPreview$lambda$40 = TradingRulesInfoSheetContentKt.ShareInvestingContentPreview$lambda$40(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ShareInvestingContentPreview$lambda$40;
                }
            });
        }
    }

    public static final void AdviceAndExecutionContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(95744613);
        ComposerKt.sourceInformation(startRestartGroup, "C(AdviceAndExecutionContentPreview)275@11344L319:TradingRulesInfoSheetContent.kt#2zv6bh");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(95744613, i, -1, "com.moneyfarm.sections.instrument.trading.tradingRulesInfo.AdviceAndExecutionContentPreview (TradingRulesInfoSheetContent.kt:275)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TradingRulesInfoSheetContentKt.INSTANCE.m19808getLambda$1542977823$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AdviceAndExecutionContentPreview$lambda$41;
                    AdviceAndExecutionContentPreview$lambda$41 = TradingRulesInfoSheetContentKt.AdviceAndExecutionContentPreview$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AdviceAndExecutionContentPreview$lambda$41;
                }
            });
        }
    }
}
