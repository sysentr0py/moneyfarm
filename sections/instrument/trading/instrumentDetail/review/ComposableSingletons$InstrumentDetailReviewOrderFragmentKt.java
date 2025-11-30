package com.moneyfarm.sections.instrument.trading.instrumentDetail.review;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentDetailReviewOrderFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailReviewOrderFragmentKt {
    public static final ComposableSingletons$InstrumentDetailReviewOrderFragmentKt INSTANCE = new ComposableSingletons$InstrumentDetailReviewOrderFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$1380637583 = ComposableLambdaKt.composableLambdaInstance(1380637583, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.review.ComposableSingletons$InstrumentDetailReviewOrderFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1380637583$lambda$0;
            lambda_1380637583$lambda$0 = ComposableSingletons$InstrumentDetailReviewOrderFragmentKt.lambda_1380637583$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1380637583$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1380637583$app_playStoreRelease() {
        return lambda$1380637583;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1380637583$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C209@9939L15:InstrumentDetailReviewOrderFragment.kt#rgk8xh");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380637583, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.review.ComposableSingletons$InstrumentDetailReviewOrderFragmentKt.lambda$1380637583.<anonymous> (InstrumentDetailReviewOrderFragment.kt:209)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
