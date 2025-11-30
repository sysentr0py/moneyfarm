package com.moneyfarm.sections.transferisa;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignedDocumentUiState;
import defpackage.isNotAttached;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import okhttp3.ResponseBody;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferIsaViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$fetchDocument$1", f = "TransferIsaViewModel.kt", i = {1}, l = {857, 1042}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"})
/* loaded from: classes11.dex */
public final class TransferIsaViewModel$fetchDocument$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $documentKey;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TransferIsaViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaViewModel$fetchDocument$1(TransferIsaViewModel transferIsaViewModel, String str, Context context, Continuation<? super TransferIsaViewModel$fetchDocument$1> continuation) {
        super(2, continuation);
        this.this$0 = transferIsaViewModel;
        this.$documentKey = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaViewModel$fetchDocument$1(this.this$0, this.$documentKey, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaViewModel$fetchDocument$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0084, code lost:
    
        if (r10 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0086, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r10.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r9) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Datamanager datamanager;
        MutableStateFlow mutableStateFlow2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._signedDocumentFlow;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mutableStateFlow2 = this.this$0._signedDocumentFlow;
                mutableStateFlow2.tryEmit((LiveDataResult) obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        final TransferIsaViewModel transferIsaViewModel = this.this$0;
        final String str = this.$documentKey;
        final Context context = this.$context;
        this.L$0 = transferIsaViewModel;
        this.L$1 = str;
        this.L$2 = context;
        this.I$0 = 0;
        this.label = 2;
        TransferIsaViewModel$fetchDocument$1 transferIsaViewModel$fetchDocument$1 = this;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(transferIsaViewModel$fetchDocument$1), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        datamanager = transferIsaViewModel.datamanager;
        datamanager.getDocumentFileById(null, str, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.transferisa.TransferIsaViewModel$fetchDocument$1$1$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                File file;
                String signedDocumentHeadingTitle;
                String signedDocumentHeadingSubtitle;
                String signedDocumentCtaDownloadLabel;
                String signedDocumentCtaLabel;
                String documentFilename;
                String documentFilename2;
                if (response != null) {
                    Context context2 = context;
                    TransferIsaViewModel transferIsaViewModel2 = transferIsaViewModel;
                    String str2 = str;
                    File cacheDir = context2.getCacheDir();
                    documentFilename = transferIsaViewModel2.documentFilename(str2, "pdf");
                    File file2 = new File(cacheDir, documentFilename);
                    File cacheDir2 = context2.getCacheDir();
                    documentFilename2 = transferIsaViewModel2.documentFilename(str2, "bmp");
                    File file3 = new File(cacheDir2, documentFilename2);
                    CommonUtils.INSTANCE.writeFile(file2, response.byteStream());
                    file = isNotAttached.renderPdf(file2, file3);
                } else {
                    file = null;
                }
                File file4 = file;
                CancellableContinuation<LiveDataResult<TransferIsaSignedDocumentUiState>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                signedDocumentHeadingTitle = transferIsaViewModel.getSignedDocumentHeadingTitle();
                signedDocumentHeadingSubtitle = transferIsaViewModel.getSignedDocumentHeadingSubtitle();
                signedDocumentCtaDownloadLabel = transferIsaViewModel.getSignedDocumentCtaDownloadLabel();
                signedDocumentCtaLabel = transferIsaViewModel.getSignedDocumentCtaLabel();
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(new LiveDataResult.Success(new TransferIsaSignedDocumentUiState(signedDocumentHeadingTitle, signedDocumentHeadingSubtitle, file4, signedDocumentCtaDownloadLabel, signedDocumentCtaLabel))));
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                CancellableContinuation<LiveDataResult<TransferIsaSignedDocumentUiState>> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m22924constructorimpl(new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE)));
            }
        });
        obj = cancellableContinuationImpl.getResult();
        if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(transferIsaViewModel$fetchDocument$1);
        }
    }
}
