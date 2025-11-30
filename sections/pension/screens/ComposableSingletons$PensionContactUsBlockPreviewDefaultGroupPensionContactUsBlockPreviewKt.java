package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreviewKt {
    public static final ComposableSingletons$PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreviewKt INSTANCE = new ComposableSingletons$PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$285959076 = ComposableLambdaKt.composableLambdaInstance(285959076, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_285959076$lambda$0;
            lambda_285959076$lambda$0 = ComposableSingletons$PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreviewKt.lambda_285959076$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_285959076$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$285959076$app_playStoreRelease() {
        return lambda$285959076;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_285959076$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@719L31:PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(285959076, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreviewKt.lambda$285959076.<anonymous> (PensionContactUsBlockPreviewDefaultGroupPensionContactUsBlockPreview.kt:14)");
            }
            PensionComponentsKt.PensionContactUsBlock_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
