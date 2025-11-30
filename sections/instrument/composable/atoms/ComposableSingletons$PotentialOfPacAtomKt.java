package com.moneyfarm.sections.instrument.composable.atoms;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: PotentialOfPacAtom.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PotentialOfPacAtomKt {
    public static final ComposableSingletons$PotentialOfPacAtomKt INSTANCE = new ComposableSingletons$PotentialOfPacAtomKt();
    private static Function2<Composer, Integer, Unit> lambda$712036223 = ComposableLambdaKt.composableLambdaInstance(712036223, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$PotentialOfPacAtomKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_712036223$lambda$2;
            lambda_712036223$lambda$2 = ComposableSingletons$PotentialOfPacAtomKt.lambda_712036223$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_712036223$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1609884255 = ComposableLambdaKt.composableLambdaInstance(1609884255, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$PotentialOfPacAtomKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1609884255$lambda$3;
            lambda_1609884255$lambda$3 = ComposableSingletons$PotentialOfPacAtomKt.lambda_1609884255$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1609884255$lambda$3;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1609884255$app_playStoreRelease() {
        return lambda$1609884255;
    }

    public final Function2<Composer, Integer, Unit> getLambda$712036223$app_playStoreRelease() {
        return lambda$712036223;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1609884255$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3466L79:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1609884255, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$PotentialOfPacAtomKt.lambda$1609884255.<anonymous> (PotentialOfPacAtom.kt:78)");
            }
            SmithersContextKt.SmithersContext(null, lambda$712036223, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_712036223$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3537L2,79@3492L47:PotentialOfPacAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712036223, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$PotentialOfPacAtomKt.lambda$712036223.<anonymous> (PotentialOfPacAtom.kt:79)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1367012001, "CC(remember):PotentialOfPacAtom.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$PotentialOfPacAtomKt$$ExternalSyntheticLambda2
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
            PotentialOfPacAtomKt.PotentialOfPacAtom(null, "123£", (Function0) rememberedValue, composer, 432, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
