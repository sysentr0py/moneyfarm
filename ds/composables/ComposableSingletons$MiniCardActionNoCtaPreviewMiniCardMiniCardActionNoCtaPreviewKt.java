package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreviewKt {
    public static final ComposableSingletons$MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreviewKt INSTANCE = new ComposableSingletons$MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreviewKt();

    /* renamed from: lambda$-1332825724, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f272lambda$1332825724 = ComposableLambdaKt.composableLambdaInstance(-1332825724, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1332825724$lambda$0;
            lambda__1332825724$lambda$0 = ComposableSingletons$MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreviewKt.lambda__1332825724$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1332825724$lambda$0;
        }
    });

    /* renamed from: getLambda$-1332825724$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11725getLambda$1332825724$designSystem_playStoreRelease() {
        return f272lambda$1332825724;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1332825724$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@673L28:MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1332825724, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreviewKt.lambda$-1332825724.<anonymous> (MiniCardActionNoCtaPreviewMiniCardMiniCardActionNoCtaPreview.kt:14)");
            }
            MiniCardActionKt.MiniCardActionNoCtaPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
