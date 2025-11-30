package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreviewKt {
    public static final ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreviewKt INSTANCE = new ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreviewKt();

    /* renamed from: lambda$-1610094133, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f747lambda$1610094133 = ComposableLambdaKt.composableLambdaInstance(-1610094133, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1610094133$lambda$0;
            lambda__1610094133$lambda$0 = ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreviewKt.lambda__1610094133$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1610094133$lambda$0;
        }
    });

    /* renamed from: getLambda$-1610094133$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20297getLambda$1610094133$app_playStoreRelease() {
        return f747lambda$1610094133;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1610094133$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@811L34:ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1610094133, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreviewKt.lambda$-1610094133.<anonymous> (ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview.kt:15)");
            }
            ValueBreakdownContentKt.ValueBreakdownBottomSheetPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
