package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FAQListAlternatePreviewListItemsFAQListAlternatePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$FAQListAlternatePreviewListItemsFAQListAlternatePreviewKt {
    public static final ComposableSingletons$FAQListAlternatePreviewListItemsFAQListAlternatePreviewKt INSTANCE = new ComposableSingletons$FAQListAlternatePreviewListItemsFAQListAlternatePreviewKt();

    /* renamed from: lambda$-334317540, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f186lambda$334317540 = ComposableLambdaKt.composableLambdaInstance(-334317540, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$FAQListAlternatePreviewListItemsFAQListAlternatePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__334317540$lambda$0;
            lambda__334317540$lambda$0 = ComposableSingletons$FAQListAlternatePreviewListItemsFAQListAlternatePreviewKt.lambda__334317540$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__334317540$lambda$0;
        }
    });

    /* renamed from: getLambda$-334317540$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11569getLambda$334317540$designSystem_playStoreRelease() {
        return f186lambda$334317540;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__334317540$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@661L25:FAQListAlternatePreviewListItemsFAQListAlternatePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-334317540, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$FAQListAlternatePreviewListItemsFAQListAlternatePreviewKt.lambda$-334317540.<anonymous> (FAQListAlternatePreviewListItemsFAQListAlternatePreview.kt:14)");
            }
            FAQListKt.FAQListAlternatePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
