package com.moneyfarm.sections.requiredactions;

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

/* compiled from: RequiredActions.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RequiredActionsKt {
    public static final ComposableSingletons$RequiredActionsKt INSTANCE = new ComposableSingletons$RequiredActionsKt();

    /* renamed from: lambda$-1640577123, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f812lambda$1640577123 = ComposableLambdaKt.composableLambdaInstance(-1640577123, false, new Function2() { // from class: com.moneyfarm.sections.requiredactions.ComposableSingletons$RequiredActionsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1640577123$lambda$0;
            lambda__1640577123$lambda$0 = ComposableSingletons$RequiredActionsKt.lambda__1640577123$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1640577123$lambda$0;
        }
    });

    /* renamed from: getLambda$-1640577123$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20839getLambda$1640577123$app_playStoreRelease() {
        return f812lambda$1640577123;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1640577123$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@2342L74,57@2298L199:RequiredActions.kt#ffk6nx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1640577123, i, -1, "com.moneyfarm.sections.requiredactions.ComposableSingletons$RequiredActionsKt.lambda$-1640577123.<anonymous> (RequiredActions.kt:57)");
            }
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
