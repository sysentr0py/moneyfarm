package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MessageFullDefaultPreviewMessageMessageFullDefaultPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreviewKt {
    public static final ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreviewKt INSTANCE = new ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreviewKt();

    /* renamed from: lambda$-908021830, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f233lambda$908021830 = ComposableLambdaKt.composableLambdaInstance(-908021830, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__908021830$lambda$0;
            lambda__908021830$lambda$0 = ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreviewKt.lambda__908021830$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__908021830$lambda$0;
        }
    });

    /* renamed from: getLambda$-908021830$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11656getLambda$908021830$designSystem_playStoreRelease() {
        return f233lambda$908021830;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__908021830$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@665L27:MessageFullDefaultPreviewMessageMessageFullDefaultPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-908021830, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MessageFullDefaultPreviewMessageMessageFullDefaultPreviewKt.lambda$-908021830.<anonymous> (MessageFullDefaultPreviewMessageMessageFullDefaultPreview.kt:14)");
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
