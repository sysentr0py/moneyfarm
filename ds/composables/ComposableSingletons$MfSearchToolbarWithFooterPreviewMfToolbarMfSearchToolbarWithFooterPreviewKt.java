package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreviewKt {
    public static final ComposableSingletons$MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreviewKt INSTANCE = new ComposableSingletons$MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreviewKt();

    /* renamed from: lambda$-128670052, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f253lambda$128670052 = ComposableLambdaKt.composableLambdaInstance(-128670052, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__128670052$lambda$0;
            lambda__128670052$lambda$0 = ComposableSingletons$MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreviewKt.lambda__128670052$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__128670052$lambda$0;
        }
    });

    /* renamed from: getLambda$-128670052$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11695getLambda$128670052$designSystem_playStoreRelease() {
        return f253lambda$128670052;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__128670052$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@706L34:MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-128670052, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreviewKt.lambda$-128670052.<anonymous> (MfSearchToolbarWithFooterPreviewMfToolbarMfSearchToolbarWithFooterPreview.kt:14)");
            }
            MfToolbarKt.MfSearchToolbarWithFooterPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
