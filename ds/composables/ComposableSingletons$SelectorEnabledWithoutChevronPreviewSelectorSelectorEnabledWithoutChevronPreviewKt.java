package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreviewKt {
    public static final ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreviewKt INSTANCE = new ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreviewKt();

    /* renamed from: lambda$-909839804, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f327lambda$909839804 = ComposableLambdaKt.composableLambdaInstance(-909839804, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__909839804$lambda$0;
            lambda__909839804$lambda$0 = ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreviewKt.lambda__909839804$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__909839804$lambda$0;
        }
    });

    /* renamed from: getLambda$-909839804$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11826getLambda$909839804$designSystem_playStoreRelease() {
        return f327lambda$909839804;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__909839804$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L38:SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-909839804, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreviewKt.lambda$-909839804.<anonymous> (SelectorEnabledWithoutChevronPreviewSelectorSelectorEnabledWithoutChevronPreview.kt:14)");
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
