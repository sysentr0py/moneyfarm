package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreviewKt {
    public static final ComposableSingletons$MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreviewKt INSTANCE = new ComposableSingletons$MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2071252484 = ComposableLambdaKt.composableLambdaInstance(2071252484, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2071252484$lambda$0;
            lambda_2071252484$lambda$0 = ComposableSingletons$MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreviewKt.lambda_2071252484$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2071252484$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2071252484$designSystem_playStoreRelease() {
        return lambda$2071252484;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2071252484$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@698L33:MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2071252484, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreviewKt.lambda$2071252484.<anonymous> (MiniCardActionNoTagNoCtaPreviewMiniCardMiniCardActionNoTagNoCtaPreview.kt:14)");
            }
            MiniCardActionKt.MiniCardActionNoTagNoCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
