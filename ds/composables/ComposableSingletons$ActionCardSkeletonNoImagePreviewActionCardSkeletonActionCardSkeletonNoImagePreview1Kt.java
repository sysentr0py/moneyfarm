package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1Kt {
    public static final ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1Kt INSTANCE = new ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1Kt();

    /* renamed from: lambda$-213605208, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f127lambda$213605208 = ComposableLambdaKt.composableLambdaInstance(-213605208, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__213605208$lambda$0;
            lambda__213605208$lambda$0 = ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1Kt.lambda__213605208$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__213605208$lambda$0;
        }
    });

    /* renamed from: getLambda$-213605208$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11467getLambda$213605208$designSystem_playStoreRelease() {
        return f127lambda$213605208;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__213605208$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@734L34:ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-213605208, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1Kt.lambda$-213605208.<anonymous> (ActionCardSkeletonNoImagePreviewActionCardSkeletonActionCardSkeletonNoImagePreview1.kt:14)");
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
