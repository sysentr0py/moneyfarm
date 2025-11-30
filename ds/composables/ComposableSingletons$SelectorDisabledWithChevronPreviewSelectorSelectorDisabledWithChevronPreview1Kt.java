package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1Kt {
    public static final ComposableSingletons$SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1Kt INSTANCE = new ComposableSingletons$SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1Kt();

    /* renamed from: lambda$-414303500, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f323lambda$414303500 = ComposableLambdaKt.composableLambdaInstance(-414303500, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__414303500$lambda$0;
            lambda__414303500$lambda$0 = ComposableSingletons$SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1Kt.lambda__414303500$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__414303500$lambda$0;
        }
    });

    /* renamed from: getLambda$-414303500$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11818getLambda$414303500$designSystem_playStoreRelease() {
        return f323lambda$414303500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__414303500$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@714L36:SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-414303500, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1Kt.lambda$-414303500.<anonymous> (SelectorDisabledWithChevronPreviewSelectorSelectorDisabledWithChevronPreview1.kt:14)");
            }
            SelectorKt.SelectorDisabledWithChevronPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
