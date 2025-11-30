package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreviewKt {
    public static final ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreviewKt INSTANCE = new ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1786109033 = ComposableLambdaKt.composableLambdaInstance(1786109033, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1786109033$lambda$0;
            lambda_1786109033$lambda$0 = ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreviewKt.lambda_1786109033$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1786109033$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1786109033$app_playStoreRelease() {
        return lambda$1786109033;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1786109033$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@682L26:CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1786109033, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreviewKt.lambda$1786109033.<anonymous> (CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview.kt:14)");
            }
            CustodyFeeContentKt.CustodyFeeContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
