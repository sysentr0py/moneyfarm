package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreviewKt {
    public static final ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreviewKt INSTANCE = new ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$882797134 = ComposableLambdaKt.composableLambdaInstance(882797134, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_882797134$lambda$0;
            lambda_882797134$lambda$0 = ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreviewKt.lambda_882797134$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_882797134$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$882797134$designSystem_playStoreRelease() {
        return lambda$882797134;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_882797134$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@660L26:RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(882797134, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreviewKt.lambda$882797134.<anonymous> (RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview.kt:14)");
            }
            TickersKt.RadioboxUncheckedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
