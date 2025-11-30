package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreviewKt {
    public static final ComposableSingletons$UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreviewKt INSTANCE = new ComposableSingletons$UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$875442276 = ComposableLambdaKt.composableLambdaInstance(875442276, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_875442276$lambda$0;
            lambda_875442276$lambda$0 = ComposableSingletons$UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreviewKt.lambda_875442276$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_875442276$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$875442276$designSystem_playStoreRelease() {
        return lambda$875442276;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_875442276$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@687L32:UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(875442276, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreviewKt.lambda$875442276.<anonymous> (UniconWithBadgeNegativePreviewUniconUniconWithBadgeNegativePreview.kt:14)");
            }
            UniconKt.UniconWithBadgeNegativePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
