package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreviewKt {
    public static final ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreviewKt INSTANCE = new ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2136475830 = ComposableLambdaKt.composableLambdaInstance(2136475830, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2136475830$lambda$0;
            lambda_2136475830$lambda$0 = ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreviewKt.lambda_2136475830$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2136475830$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2136475830$designSystem_playStoreRelease() {
        return lambda$2136475830;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2136475830$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@702L32:RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2136475830, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreviewKt.lambda$2136475830.<anonymous> (RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview.kt:14)");
            }
            RemoteImageKt.RemoteImageWithoutShapePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
