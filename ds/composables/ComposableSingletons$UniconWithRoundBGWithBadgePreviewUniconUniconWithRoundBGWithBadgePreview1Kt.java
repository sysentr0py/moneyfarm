package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1Kt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1Kt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1057384282 = ComposableLambdaKt.composableLambdaInstance(1057384282, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1057384282$lambda$0;
            lambda_1057384282$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1Kt.lambda_1057384282$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1057384282$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1057384282$designSystem_playStoreRelease() {
        return lambda$1057384282;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1057384282$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@703L35:UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1057384282, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1Kt.lambda$1057384282.<anonymous> (UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview1.kt:14)");
            }
            UniconKt.UniconWithRoundBGWithBadgePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
