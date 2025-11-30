package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1Kt {
    public static final ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1Kt INSTANCE = new ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1Kt();

    /* renamed from: lambda$-923858908, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f302lambda$923858908 = ComposableLambdaKt.composableLambdaInstance(-923858908, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__923858908$lambda$0;
            lambda__923858908$lambda$0 = ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1Kt.lambda__923858908$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__923858908$lambda$0;
        }
    });

    /* renamed from: getLambda$-923858908$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11775getLambda$923858908$designSystem_playStoreRelease() {
        return f302lambda$923858908;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__923858908$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@703L32:RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-923858908, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1Kt.lambda$-923858908.<anonymous> (RemoteImageWithoutShapePreviewRemoteImageRemoteImageWithoutShapePreview1.kt:14)");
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
