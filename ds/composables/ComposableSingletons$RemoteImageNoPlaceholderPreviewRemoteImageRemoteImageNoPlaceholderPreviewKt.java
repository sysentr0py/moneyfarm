package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreviewKt {
    public static final ComposableSingletons$RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreviewKt INSTANCE = new ComposableSingletons$RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreviewKt();

    /* renamed from: lambda$-223392930, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f297lambda$223392930 = ComposableLambdaKt.composableLambdaInstance(-223392930, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__223392930$lambda$0;
            lambda__223392930$lambda$0 = ComposableSingletons$RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreviewKt.lambda__223392930$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__223392930$lambda$0;
        }
    });

    /* renamed from: getLambda$-223392930$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11765getLambda$223392930$designSystem_playStoreRelease() {
        return f297lambda$223392930;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__223392930$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@707L33:RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-223392930, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreviewKt.lambda$-223392930.<anonymous> (RemoteImageNoPlaceholderPreviewRemoteImageRemoteImageNoPlaceholderPreview.kt:14)");
            }
            RemoteImageKt.RemoteImageNoPlaceholderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
