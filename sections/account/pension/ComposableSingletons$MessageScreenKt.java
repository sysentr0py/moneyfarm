package com.moneyfarm.sections.account.pension;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$MessageScreenKt {
    public static final ComposableSingletons$MessageScreenKt INSTANCE = new ComposableSingletons$MessageScreenKt();

    /* renamed from: lambda$-1712686468, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f466lambda$1712686468 = ComposableLambdaKt.composableLambdaInstance(-1712686468, false, new Function3() { // from class: com.moneyfarm.sections.account.pension.ComposableSingletons$MessageScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1712686468$lambda$0;
            lambda__1712686468$lambda$0 = ComposableSingletons$MessageScreenKt.lambda__1712686468$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1712686468$lambda$0;
        }
    });

    /* renamed from: getLambda$-1712686468$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m18119getLambda$1712686468$app_playStoreRelease() {
        return f466lambda$1712686468;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1712686468$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C120@5250L426:MessageScreen.kt#8reoby");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1712686468, i, -1, "com.moneyfarm.sections.account.pension.ComposableSingletons$MessageScreenKt.lambda$-1712686468.<anonymous> (MessageScreen.kt:120)");
            }
            MessageScreenKt.MessageItem(true, false, "12 Feb 2024, 6:43 PM", "Some long over simplified explanatory message", "", composer, 28086);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
