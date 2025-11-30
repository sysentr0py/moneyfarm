package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreviewKt {
    public static final ComposableSingletons$CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreviewKt INSTANCE = new ComposableSingletons$CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreviewKt();

    /* renamed from: lambda$-1809923484, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f158lambda$1809923484 = ComposableLambdaKt.composableLambdaInstance(-1809923484, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1809923484$lambda$0;
            lambda__1809923484$lambda$0 = ComposableSingletons$CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreviewKt.lambda__1809923484$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1809923484$lambda$0;
        }
    });

    /* renamed from: getLambda$-1809923484$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11523getLambda$1809923484$designSystem_playStoreRelease() {
        return f158lambda$1809923484;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1809923484$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@684L29:CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1809923484, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreviewKt.lambda$-1809923484.<anonymous> (CardSimpleWithBorderPreviewCardSimpleCardSimpleWithBorderPreview.kt:14)");
            }
            CardSimpleKt.CardSimpleWithBorderPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
