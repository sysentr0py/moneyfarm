package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreviewKt {
    public static final ComposableSingletons$ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreviewKt INSTANCE = new ComposableSingletons$ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1809582731 = ComposableLambdaKt.composableLambdaInstance(1809582731, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1809582731$lambda$0;
            lambda_1809582731$lambda$0 = ComposableSingletons$ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreviewKt.lambda_1809582731$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1809582731$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1809582731$app_playStoreRelease() {
        return lambda$1809582731;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1809582731$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@926L57:ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1809582731, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreviewKt.lambda$1809582731.<anonymous> (ValueBreakdownContentWithoutTimeFramesWithFooterPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesWithFooterPreview.kt:15)");
            }
            ValueBreakdownContentKt.ValueBreakdownContentWithoutTimeFramesWithFooterPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
