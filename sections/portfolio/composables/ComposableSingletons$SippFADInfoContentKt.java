package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SippFADInfoContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$SippFADInfoContentKt {
    public static final ComposableSingletons$SippFADInfoContentKt INSTANCE = new ComposableSingletons$SippFADInfoContentKt();

    /* renamed from: lambda$-1331423165, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f745lambda$1331423165 = ComposableLambdaKt.composableLambdaInstance(-1331423165, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$SippFADInfoContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1331423165$lambda$0;
            lambda__1331423165$lambda$0 = ComposableSingletons$SippFADInfoContentKt.lambda__1331423165$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1331423165$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1542182829 = ComposableLambdaKt.composableLambdaInstance(1542182829, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$SippFADInfoContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1542182829$lambda$1;
            lambda_1542182829$lambda$1 = ComposableSingletons$SippFADInfoContentKt.lambda_1542182829$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1542182829$lambda$1;
        }
    });

    /* renamed from: getLambda$-1331423165$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20295getLambda$1331423165$app_playStoreRelease() {
        return f745lambda$1331423165;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1542182829$app_playStoreRelease() {
        return lambda$1542182829;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1331423165$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C106@4847L54:SippFADInfoContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1331423165, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$SippFADInfoContentKt.lambda$-1331423165.<anonymous> (SippFADInfoContent.kt:106)");
            }
            SippFADInfoContentKt.SippFADInfoContent(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), false, null, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1542182829$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C114@5011L60:SippFADInfoContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1542182829, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$SippFADInfoContentKt.lambda$1542182829.<anonymous> (SippFADInfoContent.kt:114)");
            }
            SippFADInfoContentKt.SippFADInfoContent(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), true, null, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
