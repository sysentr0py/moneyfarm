package com.moneyfarm.sections.discoverisa;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreviewKt {
    public static final ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreviewKt INSTANCE = new ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1467718667 = ComposableLambdaKt.composableLambdaInstance(1467718667, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1467718667$lambda$0;
            lambda_1467718667$lambda$0 = ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreviewKt.lambda_1467718667$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1467718667$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1467718667$app_playStoreRelease() {
        return lambda$1467718667;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1467718667$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@714L32:DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview.kt#w8ladp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1467718667, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreviewKt.lambda$1467718667.<anonymous> (DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview.kt:14)");
            }
            DiscoverIsaKt.DiscoverIsaWithoutAlertPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
