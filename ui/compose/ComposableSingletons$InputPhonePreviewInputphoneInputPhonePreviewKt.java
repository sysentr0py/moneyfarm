package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InputPhonePreviewInputphoneInputPhonePreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$InputPhonePreviewInputphoneInputPhonePreviewKt {
    public static final ComposableSingletons$InputPhonePreviewInputphoneInputPhonePreviewKt INSTANCE = new ComposableSingletons$InputPhonePreviewInputphoneInputPhonePreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1723804083 = ComposableLambdaKt.composableLambdaInstance(1723804083, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$InputPhonePreviewInputphoneInputPhonePreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1723804083$lambda$0;
            lambda_1723804083$lambda$0 = ComposableSingletons$InputPhonePreviewInputphoneInputPhonePreviewKt.lambda_1723804083$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1723804083$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1723804083$app_playStoreRelease() {
        return lambda$1723804083;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1723804083$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@627L19:InputPhonePreviewInputphoneInputPhonePreview.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1723804083, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$InputPhonePreviewInputphoneInputPhonePreviewKt.lambda$1723804083.<anonymous> (InputPhonePreviewInputphoneInputPhonePreview.kt:14)");
            }
            InputPhoneKt.InputPhonePreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
