package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: Avatar.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$AvatarKt {
    public static final ComposableSingletons$AvatarKt INSTANCE = new ComposableSingletons$AvatarKt();
    private static Function2<Composer, Integer, Unit> lambda$1373909698 = ComposableLambdaKt.composableLambdaInstance(1373909698, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1373909698$lambda$0;
            lambda_1373909698$lambda$0 = ComposableSingletons$AvatarKt.lambda_1373909698$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1373909698$lambda$0;
        }
    });

    /* renamed from: lambda$-2025510139, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f139lambda$2025510139 = ComposableLambdaKt.composableLambdaInstance(-2025510139, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$AvatarKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2025510139$lambda$1;
            lambda__2025510139$lambda$1 = ComposableSingletons$AvatarKt.lambda__2025510139$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2025510139$lambda$1;
        }
    });

    /* renamed from: getLambda$-2025510139$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11487getLambda$2025510139$designSystem_playStoreRelease() {
        return f139lambda$2025510139;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1373909698$designSystem_playStoreRelease() {
        return lambda$1373909698;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1373909698$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@2614L158:Avatar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1373909698, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarKt.lambda$1373909698.<anonymous> (Avatar.kt:80)");
            }
            AvatarKt.Avatar("https://cdn-test.moneyfarm.com/static/advisors/avatar-male-1-xl.png", SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(100)), composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2025510139$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@2973L93:Avatar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2025510139, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$AvatarKt.lambda$-2025510139.<anonymous> (Avatar.kt:92)");
            }
            AvatarKt.Avatar(null, SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(100)), composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
