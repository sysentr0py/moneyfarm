package com.moneyfarm.sections.discoverisa;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreviewKt {
    public static final ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreviewKt INSTANCE = new ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2072067715 = ComposableLambdaKt.composableLambdaInstance(2072067715, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2072067715$lambda$0;
            lambda_2072067715$lambda$0 = ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreviewKt.lambda_2072067715$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2072067715$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2072067715$app_playStoreRelease() {
        return lambda$2072067715;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2072067715$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@699L29:DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview.kt#w8ladp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2072067715, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreviewKt.lambda$2072067715.<anonymous> (DiscoverIsaWithAlertPreviewDiscoverIsaDiscoverIsaWithAlertPreview.kt:14)");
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
