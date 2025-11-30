package com.moneyfarm.sections.stories.customcontent;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.compose.EsgFooterKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: StoryScoreBox.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$StoryScoreBoxKt {
    public static final ComposableSingletons$StoryScoreBoxKt INSTANCE = new ComposableSingletons$StoryScoreBoxKt();

    /* renamed from: lambda$-971985923, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f816lambda$971985923 = ComposableLambdaKt.composableLambdaInstance(-971985923, false, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.ComposableSingletons$StoryScoreBoxKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__971985923$lambda$0;
            lambda__971985923$lambda$0 = ComposableSingletons$StoryScoreBoxKt.lambda__971985923$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__971985923$lambda$0;
        }
    });

    /* renamed from: lambda$-926763488, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f815lambda$926763488 = ComposableLambdaKt.composableLambdaInstance(-926763488, false, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.ComposableSingletons$StoryScoreBoxKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__926763488$lambda$1;
            lambda__926763488$lambda$1 = ComposableSingletons$StoryScoreBoxKt.lambda__926763488$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__926763488$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$979646609 = ComposableLambdaKt.composableLambdaInstance(979646609, false, new Function2() { // from class: com.moneyfarm.sections.stories.customcontent.ComposableSingletons$StoryScoreBoxKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_979646609$lambda$2;
            lambda_979646609$lambda$2 = ComposableSingletons$StoryScoreBoxKt.lambda_979646609$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_979646609$lambda$2;
        }
    });

    /* renamed from: getLambda$-926763488$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20909getLambda$926763488$app_playStoreRelease() {
        return f815lambda$926763488;
    }

    /* renamed from: getLambda$-971985923$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20910getLambda$971985923$app_playStoreRelease() {
        return f816lambda$971985923;
    }

    public final Function2<Composer, Integer, Unit> getLambda$979646609$app_playStoreRelease() {
        return lambda$979646609;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__971985923$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@3062L22:StoryScoreBox.kt#8p8ory");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-971985923, i, -1, "com.moneyfarm.sections.stories.customcontent.ComposableSingletons$StoryScoreBoxKt.lambda$-971985923.<anonymous> (StoryScoreBox.kt:97)");
            }
            StoryScoreBoxKt.StoryScoreBoxContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__926763488$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@3371L31:StoryScoreBox.kt#8p8ory");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-926763488, i, -1, "com.moneyfarm.sections.stories.customcontent.ComposableSingletons$StoryScoreBoxKt.lambda$-926763488.<anonymous> (StoryScoreBox.kt:108)");
            }
            EsgFooterKt.EsgFooter("ESG footer", null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_979646609$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@3580L35:StoryScoreBox.kt#8p8ory");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(979646609, i, -1, "com.moneyfarm.sections.stories.customcontent.ComposableSingletons$StoryScoreBoxKt.lambda$979646609.<anonymous> (StoryScoreBox.kt:115)");
            }
            StoryScoreBoxKt.StoryScoreBoxWithEsgFooterContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
