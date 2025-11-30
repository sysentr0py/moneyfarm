package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ContactUsCardPreviewCommonCardsContactUsCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$ContactUsCardPreviewCommonCardsContactUsCardPreviewKt {
    public static final ComposableSingletons$ContactUsCardPreviewCommonCardsContactUsCardPreviewKt INSTANCE = new ComposableSingletons$ContactUsCardPreviewCommonCardsContactUsCardPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$430234945 = ComposableLambdaKt.composableLambdaInstance(430234945, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$ContactUsCardPreviewCommonCardsContactUsCardPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_430234945$lambda$0;
            lambda_430234945$lambda$0 = ComposableSingletons$ContactUsCardPreviewCommonCardsContactUsCardPreviewKt.lambda_430234945$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_430234945$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$430234945$app_playStoreRelease() {
        return lambda$430234945;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_430234945$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@645L22:ContactUsCardPreviewCommonCardsContactUsCardPreview.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(430234945, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$ContactUsCardPreviewCommonCardsContactUsCardPreviewKt.lambda$430234945.<anonymous> (ContactUsCardPreviewCommonCardsContactUsCardPreview.kt:14)");
            }
            CommonCardsKt.ContactUsCardPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
