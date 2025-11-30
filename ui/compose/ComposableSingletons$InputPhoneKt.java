package com.moneyfarm.ui.compose;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InputPhone.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$InputPhoneKt {
    public static final ComposableSingletons$InputPhoneKt INSTANCE = new ComposableSingletons$InputPhoneKt();
    private static Function2<Composer, Integer, Unit> lambda$1925794751 = ComposableLambdaKt.composableLambdaInstance(1925794751, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$InputPhoneKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1925794751$lambda$0;
            lambda_1925794751$lambda$0 = ComposableSingletons$InputPhoneKt.lambda_1925794751$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1925794751$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1986005635 = ComposableLambdaKt.composableLambdaInstance(1986005635, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$InputPhoneKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1986005635$lambda$1;
            lambda_1986005635$lambda$1 = ComposableSingletons$InputPhoneKt.lambda_1986005635$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1986005635$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1925794751$app_playStoreRelease() {
        return lambda$1925794751;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1986005635$app_playStoreRelease() {
        return lambda$1986005635;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1986005635$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C190@6844L51:InputPhone.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1986005635, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$InputPhoneKt.lambda$1986005635.<anonymous> (InputPhone.kt:190)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1925794751, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1925794751$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C191@6866L19:InputPhone.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1925794751, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$InputPhoneKt.lambda$1925794751.<anonymous> (InputPhone.kt:191)");
            }
            InputPhoneKt.InputPhoneContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
