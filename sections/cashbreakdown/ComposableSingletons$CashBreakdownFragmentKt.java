package com.moneyfarm.sections.cashbreakdown;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CashBreakdownFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CashBreakdownFragmentKt {
    public static final ComposableSingletons$CashBreakdownFragmentKt INSTANCE = new ComposableSingletons$CashBreakdownFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$686375414 = ComposableLambdaKt.composableLambdaInstance(686375414, false, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_686375414$lambda$6;
            lambda_686375414$lambda$6 = ComposableSingletons$CashBreakdownFragmentKt.lambda_686375414$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda_686375414$lambda$6;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$992432918 = ComposableLambdaKt.composableLambdaInstance(992432918, false, new Function2() { // from class: com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_992432918$lambda$7;
            lambda_992432918$lambda$7 = ComposableSingletons$CashBreakdownFragmentKt.lambda_992432918$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda_992432918$lambda$7;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$686375414$app_playStoreRelease() {
        return lambda$686375414;
    }

    public final Function2<Composer, Integer, Unit> getLambda$992432918$app_playStoreRelease() {
        return lambda$992432918;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_992432918$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C195@8255L407:CashBreakdownFragment.kt#bue53n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(992432918, i, -1, "com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt.lambda$992432918.<anonymous> (CashBreakdownFragment.kt:195)");
            }
            SmithersContextKt.SmithersContext(null, lambda$686375414, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_686375414$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C205@8612L2,206@8628L2,207@8644L2,196@8303L353:CashBreakdownFragment.kt#bue53n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(686375414, i, -1, "com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt.lambda$686375414.<anonymous> (CashBreakdownFragment.kt:196)");
            }
            CashBreakdownFragment.Companion companion = CashBreakdownFragment.INSTANCE;
            BigDecimal valueOf = BigDecimal.valueOf(6969.42d);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal valueOf2 = BigDecimal.valueOf(666L);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            BigDecimal valueOf3 = BigDecimal.valueOf(0.123919231d);
            Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
            BigDecimal valueOf4 = BigDecimal.valueOf(123.137d);
            Intrinsics.checkNotNullExpressionValue(valueOf4, "valueOf(...)");
            CashBreakdownUIModel cashBreakdownUIModel = new CashBreakdownUIModel("poad3d", valueOf, valueOf2, valueOf3, valueOf4, PlatformEntity.IT);
            ComposerKt.sourceInformationMarkerStart(composer, -1818179816, "CC(remember):CashBreakdownFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0<Unit> function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1818179304, "CC(remember):CashBreakdownFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0<Unit> function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1818178792, "CC(remember):CashBreakdownFragment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.cashbreakdown.ComposableSingletons$CashBreakdownFragmentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.Content(cashBreakdownUIModel, function0, function02, (Function0) rememberedValue3, composer, 28080);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
