package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIconsTypeface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: IconFontBrowserScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$IconFontBrowserScreenKt {
    public static final ComposableSingletons$IconFontBrowserScreenKt INSTANCE = new ComposableSingletons$IconFontBrowserScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1588762942 = ComposableLambdaKt.composableLambdaInstance(1588762942, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$IconFontBrowserScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1588762942$lambda$0;
            lambda_1588762942$lambda$0 = ComposableSingletons$IconFontBrowserScreenKt.lambda_1588762942$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1588762942$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1588762942$designSystem_playStoreRelease() {
        return lambda$1588762942;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1588762942$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C84@3192L40:IconFontBrowserScreen.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1588762942, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$IconFontBrowserScreenKt.lambda$1588762942.<anonymous> (IconFontBrowserScreen.kt:84)");
            }
            IconFontBrowserScreenKt.IconFontBrowserScreen(HugeIconsTypeface.INSTANCE, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
