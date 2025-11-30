package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1Kt {
    public static final ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1Kt INSTANCE = new ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1Kt();

    /* renamed from: lambda$-101501564, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f194lambda$101501564 = ComposableLambdaKt.composableLambdaInstance(-101501564, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__101501564$lambda$0;
            lambda__101501564$lambda$0 = ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1Kt.lambda__101501564$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__101501564$lambda$0;
        }
    });

    /* renamed from: getLambda$-101501564$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11583getLambda$101501564$designSystem_playStoreRelease() {
        return f194lambda$101501564;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__101501564$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L30:IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-101501564, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1Kt.lambda$-101501564.<anonymous> (IconFontBrowserScreenPreviewIconFontBrowserScreenIconFontBrowserScreenPreview1.kt:14)");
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
