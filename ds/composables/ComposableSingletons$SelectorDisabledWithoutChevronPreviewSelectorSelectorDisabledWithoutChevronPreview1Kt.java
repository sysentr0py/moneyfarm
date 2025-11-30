package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1Kt {
    public static final ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1Kt INSTANCE = new ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1Kt();

    /* renamed from: lambda$-396108032, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f324lambda$396108032 = ComposableLambdaKt.composableLambdaInstance(-396108032, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__396108032$lambda$0;
            lambda__396108032$lambda$0 = ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1Kt.lambda__396108032$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__396108032$lambda$0;
        }
    });

    /* renamed from: getLambda$-396108032$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11819getLambda$396108032$designSystem_playStoreRelease() {
        return f324lambda$396108032;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__396108032$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@729L39:SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-396108032, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1Kt.lambda$-396108032.<anonymous> (SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview1.kt:14)");
            }
            SelectorKt.SelectorDisabledWithoutChevronPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
