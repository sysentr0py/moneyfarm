package com.moneyfarm.sections.funding;

import androidx.compose.material.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: Funding.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FundingKt {
    public static final ComposableSingletons$FundingKt INSTANCE = new ComposableSingletons$FundingKt();

    /* renamed from: lambda$-1803659630, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f515lambda$1803659630 = ComposableLambdaKt.composableLambdaInstance(-1803659630, false, new Function2() { // from class: com.moneyfarm.sections.funding.ComposableSingletons$FundingKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1803659630$lambda$0;
            lambda__1803659630$lambda$0 = ComposableSingletons$FundingKt.lambda__1803659630$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1803659630$lambda$0;
        }
    });

    /* renamed from: lambda$-866661807, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f517lambda$866661807 = ComposableLambdaKt.composableLambdaInstance(-866661807, false, new Function2() { // from class: com.moneyfarm.sections.funding.ComposableSingletons$FundingKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__866661807$lambda$1;
            lambda__866661807$lambda$1 = ComposableSingletons$FundingKt.lambda__866661807$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__866661807$lambda$1;
        }
    });

    /* renamed from: lambda$-421367528, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f516lambda$421367528 = ComposableLambdaKt.composableLambdaInstance(-421367528, false, new Function2() { // from class: com.moneyfarm.sections.funding.ComposableSingletons$FundingKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__421367528$lambda$2;
            lambda__421367528$lambda$2 = ComposableSingletons$FundingKt.lambda__421367528$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__421367528$lambda$2;
        }
    });

    /* renamed from: getLambda$-1803659630$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18742getLambda$1803659630$app_playStoreRelease() {
        return f515lambda$1803659630;
    }

    /* renamed from: getLambda$-421367528$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18743getLambda$421367528$app_playStoreRelease() {
        return f516lambda$421367528;
    }

    /* renamed from: getLambda$-866661807$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18744getLambda$866661807$app_playStoreRelease() {
        return f517lambda$866661807;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1803659630$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2078L74,47@2034L199:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1803659630, i, -1, "com.moneyfarm.sections.funding.ComposableSingletons$FundingKt.lambda$-1803659630.<anonymous> (Funding.kt:47)");
            }
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__866661807$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C134@5080L23:Funding.kt#aqcj7i");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-866661807, i, -1, "com.moneyfarm.sections.funding.ComposableSingletons$FundingKt.lambda$-866661807.<anonymous> (Funding.kt:134)");
            }
            FundingKt.FundingLoadingContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__421367528$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C169@6284L23:Funding.kt#aqcj7i");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-421367528, i, -1, "com.moneyfarm.sections.funding.ComposableSingletons$FundingKt.lambda$-421367528.<anonymous> (Funding.kt:169)");
            }
            FundingKt.FundingSuccessContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
