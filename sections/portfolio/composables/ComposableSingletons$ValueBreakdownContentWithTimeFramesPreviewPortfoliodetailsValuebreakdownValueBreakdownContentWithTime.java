package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreviewKt {
    public static final ComposableSingletons$ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreviewKt INSTANCE = new ComposableSingletons$ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1614039755 = ComposableLambdaKt.composableLambdaInstance(1614039755, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1614039755$lambda$0;
            lambda_1614039755$lambda$0 = ComposableSingletons$ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreviewKt.lambda_1614039755$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1614039755$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1614039755$app_playStoreRelease() {
        return lambda$1614039755;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1614039755$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@861L44:ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1614039755, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreviewKt.lambda$1614039755.<anonymous> (ValueBreakdownContentWithTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesPreview.kt:15)");
            }
            ValueBreakdownContentKt.ValueBreakdownContentWithTimeFramesPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

    }
}
