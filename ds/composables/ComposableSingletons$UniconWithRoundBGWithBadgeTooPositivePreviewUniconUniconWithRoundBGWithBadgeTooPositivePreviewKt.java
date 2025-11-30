package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreviewKt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreviewKt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreviewKt();

    /* renamed from: lambda$-129613020, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f429lambda$129613020 = ComposableLambdaKt.composableLambdaInstance(-129613020, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__129613020$lambda$0;
            lambda__129613020$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreviewKt.lambda__129613020$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__129613020$lambda$0;
        }
    });

    /* renamed from: getLambda$-129613020$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12004getLambda$129613020$designSystem_playStoreRelease() {
        return f429lambda$129613020;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__129613020$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@761L46:UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-129613020, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreviewKt.lambda$-129613020.<anonymous> (UniconWithRoundBGWithBadgeTooPositivePreviewUniconUniconWithRoundBGWithBadgeTooPositivePreview.kt:15)");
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
