package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreviewKt();

    /* renamed from: lambda$-1006145381, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f532lambda$1006145381 = ComposableLambdaKt.composableLambdaInstance(-1006145381, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1006145381$lambda$0;
            lambda__1006145381$lambda$0 = ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreviewKt.lambda__1006145381$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1006145381$lambda$0;
        }
    });

    /* renamed from: getLambda$-1006145381$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18788getLambda$1006145381$app_playStoreRelease() {
        return f532lambda$1006145381;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1006145381$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@782L43:OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1006145381, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreviewKt.lambda$-1006145381.<anonymous> (OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview.kt:14)");
            }
            OptionKt.OptionStyleChoiceSingleLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
