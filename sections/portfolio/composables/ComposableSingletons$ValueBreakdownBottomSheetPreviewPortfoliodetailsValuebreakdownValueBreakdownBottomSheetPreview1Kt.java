package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1Kt {
    public static final ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1Kt INSTANCE = new ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$560483355 = ComposableLambdaKt.composableLambdaInstance(560483355, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_560483355$lambda$0;
            lambda_560483355$lambda$0 = ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1Kt.lambda_560483355$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_560483355$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$560483355$app_playStoreRelease() {
        return lambda$560483355;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_560483355$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@812L34:ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1.kt#ah8cpx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(560483355, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1Kt.lambda$560483355.<anonymous> (ValueBreakdownBottomSheetPreviewPortfoliodetailsValuebreakdownValueBreakdownBottomSheetPreview1.kt:15)");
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
