package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionAdCardPreviewDefaultGroupPensionAdCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionAdCardPreviewDefaultGroupPensionAdCardPreviewKt {
    public static final ComposableSingletons$PensionAdCardPreviewDefaultGroupPensionAdCardPreviewKt INSTANCE = new ComposableSingletons$PensionAdCardPreviewDefaultGroupPensionAdCardPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$996663460 = ComposableLambdaKt.composableLambdaInstance(996663460, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionAdCardPreviewDefaultGroupPensionAdCardPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_996663460$lambda$0;
            lambda_996663460$lambda$0 = ComposableSingletons$PensionAdCardPreviewDefaultGroupPensionAdCardPreviewKt.lambda_996663460$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_996663460$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$996663460$app_playStoreRelease() {
        return lambda$996663460;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_996663460$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@679L23:PensionAdCardPreviewDefaultGroupPensionAdCardPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(996663460, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionAdCardPreviewDefaultGroupPensionAdCardPreviewKt.lambda$996663460.<anonymous> (PensionAdCardPreviewDefaultGroupPensionAdCardPreview.kt:14)");
            }
            PensionComponentsKt.PensionAdCard_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
