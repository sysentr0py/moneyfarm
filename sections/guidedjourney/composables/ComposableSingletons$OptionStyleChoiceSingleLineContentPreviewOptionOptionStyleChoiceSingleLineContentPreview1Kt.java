package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1Kt();

    /* renamed from: lambda$-325522531, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f531lambda$325522531 = ComposableLambdaKt.composableLambdaInstance(-325522531, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__325522531$lambda$0;
            lambda__325522531$lambda$0 = ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1Kt.lambda__325522531$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__325522531$lambda$0;
        }
    });

    /* renamed from: getLambda$-325522531$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18786getLambda$325522531$app_playStoreRelease() {
        return f531lambda$325522531;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__325522531$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@787L43:OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-325522531, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1Kt.lambda$-325522531.<anonymous> (OptionStyleChoiceSingleLineContentPreviewOptionOptionStyleChoiceSingleLineContentPreview1.kt:15)");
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
