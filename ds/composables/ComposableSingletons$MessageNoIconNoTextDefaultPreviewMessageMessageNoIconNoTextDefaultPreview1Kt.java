package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1Kt {
    public static final ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1Kt INSTANCE = new ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1Kt();

    /* renamed from: lambda$-1568787164, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f235lambda$1568787164 = ComposableLambdaKt.composableLambdaInstance(-1568787164, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1568787164$lambda$0;
            lambda__1568787164$lambda$0 = ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1Kt.lambda__1568787164$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1568787164$lambda$0;
        }
    });

    /* renamed from: getLambda$-1568787164$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11659getLambda$1568787164$designSystem_playStoreRelease() {
        return f235lambda$1568787164;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1568787164$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@706L35:MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1568787164, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1Kt.lambda$-1568787164.<anonymous> (MessageNoIconNoTextDefaultPreviewMessageMessageNoIconNoTextDefaultPreview1.kt:14)");
            }
            MessageKt.MessageNoIconNoTextDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
