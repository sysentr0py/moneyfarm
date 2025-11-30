package com.moneyfarm.sections.discoverisa;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1Kt {
    public static final ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1Kt INSTANCE = new ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1Kt();

    /* renamed from: lambda$-1783156451, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f512lambda$1783156451 = ComposableLambdaKt.composableLambdaInstance(-1783156451, false, new Function2() { // from class: com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1783156451$lambda$0;
            lambda__1783156451$lambda$0 = ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1Kt.lambda__1783156451$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1783156451$lambda$0;
        }
    });

    /* renamed from: getLambda$-1783156451$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18714getLambda$1783156451$app_playStoreRelease() {
        return f512lambda$1783156451;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1783156451$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@715L32:DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1.kt#w8ladp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1783156451, i, -1, "com.moneyfarm.sections.discoverisa.ComposableSingletons$DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1Kt.lambda$-1783156451.<anonymous> (DiscoverIsaWithoutAlertPreviewDiscoverIsaDiscoverIsaWithoutAlertPreview1.kt:14)");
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
