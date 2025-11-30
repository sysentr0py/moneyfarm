package com.moneyfarm.core.interactors.apppreferences;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.apppreferences.UpdateAppPreferencesUseCase;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateAppPreferencesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.apppreferences.UpdateAppPreferencesUseCase", f = "UpdateAppPreferencesUseCase.kt", i = {0, 0}, l = {20}, m = "execute", n = {"input", "value"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class UpdateAppPreferencesUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateAppPreferencesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateAppPreferencesUseCase$execute$1(UpdateAppPreferencesUseCase updateAppPreferencesUseCase, Continuation<? super UpdateAppPreferencesUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = updateAppPreferencesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Pair<? extends UpdateAppPreferencesUseCase.PREFERENCE, ? extends Object>) null, (Continuation<? super Boolean>) this);
    }
}
