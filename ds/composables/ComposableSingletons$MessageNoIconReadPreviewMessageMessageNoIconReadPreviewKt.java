package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoIconReadPreviewMessageMessageNoIconReadPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoIconReadPreviewMessageMessageNoIconReadPreviewKt {
    public static final ComposableSingletons$MessageNoIconReadPreviewMessageMessageNoIconReadPreviewKt INSTANCE = new ComposableSingletons$MessageNoIconReadPreviewMessageMessageNoIconReadPreviewKt();

    /* renamed from: lambda$-1931068334, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f236lambda$1931068334 = ComposableLambdaKt.composableLambdaInstance(-1931068334, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconReadPreviewMessageMessageNoIconReadPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1931068334$lambda$0;
            lambda__1931068334$lambda$0 = ComposableSingletons$MessageNoIconReadPreviewMessageMessageNoIconReadPreviewKt.lambda__1931068334$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1931068334$lambda$0;
        }
    });

    /* renamed from: getLambda$-1931068334$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11662getLambda$1931068334$designSystem_playStoreRelease() {
        return f236lambda$1931068334;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1931068334$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@660L26:MessageNoIconReadPreviewMessageMessageNoIconReadPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1931068334, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconReadPreviewMessageMessageNoIconReadPreviewKt.lambda$-1931068334.<anonymous> (MessageNoIconReadPreviewMessageMessageNoIconReadPreview.kt:14)");
            }
            MessageKt.MessageNoIconReadPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
