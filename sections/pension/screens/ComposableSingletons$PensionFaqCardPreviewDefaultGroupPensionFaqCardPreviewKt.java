package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PensionFaqCardPreviewDefaultGroupPensionFaqCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PensionFaqCardPreviewDefaultGroupPensionFaqCardPreviewKt {
    public static final ComposableSingletons$PensionFaqCardPreviewDefaultGroupPensionFaqCardPreviewKt INSTANCE = new ComposableSingletons$PensionFaqCardPreviewDefaultGroupPensionFaqCardPreviewKt();

    /* renamed from: lambda$-318812060, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f711lambda$318812060 = ComposableLambdaKt.composableLambdaInstance(-318812060, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionFaqCardPreviewDefaultGroupPensionFaqCardPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__318812060$lambda$0;
            lambda__318812060$lambda$0 = ComposableSingletons$PensionFaqCardPreviewDefaultGroupPensionFaqCardPreviewKt.lambda__318812060$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__318812060$lambda$0;
        }
    });

    /* renamed from: getLambda$-318812060$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20081getLambda$318812060$app_playStoreRelease() {
        return f711lambda$318812060;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__318812060$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@684L24:PensionFaqCardPreviewDefaultGroupPensionFaqCardPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-318812060, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$PensionFaqCardPreviewDefaultGroupPensionFaqCardPreviewKt.lambda$-318812060.<anonymous> (PensionFaqCardPreviewDefaultGroupPensionFaqCardPreview.kt:14)");
            }
            PensionComponentsKt.PensionFaqCard_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
