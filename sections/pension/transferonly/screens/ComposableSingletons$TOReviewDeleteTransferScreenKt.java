package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: TOReviewDeleteTransferScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOReviewDeleteTransferScreenKt {
    public static final ComposableSingletons$TOReviewDeleteTransferScreenKt INSTANCE = new ComposableSingletons$TOReviewDeleteTransferScreenKt();

    /* renamed from: lambda$-1684643653, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f720lambda$1684643653 = ComposableLambdaKt.composableLambdaInstance(-1684643653, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOReviewDeleteTransferScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1684643653$lambda$2;
            lambda__1684643653$lambda$2 = ComposableSingletons$TOReviewDeleteTransferScreenKt.lambda__1684643653$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1684643653$lambda$2;
        }
    });

    /* renamed from: getLambda$-1684643653$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20156getLambda$1684643653$app_playStoreRelease() {
        return f720lambda$1684643653;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1684643653$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2827L2,68@2669L170:TOReviewDeleteTransferScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1684643653, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOReviewDeleteTransferScreenKt.lambda$-1684643653.<anonymous> (TOReviewDeleteTransferScreen.kt:68)");
            }
            TransferOnlyStateHolder transferOnlyStateHolder = new TransferOnlyStateHolder();
            ComposerKt.sourceInformationMarkerStart(composer, 260125437, "CC(remember):TOReviewDeleteTransferScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOReviewDeleteTransferScreenKt$$ExternalSyntheticLambda1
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
            TOReviewDeleteTransferScreenKt.TransferOnlyReviewDeleteTransferScreen("", transferOnlyStateHolder, (Function0) rememberedValue, composer, 390, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
