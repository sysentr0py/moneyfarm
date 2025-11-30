package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreviewKt {
    public static final ComposableSingletons$ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreviewKt INSTANCE = new ComposableSingletons$ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreviewKt();

    /* renamed from: lambda$-265962780, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f153lambda$265962780 = ComposableLambdaKt.composableLambdaInstance(-265962780, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__265962780$lambda$0;
            lambda__265962780$lambda$0 = ComposableSingletons$ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreviewKt.lambda__265962780$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__265962780$lambda$0;
        }
    });

    /* renamed from: getLambda$-265962780$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11514getLambda$265962780$designSystem_playStoreRelease() {
        return f153lambda$265962780;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__265962780$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@725L36:ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-265962780, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreviewKt.lambda$-265962780.<anonymous> (ButtonSimpleDefaultDisabledPreviewButtonSimpleButtonSimpleDefaultDisabledPreview.kt:14)");
            }
            ButtonSimpleKt.ButtonSimpleDefaultDisabledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
