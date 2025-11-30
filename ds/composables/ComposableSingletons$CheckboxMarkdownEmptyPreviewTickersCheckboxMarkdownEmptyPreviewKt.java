package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreviewKt {
    public static final ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreviewKt INSTANCE = new ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreviewKt();

    /* renamed from: lambda$-818748402, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f162lambda$818748402 = ComposableLambdaKt.composableLambdaInstance(-818748402, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__818748402$lambda$0;
            lambda__818748402$lambda$0 = ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreviewKt.lambda__818748402$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__818748402$lambda$0;
        }
    });

    /* renamed from: getLambda$-818748402$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11528getLambda$818748402$designSystem_playStoreRelease() {
        return f162lambda$818748402;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__818748402$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@680L30:CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-818748402, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreviewKt.lambda$-818748402.<anonymous> (CheckboxMarkdownEmptyPreviewTickersCheckboxMarkdownEmptyPreview.kt:14)");
            }
            TickersKt.CheckboxMarkdownEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
