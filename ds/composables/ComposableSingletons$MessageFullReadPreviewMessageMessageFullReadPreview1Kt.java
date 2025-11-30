package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageFullReadPreviewMessageMessageFullReadPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreview1Kt {
    public static final ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreview1Kt INSTANCE = new ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreview1Kt();

    /* renamed from: lambda$-1494163740, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f234lambda$1494163740 = ComposableLambdaKt.composableLambdaInstance(-1494163740, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1494163740$lambda$0;
            lambda__1494163740$lambda$0 = ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreview1Kt.lambda__1494163740$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1494163740$lambda$0;
        }
    });

    /* renamed from: getLambda$-1494163740$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11657getLambda$1494163740$designSystem_playStoreRelease() {
        return f234lambda$1494163740;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1494163740$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@651L24:MessageFullReadPreviewMessageMessageFullReadPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1494163740, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageFullReadPreviewMessageMessageFullReadPreview1Kt.lambda$-1494163740.<anonymous> (MessageFullReadPreviewMessageMessageFullReadPreview1.kt:14)");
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
