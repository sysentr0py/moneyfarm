package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreviewKt {
    public static final ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreviewKt INSTANCE = new ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreviewKt();

    /* renamed from: lambda$-1102354556, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f325lambda$1102354556 = ComposableLambdaKt.composableLambdaInstance(-1102354556, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1102354556$lambda$0;
            lambda__1102354556$lambda$0 = ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreviewKt.lambda__1102354556$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1102354556$lambda$0;
        }
    });

    /* renamed from: getLambda$-1102354556$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11823getLambda$1102354556$designSystem_playStoreRelease() {
        return f325lambda$1102354556;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1102354556$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@728L39:SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1102354556, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreviewKt.lambda$-1102354556.<anonymous> (SelectorEnabledWithChevronDownPreviewSelectorSelectorEnabledWithChevronDownPreview.kt:14)");
            }
            SelectorKt.SelectorEnabledWithChevronDownPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
