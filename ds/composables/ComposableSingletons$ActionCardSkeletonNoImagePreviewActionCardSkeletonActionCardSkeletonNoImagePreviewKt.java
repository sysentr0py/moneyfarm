package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreviewKt {
    public static final ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreviewKt INSTANCE = new ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreviewKt();

    /* renamed from: lambda$-1669270268, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f128lambda$1669270268 = ComposableLambdaKt.composableLambdaInstance(-1669270268, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1669270268$lambda$0;
            lambda__1669270268$lambda$0 = ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreviewKt.lambda__1669270268$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1669270268$lambda$0;
        }
    });

    /* renamed from: getLambda$-1669270268$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11468getLambda$1669270268$designSystem_playStoreRelease() {
        return f128lambda$1669270268;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1669270268$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@733L34:ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1669270268, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreviewKt.lambda$-1669270268.<anonymous> (ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview.kt:14)");
            }
            ActionCardSkeletonKt.ActionCardSkeletonNoImagePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
