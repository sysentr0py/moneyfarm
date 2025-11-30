package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1958664413 = ComposableLambdaKt.composableLambdaInstance(1958664413, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1958664413$lambda$0;
            lambda_1958664413$lambda$0 = ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1Kt.lambda_1958664413$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1958664413$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1958664413$app_playStoreRelease() {
        return lambda$1958664413;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1958664413$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@773L41:OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1958664413, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1Kt.lambda$1958664413.<anonymous> (OptionStyleGridSingleLineContentPreviewOptionOptionStyleGridSingleLineContentPreview1.kt:14)");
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
