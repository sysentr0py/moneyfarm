package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1Kt {
    public static final ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1Kt INSTANCE = new ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1Kt();

    /* renamed from: lambda$-1549901832, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f367lambda$1549901832 = ComposableLambdaKt.composableLambdaInstance(-1549901832, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1549901832$lambda$0;
            lambda__1549901832$lambda$0 = ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1Kt.lambda__1549901832$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1549901832$lambda$0;
        }
    });

    /* renamed from: getLambda$-1549901832$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11902getLambda$1549901832$designSystem_playStoreRelease() {
        return f367lambda$1549901832;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1549901832$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@692L28:TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1549901832, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1Kt.lambda$-1549901832.<anonymous> (TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview1.kt:14)");
            }
            TickerCheckboxKt.TickerCheckboxEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
