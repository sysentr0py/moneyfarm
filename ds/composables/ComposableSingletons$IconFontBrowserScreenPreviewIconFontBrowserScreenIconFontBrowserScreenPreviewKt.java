package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreviewKt {
    public static final ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreviewKt INSTANCE = new ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1394922312 = ComposableLambdaKt.composableLambdaInstance(1394922312, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1394922312$lambda$0;
            lambda_1394922312$lambda$0 = ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreviewKt.lambda_1394922312$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1394922312$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1394922312$designSystem_playStoreRelease() {
        return lambda$1394922312;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1394922312$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L30:IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1394922312, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreviewKt.lambda$1394922312.<anonymous> (IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview.kt:14)");
            }
            IconFontBrowserScreenKt.IconFontBrowserScreenPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
