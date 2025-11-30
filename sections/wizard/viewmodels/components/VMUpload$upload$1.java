package com.moneyfarm.sections.wizard.viewmodels.components;

import android.content.Context;
import android.content.DialogInterface;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.perf.FirebasePerformance;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.isNotAttached;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMUpload.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMUpload$upload$1", f = "VMUpload.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMUpload$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentType;
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    int label;
    final /* synthetic */ VMUpload this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMUpload$upload$1(String str, VMUpload vMUpload, Context context, File file, Continuation<? super VMUpload$upload$1> continuation) {
        super(2, continuation);
        this.$contentType = str;
        this.this$0 = vMUpload;
        this.$context = context;
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMUpload$upload$1(this.$contentType, this.this$0, this.$context, this.$file, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMUpload$upload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$contentType;
        if (str == null) {
            str = "";
        }
        Map<String, String> mapOf = MapsKt.mapOf(TuplesKt.to("Content-Type", str));
        String pickerUrl = this.this$0.pickerUrl();
        Number sizeLimit = this.this$0.sizeLimit();
        Long boxLong = sizeLimit != null ? Boxing.boxLong(sizeLimit.longValue()) : null;
        File file = this.$file;
        final VMUpload vMUpload = this.this$0;
        Context context = this.$context;
        if (boxLong != null && boxLong.longValue() > 0 && file.length() >= boxLong.longValue()) {
            mutableStateFlow2 = vMUpload._loadingStateFlow;
            mutableStateFlow2.setValue(Boxing.boxBoolean(false));
            MfAlertUtils.INSTANCE.showMessage(context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17971getWizardComponentUploadTooBigFileJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMUpload$upload$1$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    VMUpload.access$upload$handleResult(VMUpload.this, false);
                }
            });
            return Unit.INSTANCE;
        }
        RequestBody create$default = RequestBody.Companion.create$default(RequestBody.INSTANCE, file, (MediaType) null, 1, (Object) null);
        final VMUpload vMUpload2 = this.this$0;
        MfClientManager.MFCallback<ResponseBody> mFCallback = new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMUpload$upload$1$mfCallback$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                VMUpload.upload$handleResult(VMUpload.this, true);
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                VMUpload.upload$handleResult(VMUpload.this, false);
            }
        };
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(this.$context);
        String pickerMethod = this.this$0.pickerMethod();
        if (pickerMethod != null) {
            switch (pickerMethod.hashCode()) {
                case 79599:
                    if (pickerMethod.equals("PUT")) {
                        this.this$0.getManager().getDatamanager().genericPUT(parentFragmentActivity, mapOf, pickerUrl, create$default, mFCallback);
                        break;
                    }
                    break;
                case 2461856:
                    if (pickerMethod.equals("POST")) {
                        this.this$0.getManager().getDatamanager().genericPOST(parentFragmentActivity, mapOf, pickerUrl, create$default, mFCallback);
                        break;
                    }
                    break;
                case 75900968:
                    if (pickerMethod.equals("PATCH")) {
                        this.this$0.getManager().getDatamanager().genericPATCH(parentFragmentActivity, mapOf, pickerUrl, create$default, mFCallback);
                        break;
                    }
                    break;
                case 2012838315:
                    if (pickerMethod.equals(FirebasePerformance.HttpMethod.DELETE)) {
                        this.this$0.getManager().getDatamanager().genericDELETE(parentFragmentActivity, mapOf, pickerUrl, mFCallback);
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
        mutableStateFlow = this.this$0._loadingStateFlow;
        mutableStateFlow.setValue(Boxing.boxBoolean(false));
        MfAlertUtils.INSTANCE.showError(parentFragmentActivity, MfErrorEntity.EmptyError.INSTANCE);
        return Unit.INSTANCE;
    }
}
