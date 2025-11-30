package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreviewKt {
    public static final ComposableSingletons$PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreviewKt INSTANCE = new ComposableSingletons$PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1534074276 = ComposableLambdaKt.composableLambdaInstance(1534074276, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1534074276$lambda$0;
            lambda_1534074276$lambda$0 = ComposableSingletons$PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreviewKt.lambda_1534074276$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1534074276$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1534074276$app_playStoreRelease() {
        return lambda$1534074276;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1534074276$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@699L27:PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1534074276, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreviewKt.lambda$1534074276.<anonymous> (PensionHowItWorksPreviewDefaultGroupPensionHowItWorksPreview.kt:14)");
            }
            PensionComponentsKt.PensionHowItWorks_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
