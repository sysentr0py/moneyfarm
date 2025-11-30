package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: HorizontalDividerPreviewDividersHorizontalDividerPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$HorizontalDividerPreviewDividersHorizontalDividerPreview1Kt {
    public static final ComposableSingletons$HorizontalDividerPreviewDividersHorizontalDividerPreview1Kt INSTANCE = new ComposableSingletons$HorizontalDividerPreviewDividersHorizontalDividerPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1950360126 = ComposableLambdaKt.composableLambdaInstance(1950360126, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$HorizontalDividerPreviewDividersHorizontalDividerPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1950360126$lambda$0;
            lambda_1950360126$lambda$0 = ComposableSingletons$HorizontalDividerPreviewDividersHorizontalDividerPreview1Kt.lambda_1950360126$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1950360126$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1950360126$designSystem_playStoreRelease() {
        return lambda$1950360126;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1950360126$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@664L26:HorizontalDividerPreviewDividersHorizontalDividerPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1950360126, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$HorizontalDividerPreviewDividersHorizontalDividerPreview1Kt.lambda$1950360126.<anonymous> (HorizontalDividerPreviewDividersHorizontalDividerPreview1.kt:14)");
            }
            DividersKt.HorizontalDividerPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
