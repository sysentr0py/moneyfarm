package com.moneyfarm.sections.instrument.order.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OrderLoadingPage.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"OrderLoadingPage", "", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderLoadingPageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderLoadingPage$lambda$0(int i, Composer composer, int i2) {
        OrderLoadingPage(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrderLoadingPage(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-417298113);
        ComposerKt.sourceInformation(startRestartGroup, "C(OrderLoadingPage)25@1050L2178:OrderLoadingPage.kt#1157a1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-417298113, i, -1, "com.moneyfarm.sections.instrument.order.composable.OrderLoadingPage (OrderLoadingPage.kt:24)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$OrderLoadingPageKt.INSTANCE.getLambda$282209211$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.OrderLoadingPageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OrderLoadingPage$lambda$0;
                    OrderLoadingPage$lambda$0 = OrderLoadingPageKt.OrderLoadingPage$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return OrderLoadingPage$lambda$0;
                }
            });
        }
    }
}
