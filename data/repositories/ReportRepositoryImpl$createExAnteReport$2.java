package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.report.GenerateExAnteMapper;
import com.moneyfarm.data.publicApi.trading.ExAnteGenerateReportRequest;
import com.moneyfarm.data.publicApi.trading.ExAnteGenerateReportResponse;
import com.moneyfarm.domain.entities.report.ExAnteReportEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: ReportRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/report/ExAnteReportEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.ReportRepositoryImpl$createExAnteReport$2", f = "ReportRepositoryImpl.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ReportRepositoryImpl$createExAnteReport$2 extends SuspendLambda implements Function1<Continuation<? super ExAnteReportEntity>, Object> {
    final /* synthetic */ String $orderId;
    int label;
    final /* synthetic */ ReportRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportRepositoryImpl$createExAnteReport$2(ReportRepositoryImpl reportRepositoryImpl, String str, Continuation<? super ReportRepositoryImpl$createExAnteReport$2> continuation) {
        super(1, continuation);
        this.this$0 = reportRepositoryImpl;
        this.$orderId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ReportRepositoryImpl$createExAnteReport$2(this.this$0, this.$orderId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ExAnteReportEntity> continuation) {
        return ((ReportRepositoryImpl$createExAnteReport$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        GenerateExAnteMapper generateExAnteMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.generateExAnteReport(new ExAnteGenerateReportRequest(this.$orderId), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        generateExAnteMapper = this.this$0.generateExAnteMapper;
        return generateExAnteMapper.mapFrom((ExAnteGenerateReportResponse) obj);
    }
}
