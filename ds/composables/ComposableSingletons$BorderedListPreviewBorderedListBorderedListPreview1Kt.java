package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: BorderedListPreviewBorderedListBorderedListPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreview1Kt {
    public static final ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreview1Kt INSTANCE = new ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreview1Kt();

    /* renamed from: lambda$-1243674900, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f145lambda$1243674900 = ComposableLambdaKt.composableLambdaInstance(-1243674900, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1243674900$lambda$0;
            lambda__1243674900$lambda$0 = ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreview1Kt.lambda__1243674900$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1243674900$lambda$0;
        }
    });

    /* renamed from: getLambda$-1243674900$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11496getLambda$1243674900$designSystem_playStoreRelease() {
        return f145lambda$1243674900;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1243674900$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@651L21:BorderedListPreviewBorderedListBorderedListPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1243674900, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreview1Kt.lambda$-1243674900.<anonymous> (BorderedListPreviewBorderedListBorderedListPreview1.kt:14)");
            }
            BorderedListKt.BorderedListPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
