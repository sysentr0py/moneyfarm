package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreviewKt {
    public static final ComposableSingletons$MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreviewKt INSTANCE = new ComposableSingletons$MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreviewKt();

    /* renamed from: lambda$-1645770492, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f273lambda$1645770492 = ComposableLambdaKt.composableLambdaInstance(-1645770492, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1645770492$lambda$0;
            lambda__1645770492$lambda$0 = ComposableSingletons$MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreviewKt.lambda__1645770492$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1645770492$lambda$0;
        }
    });

    /* renamed from: getLambda$-1645770492$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11727getLambda$1645770492$designSystem_playStoreRelease() {
        return f273lambda$1645770492;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1645770492$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@673L28:MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1645770492, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreviewKt.lambda$-1645770492.<anonymous> (MiniCardActionNoTagPreviewMiniCardMiniCardActionNoTagPreview.kt:14)");
            }
            MiniCardActionKt.MiniCardActionNoTagPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
