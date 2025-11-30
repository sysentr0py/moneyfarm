package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1Kt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1Kt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1Kt();

    /* renamed from: lambda$-507381670, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f430lambda$507381670 = ComposableLambdaKt.composableLambdaInstance(-507381670, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__507381670$lambda$0;
            lambda__507381670$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1Kt.lambda__507381670$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__507381670$lambda$0;
        }
    });

    /* renamed from: getLambda$-507381670$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12005getLambda$507381670$designSystem_playStoreRelease() {
        return f430lambda$507381670;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__507381670$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L39:UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-507381670, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1Kt.lambda$-507381670.<anonymous> (UniconWithRoundBGWithBadgeZeroPreviewUniconUniconWithRoundBGWithBadgeZeroPreview1.kt:14)");
            }
            UniconKt.UniconWithRoundBGWithBadgeZeroPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
