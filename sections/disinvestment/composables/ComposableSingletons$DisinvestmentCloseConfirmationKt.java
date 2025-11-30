package com.moneyfarm.sections.disinvestment.composables;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: DisinvestmentCloseConfirmation.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$DisinvestmentCloseConfirmationKt {
    public static final ComposableSingletons$DisinvestmentCloseConfirmationKt INSTANCE = new ComposableSingletons$DisinvestmentCloseConfirmationKt();
    private static Function2<Composer, Integer, Unit> lambda$1891825102 = ComposableLambdaKt.composableLambdaInstance(1891825102, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1891825102$lambda$0;
            lambda_1891825102$lambda$0 = ComposableSingletons$DisinvestmentCloseConfirmationKt.lambda_1891825102$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1891825102$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1711379602 = ComposableLambdaKt.composableLambdaInstance(1711379602, false, new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1711379602$lambda$1;
            lambda_1711379602$lambda$1 = ComposableSingletons$DisinvestmentCloseConfirmationKt.lambda_1711379602$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1711379602$lambda$1;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1711379602$app_playStoreRelease() {
        return lambda$1711379602;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1891825102$app_playStoreRelease() {
        return lambda$1891825102;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1711379602$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@2620L123:DisinvestmentCloseConfirmation.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1711379602, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationKt.lambda$1711379602.<anonymous> (DisinvestmentCloseConfirmation.kt:85)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1891825102, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1891825102$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@2642L91:DisinvestmentCloseConfirmation.kt#vmrg1q");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1891825102, i, -1, "com.moneyfarm.sections.disinvestment.composables.ComposableSingletons$DisinvestmentCloseConfirmationKt.lambda$1891825102.<anonymous> (DisinvestmentCloseConfirmation.kt:86)");
            }
            DisinvestmentCloseConfirmationKt.DisinvestmentCloseConfirmationPreviewContent(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
