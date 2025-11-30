package com.moneyfarm.core.interactors.common;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DownloadFileUseCase.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.common.DownloadFileUseCase", f = "DownloadFileUseCase.kt", i = {0, 0}, l = {20}, m = "execute", n = {"input", "file"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class DownloadFileUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadFileUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadFileUseCase$execute$1(DownloadFileUseCase downloadFileUseCase, Continuation<? super DownloadFileUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = downloadFileUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((DownloadFileUseCase.Input) null, (Continuation<? super Uri>) this);
    }
}
