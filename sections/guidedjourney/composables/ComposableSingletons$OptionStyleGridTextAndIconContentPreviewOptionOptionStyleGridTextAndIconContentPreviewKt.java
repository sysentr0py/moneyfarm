package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$158125531 = ComposableLambdaKt.composableLambdaInstance(158125531, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_158125531$lambda$0;
            lambda_158125531$lambda$0 = ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreviewKt.lambda_158125531$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_158125531$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$158125531$app_playStoreRelease() {
        return lambda$158125531;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_158125531$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@777L42:OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(158125531, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreviewKt.lambda$158125531.<anonymous> (OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview.kt:14)");
            }
            OptionKt.OptionStyleGridTextAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
