package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: VerticalDividerPreviewDividersVerticalDividerPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$VerticalDividerPreviewDividersVerticalDividerPreviewKt {
    public static final ComposableSingletons$VerticalDividerPreviewDividersVerticalDividerPreviewKt INSTANCE = new ComposableSingletons$VerticalDividerPreviewDividersVerticalDividerPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$20175652 = ComposableLambdaKt.composableLambdaInstance(20175652, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$VerticalDividerPreviewDividersVerticalDividerPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_20175652$lambda$0;
            lambda_20175652$lambda$0 = ComposableSingletons$VerticalDividerPreviewDividersVerticalDividerPreviewKt.lambda_20175652$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_20175652$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$20175652$designSystem_playStoreRelease() {
        return lambda$20175652;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_20175652$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@653L24:VerticalDividerPreviewDividersVerticalDividerPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(20175652, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$VerticalDividerPreviewDividersVerticalDividerPreviewKt.lambda$20175652.<anonymous> (VerticalDividerPreviewDividersVerticalDividerPreview.kt:14)");
            }
            DividersKt.VerticalDividerPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
