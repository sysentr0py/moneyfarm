package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreviewKt {
    public static final ComposableSingletons$InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreviewKt INSTANCE = new ComposableSingletons$InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1048218404 = ComposableLambdaKt.composableLambdaInstance(1048218404, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1048218404$lambda$0;
            lambda_1048218404$lambda$0 = ComposableSingletons$InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreviewKt.lambda_1048218404$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1048218404$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1048218404$designSystem_playStoreRelease() {
        return lambda$1048218404;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1048218404$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L33:InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048218404, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreviewKt.lambda$1048218404.<anonymous> (InstrumentHeaderSkeletonPreviewInstrumentHeaderInstrumentHeaderSkeletonPreview.kt:14)");
            }
            InstrumentHeaderKt.InstrumentHeaderSkeletonPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
