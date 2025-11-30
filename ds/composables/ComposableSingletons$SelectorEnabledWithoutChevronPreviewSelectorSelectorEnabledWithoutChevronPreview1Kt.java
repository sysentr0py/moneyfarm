package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1Kt {
    public static final ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1Kt INSTANCE = new ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1Kt();

    /* renamed from: lambda$-12290040, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f326lambda$12290040 = ComposableLambdaKt.composableLambdaInstance(-12290040, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__12290040$lambda$0;
            lambda__12290040$lambda$0 = ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1Kt.lambda__12290040$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__12290040$lambda$0;
        }
    });

    /* renamed from: getLambda$-12290040$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11825getLambda$12290040$designSystem_playStoreRelease() {
        return f326lambda$12290040;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__12290040$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L38:SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-12290040, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1Kt.lambda$-12290040.<anonymous> (SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview1.kt:14)");
            }
            SelectorKt.SelectorEnabledWithoutChevronPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
