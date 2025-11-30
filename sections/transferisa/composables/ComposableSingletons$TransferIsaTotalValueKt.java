package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: TransferIsaTotalValue.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaTotalValueKt {
    public static final ComposableSingletons$TransferIsaTotalValueKt INSTANCE = new ComposableSingletons$TransferIsaTotalValueKt();
    private static Function2<Composer, Integer, Unit> lambda$670472759 = ComposableLambdaKt.composableLambdaInstance(670472759, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_670472759$lambda$6;
            lambda_670472759$lambda$6 = ComposableSingletons$TransferIsaTotalValueKt.lambda_670472759$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda_670472759$lambda$6;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1442661115 = ComposableLambdaKt.composableLambdaInstance(1442661115, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1442661115$lambda$7;
            lambda_1442661115$lambda$7 = ComposableSingletons$TransferIsaTotalValueKt.lambda_1442661115$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1442661115$lambda$7;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1442661115$app_playStoreRelease() {
        return lambda$1442661115;
    }

    public final Function2<Composer, Integer, Unit> getLambda$670472759$app_playStoreRelease() {
        return lambda$670472759;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1442661115$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C164@6185L228:TransferIsaTotalValue.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1442661115, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt.lambda$1442661115.<anonymous> (TransferIsaTotalValue.kt:164)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$670472759, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_670472759$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@6317L2,168@6354L2,169@6387L2,165@6207L196:TransferIsaTotalValue.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(670472759, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt.lambda$670472759.<anonymous> (TransferIsaTotalValue.kt:165)");
            }
            TransferIsaTotalValueUiState transferIsaTotalValueContent = TransferIsaTotalValueKt.transferIsaTotalValueContent();
            ComposerKt.sourceInformationMarkerStart(composer, 79230969, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_670472759$lambda$6$lambda$1$lambda$0;
                        lambda_670472759$lambda$6$lambda$1$lambda$0 = ComposableSingletons$TransferIsaTotalValueKt.lambda_670472759$lambda$6$lambda$1$lambda$0((BigDecimal) obj);
                        return lambda_670472759$lambda$6$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 79232153, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_670472759$lambda$6$lambda$3$lambda$2;
                        lambda_670472759$lambda$6$lambda$3$lambda$2 = ComposableSingletons$TransferIsaTotalValueKt.lambda_670472759$lambda$6$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                        return lambda_670472759$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 79233209, "CC(remember):TransferIsaTotalValue.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaTotalValueKt$$ExternalSyntheticLambda4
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
            TransferIsaTotalValueKt.TransferIsaTotalValue(transferIsaTotalValueContent, function1, function12, (Function0) rememberedValue3, null, composer, 3504, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_670472759$lambda$6$lambda$1$lambda$0(BigDecimal bigDecimal) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_670472759$lambda$6$lambda$3$lambda$2(boolean z) {
        return Unit.INSTANCE;
    }
}
