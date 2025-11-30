package com.moneyfarm.core.interactors.apppreferences;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetAppPreferencesUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.apppreferences.GetAppPreferencesUseCase", f = "GetAppPreferencesUseCase.kt", i = {0}, l = {12}, m = "execute", n = {"input"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class GetAppPreferencesUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetAppPreferencesUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAppPreferencesUseCase$execute$1(GetAppPreferencesUseCase getAppPreferencesUseCase, Continuation<? super GetAppPreferencesUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = getAppPreferencesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Void) null, (Continuation<? super Boolean>) this);
    }
}
