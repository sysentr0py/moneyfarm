package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreviewKt {
    public static final ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreviewKt INSTANCE = new ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$43114498 = ComposableLambdaKt.composableLambdaInstance(43114498, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_43114498$lambda$0;
            lambda_43114498$lambda$0 = ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreviewKt.lambda_43114498$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_43114498$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$43114498$designSystem_playStoreRelease() {
        return lambda$43114498;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_43114498$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@687L29:RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(43114498, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreviewKt.lambda$43114498.<anonymous> (RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview.kt:14)");
            }
            RemoteImageKt.RemoteImageWithShapePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
