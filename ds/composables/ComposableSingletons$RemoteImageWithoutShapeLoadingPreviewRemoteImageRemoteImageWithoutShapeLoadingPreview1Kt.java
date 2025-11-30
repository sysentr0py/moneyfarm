package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1Kt {
    public static final ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1Kt INSTANCE = new ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1Kt();

    /* renamed from: lambda$-508033692, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f301lambda$508033692 = ComposableLambdaKt.composableLambdaInstance(-508033692, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__508033692$lambda$0;
            lambda__508033692$lambda$0 = ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1Kt.lambda__508033692$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__508033692$lambda$0;
        }
    });

    /* renamed from: getLambda$-508033692$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11774getLambda$508033692$designSystem_playStoreRelease() {
        return f301lambda$508033692;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__508033692$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@738L39:RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-508033692, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1Kt.lambda$-508033692.<anonymous> (RemoteImageWithoutShapeLoadingPreviewRemoteImageRemoteImageWithoutShapeLoadingPreview1.kt:14)");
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
