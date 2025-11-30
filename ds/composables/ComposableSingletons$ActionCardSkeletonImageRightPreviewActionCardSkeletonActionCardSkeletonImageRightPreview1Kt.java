package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1Kt {
    public static final ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1Kt INSTANCE = new ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1Kt();

    /* renamed from: lambda$-1374623208, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f124lambda$1374623208 = ComposableLambdaKt.composableLambdaInstance(-1374623208, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1374623208$lambda$0;
            lambda__1374623208$lambda$0 = ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1Kt.lambda__1374623208$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1374623208$lambda$0;
        }
    });

    /* renamed from: getLambda$-1374623208$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11462getLambda$1374623208$designSystem_playStoreRelease() {
        return f124lambda$1374623208;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1374623208$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@753L37:ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1374623208, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1Kt.lambda$-1374623208.<anonymous> (ActionCardSkeletonImageRightPreviewActionCardSkeletonActionCardSkeletonImageRightPreview1.kt:15)");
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
