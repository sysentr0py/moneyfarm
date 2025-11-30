package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$712700761 = ComposableLambdaKt.composableLambdaInstance(712700761, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_712700761$lambda$0;
            lambda_712700761$lambda$0 = ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1Kt.lambda_712700761$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_712700761$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$712700761$app_playStoreRelease() {
        return lambda$712700761;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_712700761$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@768L40:OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712700761, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1Kt.lambda$712700761.<anonymous> (OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleGridMultiLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
