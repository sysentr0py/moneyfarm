package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StatusContentPreviewPortfoliodetailsStatusStatusContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreviewKt {
    public static final ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreviewKt INSTANCE = new ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$711582795 = ComposableLambdaKt.composableLambdaInstance(711582795, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_711582795$lambda$0;
            lambda_711582795$lambda$0 = ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreviewKt.lambda_711582795$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_711582795$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$711582795$app_playStoreRelease() {
        return lambda$711582795;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_711582795$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L22:StatusContentPreviewPortfoliodetailsStatusStatusContentPreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(711582795, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$StatusContentPreviewPortfoliodetailsStatusStatusContentPreviewKt.lambda$711582795.<anonymous> (StatusContentPreviewPortfoliodetailsStatusStatusContentPreview.kt:14)");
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
