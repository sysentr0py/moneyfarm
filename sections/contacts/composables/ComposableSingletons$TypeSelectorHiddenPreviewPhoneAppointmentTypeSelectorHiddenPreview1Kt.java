package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1Kt {
    public static final ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1Kt INSTANCE = new ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$347454500 = ComposableLambdaKt.composableLambdaInstance(347454500, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_347454500$lambda$0;
            lambda_347454500$lambda$0 = ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1Kt.lambda_347454500$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_347454500$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$347454500$app_playStoreRelease() {
        return lambda$347454500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_347454500$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@723L27:TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(347454500, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1Kt.lambda$347454500.<anonymous> (TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview1.kt:14)");
            }
            PhoneAppointmentKt.TypeSelectorHiddenPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
