package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1Kt {
    public static final ComposableSingletons$MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1Kt INSTANCE = new ComposableSingletons$MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1Kt();

    /* renamed from: lambda$-611308892, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f237lambda$611308892 = ComposableLambdaKt.composableLambdaInstance(-611308892, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__611308892$lambda$0;
            lambda__611308892$lambda$0 = ComposableSingletons$MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1Kt.lambda__611308892$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__611308892$lambda$0;
        }
    });

    /* renamed from: getLambda$-611308892$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11663getLambda$611308892$designSystem_playStoreRelease() {
        return f237lambda$611308892;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__611308892$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@676L29:MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-611308892, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1Kt.lambda$-611308892.<anonymous> (MessageNoTextDefaultPreviewMessageMessageNoTextDefaultPreview1.kt:14)");
            }
            MessageKt.MessageNoTextDefaultPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
