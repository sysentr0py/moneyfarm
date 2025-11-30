package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreviewKt();

    /* renamed from: lambda$-642652325, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f538lambda$642652325 = ComposableLambdaKt.composableLambdaInstance(-642652325, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__642652325$lambda$0;
            lambda__642652325$lambda$0 = ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreviewKt.lambda__642652325$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__642652325$lambda$0;
        }
    });

    /* renamed from: getLambda$-642652325$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18795getLambda$642652325$app_playStoreRelease() {
        return f538lambda$642652325;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__642652325$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@767L40:OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-642652325, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreviewKt.lambda$-642652325.<anonymous> (OptionStyleGridMultiLineContentPreviewOptionOptionStyleGridMultiLineContentPreview.kt:14)");
            }
            OptionKt.OptionStyleGridMultiLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
