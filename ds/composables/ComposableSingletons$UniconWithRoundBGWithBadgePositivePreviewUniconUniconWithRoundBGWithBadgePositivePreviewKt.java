package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreviewKt {
    public static final ComposableSingletons$UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreviewKt INSTANCE = new ComposableSingletons$UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreviewKt();

    /* renamed from: lambda$-596461980, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f426lambda$596461980 = ComposableLambdaKt.composableLambdaInstance(-596461980, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__596461980$lambda$0;
            lambda__596461980$lambda$0 = ComposableSingletons$UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreviewKt.lambda__596461980$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__596461980$lambda$0;
        }
    });

    /* renamed from: getLambda$-596461980$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m12000getLambda$596461980$designSystem_playStoreRelease() {
        return f426lambda$596461980;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__596461980$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@742L43:UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-596461980, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreviewKt.lambda$-596461980.<anonymous> (UniconWithRoundBGWithBadgePositivePreviewUniconUniconWithRoundBGWithBadgePositivePreview.kt:14)");
            }
            UniconKt.UniconWithRoundBGWithBadgePositivePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
