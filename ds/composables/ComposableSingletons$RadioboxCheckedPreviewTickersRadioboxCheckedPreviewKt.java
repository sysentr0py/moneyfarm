package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RadioboxCheckedPreviewTickersRadioboxCheckedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RadioboxCheckedPreviewTickersRadioboxCheckedPreviewKt {
    public static final ComposableSingletons$RadioboxCheckedPreviewTickersRadioboxCheckedPreviewKt INSTANCE = new ComposableSingletons$RadioboxCheckedPreviewTickersRadioboxCheckedPreviewKt();

    /* renamed from: lambda$-1241651826, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f289lambda$1241651826 = ComposableLambdaKt.composableLambdaInstance(-1241651826, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RadioboxCheckedPreviewTickersRadioboxCheckedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1241651826$lambda$0;
            lambda__1241651826$lambda$0 = ComposableSingletons$RadioboxCheckedPreviewTickersRadioboxCheckedPreviewKt.lambda__1241651826$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1241651826$lambda$0;
        }
    });

    /* renamed from: getLambda$-1241651826$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11753getLambda$1241651826$designSystem_playStoreRelease() {
        return f289lambda$1241651826;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1241651826$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@650L24:RadioboxCheckedPreviewTickersRadioboxCheckedPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1241651826, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RadioboxCheckedPreviewTickersRadioboxCheckedPreviewKt.lambda$-1241651826.<anonymous> (RadioboxCheckedPreviewTickersRadioboxCheckedPreview.kt:14)");
            }
            TickersKt.RadioboxCheckedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
