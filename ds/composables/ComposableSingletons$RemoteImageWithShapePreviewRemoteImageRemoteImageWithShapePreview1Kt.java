package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1Kt {
    public static final ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1Kt INSTANCE = new ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1Kt();

    /* renamed from: lambda$-146200476, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f300lambda$146200476 = ComposableLambdaKt.composableLambdaInstance(-146200476, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__146200476$lambda$0;
            lambda__146200476$lambda$0 = ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1Kt.lambda__146200476$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__146200476$lambda$0;
        }
    });

    /* renamed from: getLambda$-146200476$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11771getLambda$146200476$designSystem_playStoreRelease() {
        return f300lambda$146200476;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__146200476$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@688L29:RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-146200476, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1Kt.lambda$-146200476.<anonymous> (RemoteImageWithShapePreviewRemoteImageRemoteImageWithShapePreview1.kt:14)");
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
