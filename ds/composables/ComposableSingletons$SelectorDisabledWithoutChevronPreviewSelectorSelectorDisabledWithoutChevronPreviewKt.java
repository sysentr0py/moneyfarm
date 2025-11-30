package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreviewKt {
    public static final ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreviewKt INSTANCE = new ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$863394692 = ComposableLambdaKt.composableLambdaInstance(863394692, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_863394692$lambda$0;
            lambda_863394692$lambda$0 = ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreviewKt.lambda_863394692$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_863394692$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$863394692$designSystem_playStoreRelease() {
        return lambda$863394692;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_863394692$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@728L39:SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(863394692, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreviewKt.lambda$863394692.<anonymous> (SelectorDisabledWithoutChevronPreviewSelectorSelectorDisabledWithoutChevronPreview.kt:14)");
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
