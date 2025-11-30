package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreviewKt {
    public static final ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreviewKt INSTANCE = new ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$2144863630 = ComposableLambdaKt.composableLambdaInstance(2144863630, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2144863630$lambda$0;
            lambda_2144863630$lambda$0 = ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreviewKt.lambda_2144863630$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2144863630$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2144863630$designSystem_playStoreRelease() {
        return lambda$2144863630;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2144863630$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@690L32:CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2144863630, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreviewKt.lambda$2144863630.<anonymous> (CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview.kt:14)");
            }
            TickersKt.CheckboxMarkdownPartialPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
