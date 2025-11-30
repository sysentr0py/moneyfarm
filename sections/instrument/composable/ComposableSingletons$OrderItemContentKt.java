package com.moneyfarm.sections.instrument.composable;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OrderItemContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OrderItemContentKt {
    public static final ComposableSingletons$OrderItemContentKt INSTANCE = new ComposableSingletons$OrderItemContentKt();

    /* renamed from: lambda$-1477800611, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f580lambda$1477800611 = ComposableLambdaKt.composableLambdaInstance(-1477800611, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$OrderItemContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1477800611$lambda$0;
            lambda__1477800611$lambda$0 = ComposableSingletons$OrderItemContentKt.lambda__1477800611$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1477800611$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$712844833 = ComposableLambdaKt.composableLambdaInstance(712844833, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$OrderItemContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_712844833$lambda$1;
            lambda_712844833$lambda$1 = ComposableSingletons$OrderItemContentKt.lambda_712844833$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_712844833$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$275885889 = ComposableLambdaKt.composableLambdaInstance(275885889, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$OrderItemContentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_275885889$lambda$2;
            lambda_275885889$lambda$2 = ComposableSingletons$OrderItemContentKt.lambda_275885889$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_275885889$lambda$2;
        }
    });

    /* renamed from: getLambda$-1477800611$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18970getLambda$1477800611$app_playStoreRelease() {
        return f580lambda$1477800611;
    }

    public final Function2<Composer, Integer, Unit> getLambda$275885889$app_playStoreRelease() {
        return lambda$275885889;
    }

    public final Function2<Composer, Integer, Unit> getLambda$712844833$app_playStoreRelease() {
        return lambda$712844833;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_275885889$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2998L286:OrderItemContent.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(275885889, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$OrderItemContentKt.lambda$275885889.<anonymous> (OrderItemContent.kt:71)");
            }
            SmithersContextKt.SmithersContext(null, lambda$712844833, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_712844833$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@3028L246:OrderItemContent.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712844833, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$OrderItemContentKt.lambda$712844833.<anonymous> (OrderItemContent.kt:72)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f580lambda$1477800611, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1477800611$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@3054L206:OrderItemContent.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1477800611, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$OrderItemContentKt.lambda$-1477800611.<anonymous> (OrderItemContent.kt:73)");
            }
            OrderItemContentKt.OrderItemContent(new OrderItemUIModel.ItemInfo("Description", null, "Value", null, null, null, 58, null), false, true, null, null, composer, 432, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
