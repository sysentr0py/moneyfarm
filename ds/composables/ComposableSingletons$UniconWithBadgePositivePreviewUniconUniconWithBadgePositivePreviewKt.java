package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreviewKt {
    public static final ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreviewKt INSTANCE = new ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreviewKt();

    /* renamed from: lambda$-1178760860, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f419lambda$1178760860 = ComposableLambdaKt.composableLambdaInstance(-1178760860, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1178760860$lambda$0;
            lambda__1178760860$lambda$0 = ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreviewKt.lambda__1178760860$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1178760860$lambda$0;
        }
    });

    /* renamed from: getLambda$-1178760860$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11989getLambda$1178760860$designSystem_playStoreRelease() {
        return f419lambda$1178760860;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1178760860$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@687L32:UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1178760860, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreviewKt.lambda$-1178760860.<anonymous> (UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview.kt:14)");
            }
            UniconKt.UniconWithBadgePositivePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
