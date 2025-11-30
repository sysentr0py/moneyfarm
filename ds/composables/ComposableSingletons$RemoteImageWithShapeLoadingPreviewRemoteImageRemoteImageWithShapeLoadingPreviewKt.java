package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreviewKt {
    public static final ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreviewKt INSTANCE = new ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$295452342 = ComposableLambdaKt.composableLambdaInstance(295452342, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_295452342$lambda$0;
            lambda_295452342$lambda$0 = ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreviewKt.lambda_295452342$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_295452342$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$295452342$designSystem_playStoreRelease() {
        return lambda$295452342;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_295452342$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L36:RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295452342, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreviewKt.lambda$295452342.<anonymous> (RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview.kt:14)");
            }
            RemoteImageKt.RemoteImageWithShapeLoadingPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
