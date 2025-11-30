package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.app.Application;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;
import okhttp3.ResponseBody;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$downloadProposal$1", f = "LifeInsurancePortfolioPreviewViewModel.kt", i = {0, 1, 2, 2, 2, 2, 3, 3}, l = {91, 92, 104, b.p}, m = "invokeSuspend", n = {"fileId", "fileId", "fileId", g.h, "file", "$i$a$-let-LifeInsurancePortfolioPreviewViewModel$downloadProposal$1$result$1", "fileId", OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioPreviewViewModel$downloadProposal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LifeInsurancePortfolioPreviewViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsurancePortfolioPreviewViewModel$downloadProposal$1(LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel, Continuation<? super LifeInsurancePortfolioPreviewViewModel$downloadProposal$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsurancePortfolioPreviewViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsurancePortfolioPreviewViewModel$downloadProposal$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsurancePortfolioPreviewViewModel$downloadProposal$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x014a, code lost:
    
        if (r3.emit(r14, r13) == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x014c, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0115, code lost:
    
        if (r8.send(r3, r13) == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        if (r14 == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (r14.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r13) == r0) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        String investmentLineDocumentId;
        MutableStateFlow protectedUiStateFlow;
        MutableStateFlow protectedUiStateFlow2;
        LifeInsuranceEntity.Proposal proposal;
        Datamanager datamanager;
        LiveDataResult.Failure failure;
        Application application;
        Channel channel;
        Application application2;
        MutableStateFlow protectedUiStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0.lifeInsuranceEntityFlow;
            LifeInsuranceEntity lifeInsuranceEntity = (LifeInsuranceEntity) mutableStateFlow.getValue();
            investmentLineDocumentId = (lifeInsuranceEntity == null || (proposal = lifeInsuranceEntity.getProposal()) == null) ? null : proposal.getInvestmentLineDocumentId();
            if (investmentLineDocumentId != null) {
                protectedUiStateFlow = this.this$0.getProtectedUiStateFlow();
                if (!(protectedUiStateFlow.getValue() instanceof LiveDataResult.Loading)) {
                    protectedUiStateFlow2 = this.this$0.getProtectedUiStateFlow();
                    this.L$0 = investmentLineDocumentId;
                    this.label = 1;
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            investmentLineDocumentId = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            investmentLineDocumentId = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            ResponseBody responseBody = (ResponseBody) obj;
            if (responseBody != null) {
                LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel = this.this$0;
                CommonUtils.Companion companion = CommonUtils.INSTANCE;
                application = lifeInsurancePortfolioPreviewViewModel.application;
                File publicDownloadsDirFile = companion.getPublicDownloadsDirFile(application, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14257getLifeInsuranceOnboardingPageProposalFileNameJxLJQgU(), new MfSParam(MfSParam.Key.DocumentId.INSTANCE, investmentLineDocumentId)));
                CommonUtils.INSTANCE.writeFile(publicDownloadsDirFile, responseBody.byteStream());
                if (publicDownloadsDirFile.exists()) {
                    channel = lifeInsurancePortfolioPreviewViewModel.sideEffectChannel;
                    application2 = lifeInsurancePortfolioPreviewViewModel.application;
                    LifeInsurancePortfolioPreviewViewModel.SideEffect.FileDownloaded m20535boximpl = LifeInsurancePortfolioPreviewViewModel.SideEffect.FileDownloaded.m20535boximpl(LifeInsurancePortfolioPreviewViewModel.SideEffect.FileDownloaded.m20536constructorimpl(isNotAttached.getFileProviderUri(application2, publicDownloadsDirFile)));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(investmentLineDocumentId);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(responseBody);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(publicDownloadsDirFile);
                    this.I$0 = 0;
                    this.label = 3;
                }
                failure = new LiveDataResult.Success(Unit.INSTANCE);
                protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(investmentLineDocumentId);
                this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
                this.L$2 = null;
                this.label = 4;
            } else {
                failure = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
                protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(investmentLineDocumentId);
                this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
                this.L$2 = null;
                this.label = 4;
            }
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            investmentLineDocumentId = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            failure = new LiveDataResult.Success(Unit.INSTANCE);
            protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
            this.L$0 = SpillingKt.nullOutSpilledVariable(investmentLineDocumentId);
            this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
            this.L$2 = null;
            this.label = 4;
        }
        LifeInsurancePortfolioPreviewViewModel.Companion companion2 = LifeInsurancePortfolioPreviewViewModel.INSTANCE;
        datamanager = this.this$0.datamanager;
        this.L$0 = investmentLineDocumentId;
        this.label = 2;
        obj = companion2.getDocumentFileResponse(datamanager, investmentLineDocumentId, this);
    }
}
