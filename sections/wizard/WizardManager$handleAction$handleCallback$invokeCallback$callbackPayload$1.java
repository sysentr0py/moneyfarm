package com.moneyfarm.sections.wizard;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WizardManager.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class WizardManager$handleAction$handleCallback$invokeCallback$callbackPayload$1 extends FunctionReferenceImpl implements Function1<String, Object> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public WizardManager$handleAction$handleCallback$invokeCallback$callbackPayload$1(Object obj) {
        super(1, obj, WizardManager.class, "getValue", "getValue(Ljava/lang/String;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((WizardManager) this.receiver).getValue(p0);
    }
}
