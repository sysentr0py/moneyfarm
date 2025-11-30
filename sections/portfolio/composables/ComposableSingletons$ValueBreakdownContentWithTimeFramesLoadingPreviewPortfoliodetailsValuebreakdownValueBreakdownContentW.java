package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreviewKt {
    public static final ComposableSingletons$ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreviewKt INSTANCE = new ComposableSingletons$ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreviewKt();

    /* renamed from: lambda$-1876130293, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f750lambda$1876130293 = ComposableLambdaKt.composableLambdaInstance(-1876130293, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1876130293$lambda$0;
            lambda__1876130293$lambda$0 = ComposableSingletons$ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreviewKt.lambda__1876130293$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1876130293$lambda$0;
        }
    });

    /* renamed from: getLambda$-1876130293$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20301getLambda$1876130293$app_playStoreRelease() {
        return f750lambda$1876130293;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1876130293$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@896L51:ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1876130293, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreviewKt.lambda$-1876130293.<anonymous> (ValueBreakdownContentWithTimeFramesLoadingPreviewPortfoliodetailsValuebreakdownValueBreakdownContentWithTimeFramesLoadingPreview.kt:15)");
            }
            ValueBreakdownContentKt.ValueBreakdownContentWithTimeFramesLoadingPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
