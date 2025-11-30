package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1Kt {
    public static final ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1Kt INSTANCE = new ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1Kt();

    /* renamed from: lambda$-1444883617, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f744lambda$1444883617 = ComposableLambdaKt.composableLambdaInstance(-1444883617, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1444883617$lambda$0;
            lambda__1444883617$lambda$0 = ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1Kt.lambda__1444883617$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1444883617$lambda$0;
        }
    });

    /* renamed from: getLambda$-1444883617$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20294getLambda$1444883617$app_playStoreRelease() {
        return f744lambda$1444883617;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1444883617$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@698L17:EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1444883617, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1Kt.lambda$-1444883617.<anonymous> (EsgScorePreviewPortfoliodetailsStatusEsgScorePreview1.kt:14)");
            }
            EsgScoreContentKt.EsgScorePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
