package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1Kt {
    public static final ComposableSingletons$SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1Kt INSTANCE = new ComposableSingletons$SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1Kt();

    /* renamed from: lambda$-19218196, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f322lambda$19218196 = ComposableLambdaKt.composableLambdaInstance(-19218196, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__19218196$lambda$0;
            lambda__19218196$lambda$0 = ComposableSingletons$SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1Kt.lambda__19218196$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__19218196$lambda$0;
        }
    });

    /* renamed from: getLambda$-19218196$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11816getLambda$19218196$designSystem_playStoreRelease() {
        return f322lambda$19218196;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__19218196$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@734L40:SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-19218196, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1Kt.lambda$-19218196.<anonymous> (SelectorDisabledWithChevronDownPreviewSelectorSelectorDisabledWithChevronDownPreview1.kt:14)");
            }
            SelectorKt.SelectorDisabledWithChevronDownPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
