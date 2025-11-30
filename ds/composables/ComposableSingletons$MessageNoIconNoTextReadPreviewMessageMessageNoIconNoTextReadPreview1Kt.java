package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1Kt {
    public static final ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1Kt INSTANCE = new ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$742211300 = ComposableLambdaKt.composableLambdaInstance(742211300, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_742211300$lambda$0;
            lambda_742211300$lambda$0 = ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1Kt.lambda_742211300$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_742211300$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$742211300$designSystem_playStoreRelease() {
        return lambda$742211300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_742211300$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@691L32:MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(742211300, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1Kt.lambda$742211300.<anonymous> (MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview1.kt:14)");
            }
            MessageKt.MessageNoIconNoTextReadPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
