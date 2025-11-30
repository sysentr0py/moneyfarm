package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageFullReadPreviewMessageMessageFullReadPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreviewKt {
    public static final ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreviewKt INSTANCE = new ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$376125458 = ComposableLambdaKt.composableLambdaInstance(376125458, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_376125458$lambda$0;
            lambda_376125458$lambda$0 = ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreviewKt.lambda_376125458$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_376125458$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$376125458$designSystem_playStoreRelease() {
        return lambda$376125458;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_376125458$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@650L24:MessageFullReadPreviewMessageMessageFullReadPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(376125458, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreviewKt.lambda$376125458.<anonymous> (MessageFullReadPreviewMessageMessageFullReadPreview.kt:14)");
            }
            MessageKt.MessageFullReadPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
