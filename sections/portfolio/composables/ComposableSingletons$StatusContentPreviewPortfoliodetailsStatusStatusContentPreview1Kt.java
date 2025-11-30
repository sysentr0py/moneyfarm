package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1Kt {
    public static final ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1Kt INSTANCE = new ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1Kt();

    /* renamed from: lambda$-550284973, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f746lambda$550284973 = ComposableLambdaKt.composableLambdaInstance(-550284973, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__550284973$lambda$0;
            lambda__550284973$lambda$0 = ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1Kt.lambda__550284973$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__550284973$lambda$0;
        }
    });

    /* renamed from: getLambda$-550284973$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20296getLambda$550284973$app_playStoreRelease() {
        return f746lambda$550284973;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__550284973$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L22:StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-550284973, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1Kt.lambda$-550284973.<anonymous> (StatusContentPreviewPortfoliodetailsStatusStatusContentPreview1.kt:14)");
            }
            StatusContentKt.StatusContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
