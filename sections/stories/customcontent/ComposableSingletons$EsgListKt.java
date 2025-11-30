package com.moneyfarm.sections.stories.customcontent;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EsgList.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$EsgListKt {
    public static final ComposableSingletons$EsgListKt INSTANCE = new ComposableSingletons$EsgListKt();

    /* renamed from: lambda$-1527620131, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f814lambda$1527620131 = ComposableLambdaKt.composableLambdaInstance(-1527620131, false, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.ComposableSingletons$EsgListKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1527620131$lambda$0;
            lambda__1527620131$lambda$0 = ComposableSingletons$EsgListKt.lambda__1527620131$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1527620131$lambda$0;
        }
    });

    /* renamed from: getLambda$-1527620131$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20907getLambda$1527620131$app_playStoreRelease() {
        return f814lambda$1527620131;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1527620131$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@2699L16:EsgList.kt#8p8ory");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1527620131, i, -1, "com.moneyfarm.sections.stories.customcontent.ComposableSingletons$EsgListKt.lambda$-1527620131.<anonymous> (EsgList.kt:93)");
            }
            EsgListKt.EsgListContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
