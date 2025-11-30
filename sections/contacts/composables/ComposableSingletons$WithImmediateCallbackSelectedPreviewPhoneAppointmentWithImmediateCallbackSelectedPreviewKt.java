package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreviewKt {
    public static final ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreviewKt INSTANCE = new ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreviewKt();

    /* renamed from: lambda$-619176034, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f503lambda$619176034 = ComposableLambdaKt.composableLambdaInstance(-619176034, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__619176034$lambda$0;
            lambda__619176034$lambda$0 = ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreviewKt.lambda__619176034$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__619176034$lambda$0;
        }
    });

    /* renamed from: getLambda$-619176034$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18506getLambda$619176034$app_playStoreRelease() {
        return f503lambda$619176034;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__619176034$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@777L38:WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-619176034, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreviewKt.lambda$-619176034.<anonymous> (WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview.kt:14)");
            }
            PhoneAppointmentKt.WithImmediateCallbackSelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
