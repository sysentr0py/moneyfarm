package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: CommonCards.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$CommonCardsKt {
    public static final ComposableSingletons$CommonCardsKt INSTANCE = new ComposableSingletons$CommonCardsKt();
    private static Function2<Composer, Integer, Unit> lambda$53859461 = ComposableLambdaKt.composableLambdaInstance(53859461, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CommonCardsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_53859461$lambda$2;
            lambda_53859461$lambda$2 = ComposableSingletons$CommonCardsKt.lambda_53859461$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_53859461$lambda$2;
        }
    });

    /* renamed from: lambda$-987951259, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f864lambda$987951259 = ComposableLambdaKt.composableLambdaInstance(-987951259, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CommonCardsKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__987951259$lambda$3;
            lambda__987951259$lambda$3 = ComposableSingletons$CommonCardsKt.lambda__987951259$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__987951259$lambda$3;
        }
    });

    /* renamed from: getLambda$-987951259$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21307getLambda$987951259$app_playStoreRelease() {
        return f864lambda$987951259;
    }

    public final Function2<Composer, Integer, Unit> getLambda$53859461$app_playStoreRelease() {
        return lambda$53859461;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__987951259$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C30@1089L48:CommonCards.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-987951259, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$CommonCardsKt.lambda$-987951259.<anonymous> (CommonCards.kt:30)");
            }
            SmithersContextKt.SmithersContext(null, lambda$53859461, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_53859461$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C31@1129L2,31@1115L16:CommonCards.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(53859461, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$CommonCardsKt.lambda$53859461.<anonymous> (CommonCards.kt:31)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 219335239, "CC(remember):CommonCards.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CommonCardsKt$$ExternalSyntheticLambda0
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
            CommonCardsKt.ContactUsCard(null, (Function0) rememberedValue, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
