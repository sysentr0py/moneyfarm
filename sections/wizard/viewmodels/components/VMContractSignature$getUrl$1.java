package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.legacy.PipContract;
import com.moneyfarm.data.utils.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VMContractSignature.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMContractSignature$getUrl$1", f = "VMContractSignature.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class VMContractSignature$getUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ VMContractSignature this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMContractSignature$getUrl$1(VMContractSignature vMContractSignature, Continuation<? super VMContractSignature$getUrl$1> continuation) {
        super(2, continuation);
        this.this$0 = vMContractSignature;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMContractSignature$getUrl$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMContractSignature$getUrl$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<String> mutableLiveData;
        PipContract pipContract;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableLiveData<String> mUrlLiveData = this.this$0.getMUrlLiveData();
                this.L$0 = mUrlLiveData;
                this.label = 1;
                Object pipSignatureDocumentUrl = this.this$0.getDatamanager().getPipSignatureDocumentUrl(this);
                if (pipSignatureDocumentUrl == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = mUrlLiveData;
                obj = pipSignatureDocumentUrl;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String str = null;
            ApiResult.Success success = obj instanceof ApiResult.Success ? (ApiResult.Success) obj : null;
            if (success != null && (pipContract = (PipContract) success.getValue()) != null) {
                str = pipContract.getUrl();
            }
            mutableLiveData.setValue(str);
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
