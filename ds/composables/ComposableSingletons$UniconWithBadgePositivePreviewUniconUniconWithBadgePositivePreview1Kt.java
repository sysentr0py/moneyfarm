package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1Kt {
    public static final ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1Kt INSTANCE = new ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1Kt();

    /* renamed from: lambda$-1397090702, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f418lambda$1397090702 = ComposableLambdaKt.composableLambdaInstance(-1397090702, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1397090702$lambda$0;
            lambda__1397090702$lambda$0 = ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1Kt.lambda__1397090702$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1397090702$lambda$0;
        }
    });

    /* renamed from: getLambda$-1397090702$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11988getLambda$1397090702$designSystem_playStoreRelease() {
        return f418lambda$1397090702;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1397090702$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@688L32:UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1397090702, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1Kt.lambda$-1397090702.<anonymous> (UniconWithBadgePositivePreviewUniconUniconWithBadgePositivePreview1.kt:14)");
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
