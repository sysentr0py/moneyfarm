package com.moneyfarm.sections.wizard.viewmodels.components;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.legacy.PipApplication;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPipCreationFeedback.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback$poll$2", f = "VMPipCreationFeedback.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMPipCreationFeedback$poll$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VMPipCreationFeedback this$0;

    /* compiled from: VMPipCreationFeedback.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PipApplication.Status.values().length];
            try {
                iArr[PipApplication.Status.ProcessingAml.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipApplication.Status.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPipCreationFeedback$poll$2(VMPipCreationFeedback vMPipCreationFeedback, Continuation<? super VMPipCreationFeedback$poll$2> continuation) {
        super(2, continuation);
        this.this$0 = vMPipCreationFeedback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPipCreationFeedback$poll$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPipCreationFeedback$poll$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.this$0.getDatamanager().getPipSignatureDocumentState(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ApiResult apiResult = (ApiResult) obj;
            if (apiResult instanceof ApiResult.Success) {
                PipApplication pipApplication = (PipApplication) ((ApiResult.Success) apiResult).getValue();
                PipApplication.Status status = pipApplication != null ? pipApplication.getStatus() : null;
                int i2 = status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
                if (i2 == 1) {
                    MutableLiveData<VMPipCreationFeedback.PipCreationFeedbackUI> mUIStateLiveData = this.this$0.getMUIStateLiveData();
                    final VMPipCreationFeedback vMPipCreationFeedback = this.this$0;
                    mUIStateLiveData.setValue(new VMPipCreationFeedback.PipCreationFeedbackUI.ProcessingAml(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback$poll$2$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            VMPipCreationFeedback$poll$2.invokeSuspend$lambda$0(VMPipCreationFeedback.this, view);
                        }
                    }));
                } else if (i2 == 2) {
                    this.this$0.postFeedback();
                } else {
                    this.this$0.continuePolling();
                }
            } else {
                if (!(apiResult instanceof ApiResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                MutableLiveData<VMPipCreationFeedback.PipCreationFeedbackUI> mUIStateLiveData2 = this.this$0.getMUIStateLiveData();
                final VMPipCreationFeedback vMPipCreationFeedback2 = this.this$0;
                mUIStateLiveData2.setValue(new VMPipCreationFeedback.PipCreationFeedbackUI.Error(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback$poll$2$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VMPipCreationFeedback$poll$2.invokeSuspend$lambda$1(VMPipCreationFeedback.this, view);
                    }
                }));
            }
        } catch (Exception unused) {
            MutableLiveData<VMPipCreationFeedback.PipCreationFeedbackUI> mUIStateLiveData3 = this.this$0.getMUIStateLiveData();
            final VMPipCreationFeedback vMPipCreationFeedback3 = this.this$0;
            mUIStateLiveData3.setValue(new VMPipCreationFeedback.PipCreationFeedbackUI.Error(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPipCreationFeedback$poll$2$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VMPipCreationFeedback$poll$2.invokeSuspend$lambda$2(VMPipCreationFeedback.this, view);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(VMPipCreationFeedback vMPipCreationFeedback, View view) {
        vMPipCreationFeedback.getMNavigationLiveData().setValue(new AppRoute.RouteToDashboard(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(VMPipCreationFeedback vMPipCreationFeedback, View view) {
        vMPipCreationFeedback.getMNavigationLiveData().setValue(new AppRoute.RouteToDashboard(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2(VMPipCreationFeedback vMPipCreationFeedback, View view) {
        vMPipCreationFeedback.getMNavigationLiveData().setValue(new AppRoute.RouteToDashboard(null, 1, null));
    }
}
