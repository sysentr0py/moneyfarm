package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AnimatedIllustrationsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionElectResultScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionElectResultScreenKt {
    public static final ComposableSingletons$CorporateActionElectResultScreenKt INSTANCE = new ComposableSingletons$CorporateActionElectResultScreenKt();

    /* renamed from: lambda$-900013866, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f610lambda$900013866 = ComposableLambdaKt.composableLambdaInstance(-900013866, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionElectResultScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__900013866$lambda$0;
            lambda__900013866$lambda$0 = ComposableSingletons$CorporateActionElectResultScreenKt.lambda__900013866$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__900013866$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$83468999 = ComposableLambdaKt.composableLambdaInstance(83468999, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionElectResultScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_83468999$lambda$1;
            lambda_83468999$lambda$1 = ComposableSingletons$CorporateActionElectResultScreenKt.lambda_83468999$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_83468999$lambda$1;
        }
    });

    /* renamed from: getLambda$-900013866$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19051getLambda$900013866$app_playStoreRelease() {
        return f610lambda$900013866;
    }

    public final Function2<Composer, Integer, Unit> getLambda$83468999$app_playStoreRelease() {
        return lambda$83468999;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__900013866$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1804L22:CorporateActionElectResultScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-900013866, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionElectResultScreenKt.lambda$-900013866.<anonymous> (CorporateActionElectResultScreen.kt:41)");
            }
            AnimatedIllustrationsKt.AnimatedConfirmation(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_83468999$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@3004L15:CorporateActionElectResultScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(83468999, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionElectResultScreenKt.lambda$83468999.<anonymous> (CorporateActionElectResultScreen.kt:68)");
            }
            AnimatedIllustrationsKt.AnimatedError(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
