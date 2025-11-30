package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageFullDefaultPreviewMessageMessageFullDefaultPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreview1Kt {
    public static final ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreview1Kt INSTANCE = new ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreview1Kt();

    /* renamed from: lambda$-1491683612, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f232lambda$1491683612 = ComposableLambdaKt.composableLambdaInstance(-1491683612, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1491683612$lambda$0;
            lambda__1491683612$lambda$0 = ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreview1Kt.lambda__1491683612$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1491683612$lambda$0;
        }
    });

    /* renamed from: getLambda$-1491683612$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11654getLambda$1491683612$designSystem_playStoreRelease() {
        return f232lambda$1491683612;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1491683612$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@666L27:MessageFullDefaultPreviewMessageMessageFullDefaultPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1491683612, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreview1Kt.lambda$-1491683612.<anonymous> (MessageFullDefaultPreviewMessageMessageFullDefaultPreview1.kt:14)");
            }
            MessageKt.MessageFullDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
