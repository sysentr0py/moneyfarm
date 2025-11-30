package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreviewKt {
    public static final ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreviewKt INSTANCE = new ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2097669700 = ComposableLambdaKt.composableLambdaInstance(2097669700, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2097669700$lambda$0;
            lambda_2097669700$lambda$0 = ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreviewKt.lambda_2097669700$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2097669700$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2097669700$designSystem_playStoreRelease() {
        return lambda$2097669700;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2097669700$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@748L37:ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2097669700, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreviewKt.lambda$2097669700.<anonymous> (ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview.kt:14)");
            }
            ActionCardSkeletonKt.ActionCardSkeletonImageRightPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
