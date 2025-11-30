package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: Dividers.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$DividersKt {
    public static final ComposableSingletons$DividersKt INSTANCE = new ComposableSingletons$DividersKt();
    private static Function2<Composer, Integer, Unit> lambda$961949544 = ComposableLambdaKt.composableLambdaInstance(961949544, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DividersKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_961949544$lambda$0;
            lambda_961949544$lambda$0 = ComposableSingletons$DividersKt.lambda_961949544$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_961949544$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1386089850 = ComposableLambdaKt.composableLambdaInstance(1386089850, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$DividersKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1386089850$lambda$1;
            lambda_1386089850$lambda$1 = ComposableSingletons$DividersKt.lambda_1386089850$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1386089850$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1386089850$designSystem_playStoreRelease() {
        return lambda$1386089850;
    }

    public final Function2<Composer, Integer, Unit> getLambda$961949544$designSystem_playStoreRelease() {
        return lambda$961949544;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_961949544$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@1721L41:Dividers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(961949544, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DividersKt.lambda$961949544.<anonymous> (Dividers.kt:56)");
            }
            DividersKt.m12016HorizontalDivider9IZ8Weo(null, 0.0f, Color.INSTANCE.m6133getDarkGray0d7_KjU(), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1386089850$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@1932L39:Dividers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1386089850, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$DividersKt.lambda$1386089850.<anonymous> (Dividers.kt:65)");
            }
            DividersKt.m12017VerticalDivider9IZ8Weo(null, 0.0f, Color.INSTANCE.m6133getDarkGray0d7_KjU(), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
