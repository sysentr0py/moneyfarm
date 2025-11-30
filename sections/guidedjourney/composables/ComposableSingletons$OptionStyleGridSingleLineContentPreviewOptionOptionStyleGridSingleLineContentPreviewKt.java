package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1023715739 = ComposableLambdaKt.composableLambdaInstance(1023715739, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1023715739$lambda$0;
            lambda_1023715739$lambda$0 = ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreviewKt.lambda_1023715739$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1023715739$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1023715739$app_playStoreRelease() {
        return lambda$1023715739;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1023715739$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@772L41:OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1023715739, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreviewKt.lambda$1023715739.<anonymous> (OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview.kt:14)");
            }
            OptionKt.OptionStyleGridSingleLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
