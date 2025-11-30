package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1Kt {
    public static final ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1Kt INSTANCE = new ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1Kt();

    /* renamed from: lambda$-1066997340, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f290lambda$1066997340 = ComposableLambdaKt.composableLambdaInstance(-1066997340, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1066997340$lambda$0;
            lambda__1066997340$lambda$0 = ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1Kt.lambda__1066997340$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1066997340$lambda$0;
        }
    });

    /* renamed from: getLambda$-1066997340$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11754getLambda$1066997340$designSystem_playStoreRelease() {
        return f290lambda$1066997340;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1066997340$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@661L26:RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1066997340, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1Kt.lambda$-1066997340.<anonymous> (RadioboxUncheckedPreviewTickersRadioboxUncheckedPreview1.kt:14)");
            }
            TickersKt.RadioboxUncheckedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
