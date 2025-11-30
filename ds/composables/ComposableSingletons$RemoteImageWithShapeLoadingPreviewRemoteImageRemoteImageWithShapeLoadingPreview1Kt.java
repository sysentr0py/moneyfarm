package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1Kt {
    public static final ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1Kt INSTANCE = new ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1017783332 = ComposableLambdaKt.composableLambdaInstance(1017783332, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1017783332$lambda$0;
            lambda_1017783332$lambda$0 = ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1Kt.lambda_1017783332$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1017783332$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1017783332$designSystem_playStoreRelease() {
        return lambda$1017783332;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1017783332$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L36:RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1017783332, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1Kt.lambda$1017783332.<anonymous> (RemoteImageWithShapeLoadingPreviewRemoteImageRemoteImageWithShapeLoadingPreview1.kt:14)");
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
