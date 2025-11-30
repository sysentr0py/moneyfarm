package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreviewKt {
    public static final ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreviewKt INSTANCE = new ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1200596566 = ComposableLambdaKt.composableLambdaInstance(1200596566, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1200596566$lambda$0;
            lambda_1200596566$lambda$0 = ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreviewKt.lambda_1200596566$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1200596566$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1200596566$designSystem_playStoreRelease() {
        return lambda$1200596566;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1200596566$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@705L35:MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1200596566, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreviewKt.lambda$1200596566.<anonymous> (MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview.kt:14)");
            }
            MessageKt.MessageNoIconNoTextDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
