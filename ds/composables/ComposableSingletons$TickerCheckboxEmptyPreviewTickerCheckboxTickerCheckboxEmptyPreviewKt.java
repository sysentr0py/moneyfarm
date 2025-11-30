package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreviewKt {
    public static final ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreviewKt INSTANCE = new ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreviewKt();

    /* renamed from: lambda$-484806140, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f368lambda$484806140 = ComposableLambdaKt.composableLambdaInstance(-484806140, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__484806140$lambda$0;
            lambda__484806140$lambda$0 = ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreviewKt.lambda__484806140$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__484806140$lambda$0;
        }
    });

    /* renamed from: getLambda$-484806140$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11903getLambda$484806140$designSystem_playStoreRelease() {
        return f368lambda$484806140;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__484806140$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@691L28:TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-484806140, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreviewKt.lambda$-484806140.<anonymous> (TickerCheckboxEmptyPreviewTickerCheckboxTickerCheckboxEmptyPreview.kt:14)");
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
