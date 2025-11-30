package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreviewKt {
    public static final ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreviewKt INSTANCE = new ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2028164780 = ComposableLambdaKt.composableLambdaInstance(2028164780, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2028164780$lambda$0;
            lambda_2028164780$lambda$0 = ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreviewKt.lambda_2028164780$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2028164780$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2028164780$app_playStoreRelease() {
        return lambda$2028164780;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2028164780$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@914L64:CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreview.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2028164780, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreviewKt.lambda$2028164780.<anonymous> (CorporateActionDetailsMainScreenContentWithElectOptionsPreviewDefaultGroupCorporateActionDetailsMainScreenContentWithElectOptionsPreview.kt:15)");
            }
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenContentWithElectOptionsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
