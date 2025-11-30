package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1Kt {
    public static final ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1Kt INSTANCE = new ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1Kt();

    /* renamed from: lambda$-208446765, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f866lambda$208446765 = ComposableLambdaKt.composableLambdaInstance(-208446765, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__208446765$lambda$0;
            lambda__208446765$lambda$0 = ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1Kt.lambda__208446765$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__208446765$lambda$0;
        }
    });

    /* renamed from: getLambda$-208446765$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21311getLambda$208446765$app_playStoreRelease() {
        return f866lambda$208446765;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__208446765$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@683L26:CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-208446765, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1Kt.lambda$-208446765.<anonymous> (CustodyFeeContentPreviewCustodyFeeContentCustodyFeeContentPreview1.kt:14)");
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
