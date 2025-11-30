package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ResultScreenContentPreviewResultScreenContentResultScreenContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreviewKt {
    public static final ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreviewKt INSTANCE = new ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreviewKt();

    /* renamed from: lambda$-1463631360, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f305lambda$1463631360 = ComposableLambdaKt.composableLambdaInstance(-1463631360, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1463631360$lambda$0;
            lambda__1463631360$lambda$0 = ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreviewKt.lambda__1463631360$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1463631360$lambda$0;
        }
    });

    /* renamed from: getLambda$-1463631360$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11783getLambda$1463631360$designSystem_playStoreRelease() {
        return f305lambda$1463631360;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1463631360$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@706L28:ResultScreenContentPreviewResultScreenContentResultScreenContentPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463631360, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ResultScreenContentPreviewResultScreenContentResultScreenContentPreviewKt.lambda$-1463631360.<anonymous> (ResultScreenContentPreviewResultScreenContentResultScreenContentPreview.kt:14)");
            }
            ResultScreenContentKt.ResultScreenContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
