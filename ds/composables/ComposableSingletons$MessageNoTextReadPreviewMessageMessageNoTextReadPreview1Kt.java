package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoTextReadPreviewMessageMessageNoTextReadPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreview1Kt {
    public static final ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreview1Kt INSTANCE = new ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$17144292 = ComposableLambdaKt.composableLambdaInstance(17144292, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_17144292$lambda$0;
            lambda_17144292$lambda$0 = ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreview1Kt.lambda_17144292$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_17144292$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$17144292$designSystem_playStoreRelease() {
        return lambda$17144292;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_17144292$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@661L26:MessageNoTextReadPreviewMessageMessageNoTextReadPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(17144292, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreview1Kt.lambda$17144292.<anonymous> (MessageNoTextReadPreviewMessageMessageNoTextReadPreview1.kt:14)");
            }
            MessageKt.MessageNoTextReadPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
