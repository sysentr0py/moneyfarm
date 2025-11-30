package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreviewKt {
    public static final ComposableSingletons$InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreviewKt INSTANCE = new ComposableSingletons$InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$138174372 = ComposableLambdaKt.composableLambdaInstance(138174372, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_138174372$lambda$0;
            lambda_138174372$lambda$0 = ComposableSingletons$InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreviewKt.lambda_138174372$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_138174372$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$138174372$designSystem_playStoreRelease() {
        return lambda$138174372;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_138174372$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@699L34:InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(138174372, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreviewKt.lambda$138174372.<anonymous> (InfoMediumCardbuttonCtapreviewInfoCardInfoMediumCardbuttonCtapreview.kt:14)");
            }
            InfoMediumCardKt.InfoMediumCard_buttonCta_preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
