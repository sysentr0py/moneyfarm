package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: BorderedListPreviewBorderedListBorderedListPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreviewKt {
    public static final ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreviewKt INSTANCE = new ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreviewKt();

    /* renamed from: lambda$-70828348, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f146lambda$70828348 = ComposableLambdaKt.composableLambdaInstance(-70828348, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__70828348$lambda$0;
            lambda__70828348$lambda$0 = ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreviewKt.lambda__70828348$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__70828348$lambda$0;
        }
    });

    /* renamed from: getLambda$-70828348$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11497getLambda$70828348$designSystem_playStoreRelease() {
        return f146lambda$70828348;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__70828348$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@650L21:BorderedListPreviewBorderedListBorderedListPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-70828348, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BorderedListPreviewBorderedListBorderedListPreviewKt.lambda$-70828348.<anonymous> (BorderedListPreviewBorderedListBorderedListPreview.kt:14)");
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
