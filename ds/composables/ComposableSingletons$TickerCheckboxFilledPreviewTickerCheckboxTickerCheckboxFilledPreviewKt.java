package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreviewKt {
    public static final ComposableSingletons$TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreviewKt INSTANCE = new ComposableSingletons$TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1654129284 = ComposableLambdaKt.composableLambdaInstance(1654129284, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1654129284$lambda$0;
            lambda_1654129284$lambda$0 = ComposableSingletons$TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreviewKt.lambda_1654129284$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1654129284$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1654129284$designSystem_playStoreRelease() {
        return lambda$1654129284;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1654129284$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@696L29:TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1654129284, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreviewKt.lambda$1654129284.<anonymous> (TickerCheckboxFilledPreviewTickerCheckboxTickerCheckboxFilledPreview.kt:14)");
            }
            TickerCheckboxKt.TickerCheckboxFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
