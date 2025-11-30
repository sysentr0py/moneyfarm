package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreviewKt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreviewKt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreviewKt();

    /* renamed from: lambda$-1509630364, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f427lambda$1509630364 = ComposableLambdaKt.composableLambdaInstance(-1509630364, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1509630364$lambda$0;
            lambda__1509630364$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreviewKt.lambda__1509630364$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1509630364$lambda$0;
        }
    });

    /* renamed from: getLambda$-1509630364$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12001getLambda$1509630364$designSystem_playStoreRelease() {
        return f427lambda$1509630364;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1509630364$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@702L35:UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1509630364, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreviewKt.lambda$-1509630364.<anonymous> (UniconWithRoundBGWithBadgePreviewUniconUniconWithRoundBGWithBadgePreview.kt:14)");
            }
            UniconKt.UniconWithRoundBGWithBadgePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
