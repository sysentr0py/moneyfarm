package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreviewKt {
    public static final ComposableSingletons$CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreviewKt INSTANCE = new ComposableSingletons$CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreviewKt();

    /* renamed from: lambda$-488819604, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f609lambda$488819604 = ComposableLambdaKt.composableLambdaInstance(-488819604, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__488819604$lambda$0;
            lambda__488819604$lambda$0 = ComposableSingletons$CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreviewKt.lambda__488819604$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__488819604$lambda$0;
        }
    });

    /* renamed from: getLambda$-488819604$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19050getLambda$488819604$app_playStoreRelease() {
        return f609lambda$488819604;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__488819604$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@834L48:CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreview.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-488819604, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreviewKt.lambda$-488819604.<anonymous> (CorporateActionElectResultScreenFailurePreviewDefaultGroupCorporateActionElectResultScreenFailurePreview.kt:15)");
            }
            CorporateActionElectResultScreenKt.CorporateActionElectResultScreenFailurePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
