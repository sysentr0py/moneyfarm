package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreviewKt {
    public static final ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreviewKt INSTANCE = new ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreviewKt();

    /* renamed from: lambda$-1370911018, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f502lambda$1370911018 = ComposableLambdaKt.composableLambdaInstance(-1370911018, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1370911018$lambda$0;
            lambda__1370911018$lambda$0 = ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreviewKt.lambda__1370911018$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1370911018$lambda$0;
        }
    });

    /* renamed from: getLambda$-1370911018$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18504getLambda$1370911018$app_playStoreRelease() {
        return f502lambda$1370911018;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1370911018$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@796L41:WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1370911018, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreviewKt.lambda$-1370911018.<anonymous> (WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview.kt:15)");
            }
            PhoneAppointmentKt.WithImmediateCallbackNotSelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
