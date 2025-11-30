package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreviewKt();

    /* renamed from: lambda$-543548517, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f539lambda$543548517 = ComposableLambdaKt.composableLambdaInstance(-543548517, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__543548517$lambda$0;
            lambda__543548517$lambda$0 = ComposableSingletons$OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreviewKt.lambda__543548517$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__543548517$lambda$0;
        }
    });

    /* renamed from: getLambda$-543548517$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18796getLambda$543548517$app_playStoreRelease() {
        return f539lambda$543548517;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__543548517$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@752L37:OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-543548517, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreviewKt.lambda$-543548517.<anonymous> (OptionStyleGridNoIconContentPreviewOptionOptionStyleGridNoIconContentPreview.kt:14)");
            }
            OptionKt.OptionStyleGridNoIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
