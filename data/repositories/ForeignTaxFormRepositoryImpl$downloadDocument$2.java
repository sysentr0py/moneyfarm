package com.moneyfarm.data.repositories;

import android.content.Context;
import android.os.Environment;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import okhttp3.ResponseBody;

/* compiled from: ForeignTaxFormRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Ljava/io/File;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl$downloadDocument$2", f = "ForeignTaxFormRepositoryImpl.kt", i = {}, l = {MenuKt.OutTransitionDuration}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ForeignTaxFormRepositoryImpl$downloadDocument$2 extends SuspendLambda implements Function1<Continuation<? super File>, Object> {
    final /* synthetic */ String $uuid;
    int label;
    final /* synthetic */ ForeignTaxFormRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeignTaxFormRepositoryImpl$downloadDocument$2(ForeignTaxFormRepositoryImpl foreignTaxFormRepositoryImpl, String str, Continuation<? super ForeignTaxFormRepositoryImpl$downloadDocument$2> continuation) {
        super(1, continuation);
        this.this$0 = foreignTaxFormRepositoryImpl;
        this.$uuid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForeignTaxFormRepositoryImpl$downloadDocument$2(this.this$0, this.$uuid, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super File> continuation) {
        return ((ForeignTaxFormRepositoryImpl$downloadDocument$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Context context;
        String fileName;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.clientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getDocument(this.$uuid, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ResponseBody responseBody = (ResponseBody) obj;
        context = this.this$0.context;
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        fileName = this.this$0.getFileName(this.$uuid);
        File file = new File(externalFilesDir, fileName);
        FileOutputStream byteStream = responseBody != null ? responseBody.byteStream() : null;
        try {
            InputStream inputStream = byteStream;
            byteStream = new FileOutputStream(file);
            try {
                FileOutputStream fileOutputStream = byteStream;
                if (inputStream != null) {
                    Boxing.boxLong(ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null));
                }
                CloseableKt.closeFinally(byteStream, null);
                CloseableKt.closeFinally(byteStream, null);
                return file;
            } finally {
            }
        } finally {
        }
    }
}
