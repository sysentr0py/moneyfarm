package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreviewKt {
    public static final ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreviewKt INSTANCE = new ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreviewKt();

    /* renamed from: lambda$-34381706, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f299lambda$34381706 = ComposableLambdaKt.composableLambdaInstance(-34381706, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__34381706$lambda$0;
            lambda__34381706$lambda$0 = ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreviewKt.lambda__34381706$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__34381706$lambda$0;
        }
    });

    /* renamed from: getLambda$-34381706$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11768getLambda$34381706$designSystem_playStoreRelease() {
        return f299lambda$34381706;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__34381706$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@742L40:RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-34381706, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreviewKt.lambda$-34381706.<anonymous> (RemoteImagePlaceholderWithShapePreviewRemoteImageRemoteImagePlaceholderWithShapePreview.kt:14)");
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
