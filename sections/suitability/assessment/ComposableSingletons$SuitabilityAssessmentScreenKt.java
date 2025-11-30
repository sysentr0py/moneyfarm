package com.moneyfarm.sections.suitability.assessment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SuitabilityAssessmentScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$SuitabilityAssessmentScreenKt {
    public static final ComposableSingletons$SuitabilityAssessmentScreenKt INSTANCE = new ComposableSingletons$SuitabilityAssessmentScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$54003557 = ComposableLambdaKt.composableLambdaInstance(54003557, false, new Function2() { // from class: com.moneyfarm.sections.suitability.assessment.ComposableSingletons$SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_54003557$lambda$0;
            lambda_54003557$lambda$0 = ComposableSingletons$SuitabilityAssessmentScreenKt.lambda_54003557$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_54003557$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$54003557$app_playStoreRelease() {
        return lambda$54003557;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_54003557$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1723L142:SuitabilityAssessmentScreen.kt#ljk1w2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(54003557, i, -1, "com.moneyfarm.sections.suitability.assessment.ComposableSingletons$SuitabilityAssessmentScreenKt.lambda$54003557.<anonymous> (SuitabilityAssessmentScreen.kt:41)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, null, 0L, false, 0, composer, HugeIcons.$stable | 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
