package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1Kt {
    public static final ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1Kt INSTANCE = new ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1Kt();

    /* renamed from: lambda$-1281655772, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f298lambda$1281655772 = ComposableLambdaKt.composableLambdaInstance(-1281655772, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1281655772$lambda$0;
            lambda__1281655772$lambda$0 = ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1Kt.lambda__1281655772$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1281655772$lambda$0;
        }
    });

    /* renamed from: getLambda$-1281655772$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11766getLambda$1281655772$designSystem_playStoreRelease() {
        return f298lambda$1281655772;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1281655772$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@743L40:RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1281655772, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1Kt.lambda$-1281655772.<anonymous> (RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview1.kt:14)");
            }
            RemoteImageKt.RemoteImagePlaceholderWithShapePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
