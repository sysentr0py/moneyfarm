package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreviewKt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreviewKt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreviewKt();

    /* renamed from: lambda$-933845404, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f425lambda$933845404 = ComposableLambdaKt.composableLambdaInstance(-933845404, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__933845404$lambda$0;
            lambda__933845404$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreviewKt.lambda__933845404$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__933845404$lambda$0;
        }
    });

    /* renamed from: getLambda$-933845404$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11999getLambda$933845404$designSystem_playStoreRelease() {
        return f425lambda$933845404;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__933845404$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@742L43:UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-933845404, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreviewKt.lambda$-933845404.<anonymous> (UniconWithRoundBGWithBadgeNegativePreviewUniconUniconWithRoundBGWithBadgeNegativePreview.kt:14)");
            }
            UniconKt.UniconWithRoundBGWithBadgeNegativePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
