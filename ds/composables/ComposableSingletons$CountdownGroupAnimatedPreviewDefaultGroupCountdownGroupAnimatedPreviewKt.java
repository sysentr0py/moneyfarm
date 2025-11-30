package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreviewKt {
    public static final ComposableSingletons$CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreviewKt INSTANCE = new ComposableSingletons$CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$827321188 = ComposableLambdaKt.composableLambdaInstance(827321188, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_827321188$lambda$0;
            lambda_827321188$lambda$0 = ComposableSingletons$CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreviewKt.lambda_827321188$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_827321188$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$827321188$designSystem_playStoreRelease() {
        return lambda$827321188;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_827321188$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@701L31:CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(827321188, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreviewKt.lambda$827321188.<anonymous> (CountdownGroupAnimatedPreviewDefaultGroupCountdownGroupAnimatedPreview.kt:14)");
            }
            CountdownKt.CountdownGroupAnimatedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
