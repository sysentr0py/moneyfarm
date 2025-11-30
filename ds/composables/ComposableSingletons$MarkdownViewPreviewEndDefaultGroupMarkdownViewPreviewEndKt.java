package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEnd.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEndKt {
    public static final ComposableSingletons$MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEndKt INSTANCE = new ComposableSingletons$MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEndKt();

    /* renamed from: lambda$-1264998876, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f229lambda$1264998876 = ComposableLambdaKt.composableLambdaInstance(-1264998876, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEndKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1264998876$lambda$0;
            lambda__1264998876$lambda$0 = ComposableSingletons$MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEndKt.lambda__1264998876$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1264998876$lambda$0;
        }
    });

    /* renamed from: getLambda$-1264998876$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11648getLambda$1264998876$designSystem_playStoreRelease() {
        return f229lambda$1264998876;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1264998876$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@669L25:MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEnd.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1264998876, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEndKt.lambda$-1264998876.<anonymous> (MarkdownViewPreviewEndDefaultGroupMarkdownViewPreviewEnd.kt:14)");
            }
            MarkdownViewKt.MarkdownViewPreview_End(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
