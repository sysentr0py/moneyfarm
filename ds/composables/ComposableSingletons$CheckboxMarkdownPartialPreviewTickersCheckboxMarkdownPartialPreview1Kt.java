package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1Kt {
    public static final ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1Kt INSTANCE = new ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1Kt();

    /* renamed from: lambda$-545557084, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f164lambda$545557084 = ComposableLambdaKt.composableLambdaInstance(-545557084, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__545557084$lambda$0;
            lambda__545557084$lambda$0 = ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1Kt.lambda__545557084$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__545557084$lambda$0;
        }
    });

    /* renamed from: getLambda$-545557084$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11530getLambda$545557084$designSystem_playStoreRelease() {
        return f164lambda$545557084;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__545557084$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@691L32:CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-545557084, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1Kt.lambda$-545557084.<anonymous> (CheckboxMarkdownPartialPreviewTickersCheckboxMarkdownPartialPreview1.kt:14)");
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
