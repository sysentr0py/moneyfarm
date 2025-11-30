package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreviewKt {
    public static final ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreviewKt INSTANCE = new ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$994069330 = ComposableLambdaKt.composableLambdaInstance(994069330, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_994069330$lambda$0;
            lambda_994069330$lambda$0 = ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreviewKt.lambda_994069330$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_994069330$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$994069330$designSystem_playStoreRelease() {
        return lambda$994069330;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_994069330$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@690L32:MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(994069330, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreviewKt.lambda$994069330.<anonymous> (MessageNoIconNoTextReadPreviewMessageMessageNoIconNoTextReadPreview.kt:14)");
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
