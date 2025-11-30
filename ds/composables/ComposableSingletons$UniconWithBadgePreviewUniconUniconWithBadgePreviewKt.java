package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithBadgePreviewUniconUniconWithBadgePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithBadgePreviewUniconUniconWithBadgePreviewKt {
    public static final ComposableSingletons$UniconWithBadgePreviewUniconUniconWithBadgePreviewKt INSTANCE = new ComposableSingletons$UniconWithBadgePreviewUniconUniconWithBadgePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2145362212 = ComposableLambdaKt.composableLambdaInstance(2145362212, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgePreviewUniconUniconWithBadgePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2145362212$lambda$0;
            lambda_2145362212$lambda$0 = ComposableSingletons$UniconWithBadgePreviewUniconUniconWithBadgePreviewKt.lambda_2145362212$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2145362212$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2145362212$designSystem_playStoreRelease() {
        return lambda$2145362212;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2145362212$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@647L24:UniconWithBadgePreviewUniconUniconWithBadgePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2145362212, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgePreviewUniconUniconWithBadgePreviewKt.lambda$2145362212.<anonymous> (UniconWithBadgePreviewUniconUniconWithBadgePreview.kt:14)");
            }
            UniconKt.UniconWithBadgePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
