package com.moneyfarm.sections.certificates.sell;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedComposable.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$SharedComposableKt {
    public static final ComposableSingletons$SharedComposableKt INSTANCE = new ComposableSingletons$SharedComposableKt();

    /* renamed from: lambda$-264028057, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f497lambda$264028057 = ComposableLambdaKt.composableLambdaInstance(-264028057, false, new Function3() { // from class: com.moneyfarm.sections.certificates.sell.ComposableSingletons$SharedComposableKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__264028057$lambda$0;
            lambda__264028057$lambda$0 = ComposableSingletons$SharedComposableKt.lambda__264028057$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__264028057$lambda$0;
        }
    });

    /* renamed from: getLambda$-264028057$app_playStoreRelease, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m18454getLambda$264028057$app_playStoreRelease() {
        return f497lambda$264028057;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__264028057$lambda$0(ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        ComposerKt.sourceInformation(composer, "C:SharedComposable.kt#cylstz");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-264028057, i, -1, "com.moneyfarm.sections.certificates.sell.ComposableSingletons$SharedComposableKt.lambda$-264028057.<anonymous> (SharedComposable.kt:36)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
