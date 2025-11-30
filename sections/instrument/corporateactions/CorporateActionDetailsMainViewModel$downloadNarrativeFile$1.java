package com.moneyfarm.sections.instrument.corporateactions;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainSideEffect;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionDetailsMainViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel$downloadNarrativeFile$1", f = "CorporateActionDetailsMainViewModel.kt", i = {1}, l = {74, 83}, m = "invokeSuspend", n = {"sideEffect"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainViewModel$downloadNarrativeFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $url;
    Object L$0;
    int label;
    final /* synthetic */ CorporateActionDetailsMainViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsMainViewModel$downloadNarrativeFile$1(CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, String str, String str2, Continuation<? super CorporateActionDetailsMainViewModel$downloadNarrativeFile$1> continuation) {
        super(2, continuation);
        this.this$0 = corporateActionDetailsMainViewModel;
        this.$url = str;
        this.$fileName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionDetailsMainViewModel$downloadNarrativeFile$1(this.this$0, this.$url, this.$fileName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionDetailsMainViewModel$downloadNarrativeFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009b, code lost:
    
        if (r1.send(r8, r7) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CorporateActionDetailsMainSideEffect.DownloadError downloadError;
        Channel channel;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        DownloadFileUseCase downloadFileUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception unused) {
            downloadError = CorporateActionDetailsMainSideEffect.DownloadError.INSTANCE;
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow2 = this.this$0._isBusyFlow;
            if (((Boolean) mutableStateFlow2.getValue()).booleanValue()) {
                return Unit.INSTANCE;
            }
            mutableStateFlow3 = this.this$0._isBusyFlow;
            mutableStateFlow3.setValue(Boxing.boxBoolean(true));
            downloadFileUseCase = this.this$0.downloadFileUseCase;
            String str = this.$url;
            String str2 = this.$fileName;
            this.label = 1;
            obj = downloadFileUseCase.execute(new DownloadFileUseCase.Input(str, str2 + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION), (Continuation<? super Uri>) this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._isBusyFlow;
                mutableStateFlow.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Uri uri = (Uri) obj;
        if (uri != null) {
            downloadError = CorporateActionDetailsMainSideEffect.OpenPdf.m19104boximpl(CorporateActionDetailsMainSideEffect.OpenPdf.m19105constructorimpl(uri));
        } else {
            downloadError = CorporateActionDetailsMainSideEffect.DownloadError.INSTANCE;
        }
        channel = this.this$0.sideEffectChannel;
        this.L$0 = SpillingKt.nullOutSpilledVariable(downloadError);
        this.label = 2;
    }
}
