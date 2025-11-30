package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$2019709277 = ComposableLambdaKt.composableLambdaInstance(2019709277, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2019709277$lambda$0;
            lambda_2019709277$lambda$0 = ComposableSingletons$OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1Kt.lambda_2019709277$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2019709277$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2019709277$app_playStoreRelease() {
        return lambda$2019709277;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2019709277$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@753L37:OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2019709277, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1Kt.lambda$2019709277.<anonymous> (OptionStyleGridNoTagsContentPreviewOptionOptionStyleGridNoTagsContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleGridNoTagsContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
