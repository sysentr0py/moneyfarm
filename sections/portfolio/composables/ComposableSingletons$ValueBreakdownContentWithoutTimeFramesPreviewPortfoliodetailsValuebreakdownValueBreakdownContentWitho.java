package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreviewKt {
    public static final ComposableSingletons$ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreviewKt INSTANCE = new ComposableSingletons$ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreviewKt();

    /* renamed from: lambda$-392951029, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f752lambda$392951029 = ComposableLambdaKt.composableLambdaInstance(-392951029, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__392951029$lambda$0;
            lambda__392951029$lambda$0 = ComposableSingletons$ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreviewKt.lambda__392951029$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__392951029$lambda$0;
        }
    });

    /* renamed from: getLambda$-392951029$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20304getLambda$392951029$app_playStoreRelease() {
        return f752lambda$392951029;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__392951029$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@876L47:ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-392951029, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreviewKt.lambda$-392951029.<anonymous> (ValueBreakdownContentWithoutTimeFramesPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithoutTimeFramesPreview.kt:15)");
            }
            ValueBreakdownContentKt.ValueBreakdownContentWithoutTimeFramesPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
