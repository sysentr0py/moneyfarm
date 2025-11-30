package com.moneyfarm.sections.account.fundingdetails;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FundingDetailsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FundingDetailsScreenKt {
    public static final ComposableSingletons$FundingDetailsScreenKt INSTANCE = new ComposableSingletons$FundingDetailsScreenKt();

    /* renamed from: lambda$-667101020, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f438lambda$667101020 = ComposableLambdaKt.composableLambdaInstance(-667101020, false, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.ComposableSingletons$FundingDetailsScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__667101020$lambda$0;
            lambda__667101020$lambda$0 = ComposableSingletons$FundingDetailsScreenKt.lambda__667101020$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__667101020$lambda$0;
        }
    });

    /* renamed from: getLambda$-667101020$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18010getLambda$667101020$app_playStoreRelease() {
        return f438lambda$667101020;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__667101020$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@3468L15:FundingDetailsScreen.kt#6qdqsf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-667101020, i, -1, "com.moneyfarm.sections.account.fundingdetails.ComposableSingletons$FundingDetailsScreenKt.lambda$-667101020.<anonymous> (FundingDetailsScreen.kt:67)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
