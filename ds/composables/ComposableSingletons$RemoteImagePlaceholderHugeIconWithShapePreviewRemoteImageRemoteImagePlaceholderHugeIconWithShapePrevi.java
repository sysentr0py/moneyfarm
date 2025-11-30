package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreviewKt {
    public static final ComposableSingletons$RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreviewKt INSTANCE = new ComposableSingletons$RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$968959350 = ComposableLambdaKt.composableLambdaInstance(968959350, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_968959350$lambda$0;
            lambda_968959350$lambda$0 = ComposableSingletons$RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreviewKt.lambda_968959350$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_968959350$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$968959350$designSystem_playStoreRelease() {
        return lambda$968959350;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_968959350$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@786L48:RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(968959350, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreviewKt.lambda$968959350.<anonymous> (RemoteImagePlaceholderHugeIconWithShapePreviewRemoteImageRemoteImagePlaceholderHugeIconWithShapePreview.kt:15)");
            }
            RemoteImageKt.RemoteImagePlaceholderHugeIconWithShapePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
