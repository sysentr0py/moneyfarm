package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardSkeleton.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardSkeletonKt {
    public static final ComposableSingletons$ActionCardSkeletonKt INSTANCE = new ComposableSingletons$ActionCardSkeletonKt();

    /* renamed from: lambda$-52924291, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f126lambda$52924291 = ComposableLambdaKt.composableLambdaInstance(-52924291, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__52924291$lambda$0;
            lambda__52924291$lambda$0 = ComposableSingletons$ActionCardSkeletonKt.lambda__52924291$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__52924291$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1050669205 = ComposableLambdaKt.composableLambdaInstance(1050669205, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1050669205$lambda$1;
            lambda_1050669205$lambda$1 = ComposableSingletons$ActionCardSkeletonKt.lambda_1050669205$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1050669205$lambda$1;
        }
    });

    /* renamed from: lambda$-1717768530, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f125lambda$1717768530 = ComposableLambdaKt.composableLambdaInstance(-1717768530, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1717768530$lambda$2;
            lambda__1717768530$lambda$2 = ComposableSingletons$ActionCardSkeletonKt.lambda__1717768530$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1717768530$lambda$2;
        }
    });

    /* renamed from: getLambda$-1717768530$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11465getLambda$1717768530$designSystem_playStoreRelease() {
        return f125lambda$1717768530;
    }

    /* renamed from: getLambda$-52924291$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11466getLambda$52924291$designSystem_playStoreRelease() {
        return f126lambda$52924291;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1050669205$designSystem_playStoreRelease() {
        return lambda$1050669205;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__52924291$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C119@4199L172:ActionCardSkeleton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-52924291, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonKt.lambda$-52924291.<anonymous> (ActionCardSkeleton.kt:119)");
            }
            ActionCardSkeletonKt.ActionCardSkeleton(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new ActionCardTitle.Medium("Test title", false, 2, null), DSExtensionsKt.LOREM_IPSUM_SHORT, null, null, composer, 390, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1050669205$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C132@4573L209:ActionCardSkeleton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050669205, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonKt.lambda$1050669205.<anonymous> (ActionCardSkeleton.kt:132)");
            }
            ActionCardSkeletonKt.ActionCardSkeleton(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new ActionCardTitle.Medium("Test title", false, 2, null), DSExtensionsKt.LOREM_IPSUM_SHORT, RoundedCornerShapeKt.getCircleShape(), null, composer, 390, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1717768530$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@4985L210:ActionCardSkeleton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1717768530, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardSkeletonKt.lambda$-1717768530.<anonymous> (ActionCardSkeleton.kt:146)");
            }
            ActionCardSkeletonKt.ActionCardSkeleton(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new ActionCardTitle.Medium("Test title", false, 2, null), DSExtensionsKt.LOREM_IPSUM_SHORT, null, RoundedCornerShapeKt.getCircleShape(), composer, 390, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
