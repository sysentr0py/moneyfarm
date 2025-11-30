package com.moneyfarm.sections.discoverisa;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1Kt {
    public static final ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1Kt INSTANCE = new ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1000645533 = ComposableLambdaKt.composableLambdaInstance(1000645533, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1000645533$lambda$0;
            lambda_1000645533$lambda$0 = ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1Kt.lambda_1000645533$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1000645533$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1000645533$app_playStoreRelease() {
        return lambda$1000645533;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1000645533$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@700L29:DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1.kt#w8ladp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1000645533, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1Kt.lambda$1000645533.<anonymous> (DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview1.kt:14)");
            }
            DiscoverIsaKt.DiscoverIsaWithAlertPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
