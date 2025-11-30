package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreviewKt {
    public static final ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreviewKt INSTANCE = new ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1708634146 = ComposableLambdaKt.composableLambdaInstance(1708634146, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1708634146$lambda$0;
            lambda_1708634146$lambda$0 = ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreviewKt.lambda_1708634146$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1708634146$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1708634146$designSystem_playStoreRelease() {
        return lambda$1708634146;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1708634146$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@737L39:RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1708634146, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreviewKt.lambda$1708634146.<anonymous> (RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview.kt:14)");
            }
            RemoteImageKt.RemoteImageWithoutShapeLoadingPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
