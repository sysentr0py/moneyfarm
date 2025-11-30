package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1Kt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1Kt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1Kt();

    /* renamed from: lambda$-314095402, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f428lambda$314095402 = ComposableLambdaKt.composableLambdaInstance(-314095402, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__314095402$lambda$0;
            lambda__314095402$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1Kt.lambda__314095402$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__314095402$lambda$0;
        }
    });

    /* renamed from: getLambda$-314095402$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12003getLambda$314095402$designSystem_playStoreRelease() {
        return f428lambda$314095402;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__314095402$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@762L46:UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-314095402, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1Kt.lambda$-314095402.<anonymous> (UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview1.kt:15)");
            }
            UniconKt.UniconWithRoundBGWithBadgeTooPositivePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
