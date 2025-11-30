package com.moneyfarm.sections.inbox;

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

/* compiled from: Inbox.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InboxKt {
    public static final ComposableSingletons$InboxKt INSTANCE = new ComposableSingletons$InboxKt();

    /* renamed from: lambda$-2099360427, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f569lambda$2099360427 = ComposableLambdaKt.composableLambdaInstance(-2099360427, false, new Function2() { // from class: com.moneyfarm.sections.inbox.ComposableSingletons$InboxKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2099360427$lambda$0;
            lambda__2099360427$lambda$0 = ComposableSingletons$InboxKt.lambda__2099360427$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2099360427$lambda$0;
        }
    });

    /* renamed from: getLambda$-2099360427$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18882getLambda$2099360427$app_playStoreRelease() {
        return f569lambda$2099360427;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2099360427$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2402L74,59@2358L199:Inbox.kt#1477v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2099360427, i, -1, "com.moneyfarm.sections.inbox.ComposableSingletons$InboxKt.lambda$-2099360427.<anonymous> (Inbox.kt:59)");
            }
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
