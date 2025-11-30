package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoTextReadPreviewMessageMessageNoTextReadPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreviewKt {
    public static final ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreviewKt INSTANCE = new ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1619210066 = ComposableLambdaKt.composableLambdaInstance(1619210066, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1619210066$lambda$0;
            lambda_1619210066$lambda$0 = ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreviewKt.lambda_1619210066$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1619210066$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1619210066$designSystem_playStoreRelease() {
        return lambda$1619210066;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1619210066$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@660L26:MessageNoTextReadPreviewMessageMessageNoTextReadPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1619210066, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoTextReadPreviewMessageMessageNoTextReadPreviewKt.lambda$1619210066.<anonymous> (MessageNoTextReadPreviewMessageMessageNoTextReadPreview.kt:14)");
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
