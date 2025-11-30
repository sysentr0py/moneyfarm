package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreviewKt {
    public static final ComposableSingletons$ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreviewKt INSTANCE = new ComposableSingletons$ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$567588996 = ComposableLambdaKt.composableLambdaInstance(567588996, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_567588996$lambda$0;
            lambda_567588996$lambda$0 = ComposableSingletons$ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreviewKt.lambda_567588996$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_567588996$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$567588996$designSystem_playStoreRelease() {
        return lambda$567588996;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_567588996$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@743L36:ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(567588996, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreviewKt.lambda$567588996.<anonymous> (ActionCardSkeletonImageLeftPreviewActionCardSkeletonActionCardSkeletonImageLeftPreview.kt:14)");
            }
            ActionCardSkeletonKt.ActionCardSkeletonImageLeftPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
