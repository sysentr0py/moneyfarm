package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsTransferList.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FundingDetailsTransferListKt {
    public static final ComposableSingletons$FundingDetailsTransferListKt INSTANCE = new ComposableSingletons$FundingDetailsTransferListKt();

    /* renamed from: lambda$-1463009730, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f465lambda$1463009730 = ComposableLambdaKt.composableLambdaInstance(-1463009730, false, new Function3() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsTransferListKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1463009730$lambda$0;
            lambda__1463009730$lambda$0 = ComposableSingletons$FundingDetailsTransferListKt.lambda__1463009730$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1463009730$lambda$0;
        }
    });

    /* renamed from: getLambda$-1463009730$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m18073getLambda$1463009730$app_playStoreRelease() {
        return f465lambda$1463009730;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1463009730$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C120@5699L304:FundingDetailsTransferList.kt#13vzuu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463009730, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsTransferListKt.lambda$-1463009730.<anonymous> (FundingDetailsTransferList.kt:120)");
            }
            FundingDetailsItemKt.FundingDetailsItem(null, null, null, "£82.034", null, null, null, "Some long over simplified explanatory message", null, null, null, null, null, true, composer, 12585984, 3072, 8055);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
