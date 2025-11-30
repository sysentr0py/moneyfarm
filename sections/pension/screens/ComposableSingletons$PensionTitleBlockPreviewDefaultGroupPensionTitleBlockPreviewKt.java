package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreviewKt {
    public static final ComposableSingletons$PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreviewKt INSTANCE = new ComposableSingletons$PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$319615780 = ComposableLambdaKt.composableLambdaInstance(319615780, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_319615780$lambda$0;
            lambda_319615780$lambda$0 = ComposableSingletons$PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreviewKt.lambda_319615780$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_319615780$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$319615780$app_playStoreRelease() {
        return lambda$319615780;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_319615780$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@699L27:PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(319615780, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreviewKt.lambda$319615780.<anonymous> (PensionTitleBlockPreviewDefaultGroupPensionTitleBlockPreview.kt:14)");
            }
            PensionComponentsKt.PensionTitleBlock_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
