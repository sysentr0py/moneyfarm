package com.moneyfarm.core.salesforcemessaging;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.network.model.MfError;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.core.CoreClient;
import com.salesforce.android.smi.core.CoreConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.ui.UIClient;
import com.salesforce.android.smi.ui.UIConfiguration;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SalesForceMessagingManager.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager$openChat$1", f = "SalesForceMessagingManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5}, l = {168, 178, 188, 192, 200, 208}, m = "invokeSuspend", n = {"$this$flow", "$this$invokeSuspend_u24lambda_u240", "$i$a$-run-SalesForceMessagingManager$openChat$1$coreConfig$1", "$this$flow", "coreConfig", "$this$invokeSuspend_u24lambda_u241", "$i$a$-run-SalesForceMessagingManager$openChat$1$coreClient$1", "$this$flow", "coreConfig", "coreClient", "$this$invokeSuspend_u24lambda_u242", "$i$a$-run-SalesForceMessagingManager$openChat$1$conversationId$1", "$this$flow", "coreConfig", "coreClient", "conversationId", "$this$flow", "coreConfig", "coreClient", "conversationId", "$this$flow", "coreConfig", "coreClient", "conversationId"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes9.dex */
public final class SalesForceMessagingManager$openChat$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends Unit>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SalesForceMessagingManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SalesForceMessagingManager$openChat$1(SalesForceMessagingManager salesForceMessagingManager, Context context, Continuation<? super SalesForceMessagingManager$openChat$1> continuation) {
        super(2, continuation);
        this.this$0 = salesForceMessagingManager;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SalesForceMessagingManager$openChat$1 salesForceMessagingManager$openChat$1 = new SalesForceMessagingManager$openChat$1(this.this$0, this.$context, continuation);
        salesForceMessagingManager$openChat$1.L$0 = obj;
        return salesForceMessagingManager$openChat$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends Unit>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<Unit>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<Unit>> flowCollector, Continuation<? super Unit> continuation) {
        return ((SalesForceMessagingManager$openChat$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x01ea, code lost:
    
        if (r1.emit(kotlin.Result.m22923boximpl(kotlin.Result.m22924constructorimpl(kotlin.Unit.INSTANCE)), r18) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0237, code lost:
    
        if (r1.emit(kotlin.Result.m22923boximpl(kotlin.Result.m22924constructorimpl(kotlin.ResultKt.createFailure(new com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager.ChatUnavailableException()))), r18) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        if (r1.emit(r5, r18) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0105, code lost:
    
        if (r1.emit(r4, r18) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x015f, code lost:
    
        if (r1.emit(r4, r18) == r2) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x017c, code lost:
    
        if (r3 == r2) goto L50;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoreConfiguration coreConfig;
        CoreClient coreClient;
        UUID conversationId;
        Object retrieveBusinessHours;
        Trackers trackers;
        Trackers trackers2;
        Trackers trackers3;
        Trackers trackers4;
        BusinessHoursInfo businessHoursInfo;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                coreConfig = this.this$0.getCoreConfig();
                if (coreConfig == null) {
                    trackers3 = this.this$0.trackers;
                    trackers3.trackError(MfError.INSTANCE.buildApplicationError(169, "[SalesForceMessagingManager] The core config is null."));
                    Result.Companion companion = Result.INSTANCE;
                    Result m22923boximpl = Result.m22923boximpl(Result.m22924constructorimpl(ResultKt.createFailure(new IllegalStateException("The core config cannot be null."))));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.I$0 = 0;
                    this.label = 1;
                    break;
                } else {
                    coreClient = this.this$0.getCoreClient();
                    if (coreClient == null) {
                        trackers2 = this.this$0.trackers;
                        trackers2.trackError(MfError.INSTANCE.buildApplicationError(179, "[SalesForceMessagingManager] The core client is null."));
                        Result.Companion companion2 = Result.INSTANCE;
                        Result m22923boximpl2 = Result.m22923boximpl(Result.m22924constructorimpl(ResultKt.createFailure(new IllegalStateException("The core client cannot be null."))));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(coreConfig);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.I$0 = 0;
                        this.label = 2;
                        break;
                    } else {
                        conversationId = this.this$0.getConversationId();
                        if (conversationId == null) {
                            trackers = this.this$0.trackers;
                            trackers.trackError(MfError.INSTANCE.buildApplicationError(189, "[SalesForceMessagingManager] The conversationId is null."));
                            Result.Companion companion3 = Result.INSTANCE;
                            Result m22923boximpl3 = Result.m22923boximpl(Result.m22924constructorimpl(ResultKt.createFailure(new IllegalStateException("The conversation id cannot be null."))));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(coreConfig);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(coreClient);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            this.I$0 = 0;
                            this.label = 3;
                            break;
                        } else {
                            this.L$0 = flowCollector;
                            this.L$1 = coreConfig;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(coreClient);
                            this.L$3 = conversationId;
                            this.label = 4;
                            retrieveBusinessHours = coreClient.retrieveBusinessHours(this);
                            break;
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                UUID uuid = (UUID) this.L$3;
                coreClient = (CoreClient) this.L$2;
                coreConfig = (CoreConfiguration) this.L$1;
                ResultKt.throwOnFailure(obj);
                conversationId = uuid;
                retrieveBusinessHours = obj;
                CoreClient coreClient2 = coreClient;
                CoreConfiguration coreConfiguration = coreConfig;
                Result.Success success = retrieveBusinessHours instanceof Result.Success ? (Result.Success) retrieveBusinessHours : null;
                if (success == null || (businessHoursInfo = (BusinessHoursInfo) success.getData()) == null || !BusinessHoursInfo.isWithinBusinessHours$default(businessHoursInfo, 0L, 1, null)) {
                    trackers4 = this.this$0.trackers;
                    trackers4.trackError(MfError.INSTANCE.buildApplicationError(209, "[SalesForceMessagingManager] The chat is unavailable."));
                    Result.Companion companion4 = kotlin.Result.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coreConfiguration);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(coreClient2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(conversationId);
                    this.label = 6;
                    break;
                } else {
                    UIClient.INSTANCE.getFactory().create(new UIConfiguration(coreConfiguration, conversationId, false, null, null, null, null, null, 252, null)).openConversationActivity(this.$context);
                    Result.Companion companion5 = kotlin.Result.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coreConfiguration);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(coreClient2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(conversationId);
                    this.label = 5;
                    break;
                }
                break;
            case 5:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
